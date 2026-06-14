//> using scala 3.8.4
//> using nativeVersion 0.5.12
//> using nativeLinking -lfuse
//> using platform native

import scala.scalanative.unsafe.*
import scala.scalanative.unsigned.*
import scala.scalanative.libc.*
import scala.scalanative.posix.errno.*
import scala.scalanative.posix.fcntl.*
import scala.scalanative.posix.string.*
import libfuse.aliases.*
import libfuse.structs.*
import libfuse.functions.*
import scala.scalanative.posix.sys.statOps.*

object TestFuse:
  private val hello_str = c"Hello World!\n"
  private val hello_path = c"/hello"

  private val hello_getattr: CFuncPtr2[CString, Ptr[stat], CInt] =
    CFuncPtr2.fromScalaFunction((path: CString, stbuf: Ptr[stat]) =>
      var res = 0

      // Clear the stat buffer
      memset(stbuf.asInstanceOf[Ptr[Byte]], 0, sizeof[stat])

      if strcmp(path, c"/") == 0 then
        stbuf.st_mode = (S_IFDIR | 0x1ed).toUInt // st_mode - 0755 in octal
        stbuf.st_nlink = 2.toUShort // st_nlink
      else if strcmp(path, hello_path) == 0 then
        stbuf.st_mode = (S_IFREG | 0x124).toUInt // st_mode - 0444 in octal
        stbuf.st_nlink = 1.toUShort // st_nlink
        stbuf.st_size = strlen(hello_str).toLong // st_size
      else res = -ENOENT
      end if

      res
    )

  private val hello_readdir: CFuncPtr5[CString, Ptr[
    Byte
  ], fuse_fill_dir_t, libfuse.aliases.off_t, Ptr[fuse_file_info], CInt] =
    CFuncPtr5.fromScalaFunction(
      (
          path: CString,
          buf: Ptr[Byte],
          filler: fuse_fill_dir_t,
          offset: libfuse.aliases.off_t,
          fi: Ptr[fuse_file_info]
      ) =>
        if strcmp(path, c"/") != 0 then -ENOENT
        else
          filler.value(buf, c".", null, 0)
          filler.value(buf, c"..", null, 0)
          filler.value(buf, hello_path + 1, null, 0)
          0
    )

  private val hello_open: CFuncPtr2[CString, Ptr[fuse_file_info], CInt] =
    CFuncPtr2.fromScalaFunction((path: CString, fi: Ptr[fuse_file_info]) =>
      if strcmp(path, hello_path) != 0 then -ENOENT
      else if ((!fi).flags & 3) != O_RDONLY then -EACCES
      else 0
    )

  private val hello_read
      : CFuncPtr5[CString, CString, size_t, off_t, Ptr[fuse_file_info], CInt] =
    CFuncPtr5.fromScalaFunction(
      (
          path: CString,
          buf: CString,
          size: size_t,
          offset: off_t,
          fi: Ptr[fuse_file_info]
      ) =>
        if strcmp(path, hello_path) != 0 then -ENOENT
        else
          val len = strlen(hello_str).toLong
          var actualSize = size.toLong

          if offset < len then
            if offset + size.toLong > len then actualSize = len - offset.toLong
            memcpy(
              buf.asInstanceOf[Ptr[Byte]],
              (hello_str + offset).asInstanceOf[Ptr[Byte]],
              actualSize.toCSize
            )
          else actualSize = 0.toLong
          end if

          actualSize.toInt
    )

  def main(args: Array[String]): Unit = Zone {
    val ops = fuse_operations()
    (!ops).getattr = hello_getattr
    (!ops).readdir = hello_readdir
    (!ops).open = hello_open
    (!ops).read = hello_read

    val argc = args.length + 1
    val argv = stackalloc[CString](argc)
    !argv = c"test-fuse"
    for i <- args.indices do !(argv + i + 1) = toCString(args(i))

    val result = fuse_main_real(argc, argv, ops, sizeof[fuse_operations], null)

    println(result)
    System.exit(result)
  }
end TestFuse

// Constants from memory (same values as C)
private val S_IFDIR = 0x4000
private val S_IFREG = 0x8000
private val O_RDONLY = 0
private val ENOENT = 2
private val EACCES = 13
