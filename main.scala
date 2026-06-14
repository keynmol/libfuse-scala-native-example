//> using scala 3.8.3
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

// macOS arm64 `struct stat` (sizeof = 144). The Scala Native posix `stat`
// type has a different layout (it's `scalanative_stat`, with `st_mode` at
// the end), so writing through it lands at wrong offsets and FUSE sees a
// zeroed mode.
//
// Layout matches /usr/include/sys/stat.h on Apple arm64. The `_pad` slot
// is the 4 bytes of natural padding between st_rdev and st_atimespec.
type timespec_t = CStruct2[CLong, CLong] // tv_sec, tv_nsec

object types:
  opaque type macos_stat = CStruct19[
    CInt, //  0  st_dev        (dev_t,     int32)
    CUnsignedShort, //  4  st_mode       (mode_t,    uint16)
    CUnsignedShort, //  6  st_nlink      (nlink_t,   uint16)
    CUnsignedLong, //  8  st_ino        (ino_t,     uint64)
    CUnsignedInt, // 16  st_uid        (uid_t,     uint32)
    CUnsignedInt, // 20  st_gid        (gid_t,     uint32)
    CInt, // 24  st_rdev       (dev_t,     int32)
    CInt, // 28  (padding to align timespec)
    timespec_t, // 32  st_atimespec
    timespec_t, // 48  st_mtimespec
    timespec_t, // 64  st_ctimespec
    timespec_t, // 80  st_birthtimespec
    CLong, // 96  st_size       (off_t,     int64)
    CLong, // 104 st_blocks     (blkcnt_t,  int64)
    CInt, // 112 st_blksize    (blksize_t, int32)
    CUnsignedInt, // 116 st_flags      (uint32)
    CUnsignedInt, // 120 st_gen        (uint32)
    CInt, // 124 st_lspare     (int32)
    CArray[CLong, Nat._2] // 128 st_qspare[2] (int64 x 2)
  ]

  object macos_stat:
    given Tag[macos_stat] = Tag.materializeCStruct19Tag
    export fields.*

    object fields:
      extension (s: macos_stat)
        inline def setMode(v: CUnsignedShort): Unit =
          s._2 = v
        inline def setNlink(v: CUnsignedShort): Unit =
          s._3 = v
        inline def setSize(v: CLong): Unit =
          s._13 = v
      end extension
    end fields
  end macos_stat
end types

import types.*

object TestFuse:
  private val hello_str = c"Hello World!\n"
  private val hello_path = c"/hello"

  private val hello_getattr: CFuncPtr2[CString, Ptr[macos_stat], CInt] =
    CFuncPtr2.fromScalaFunction((path: CString, stbuf: Ptr[macos_stat]) =>
      var res = 0

      // Clear the stat buffer (macOS struct stat is 144 bytes)
      memset(stbuf.asInstanceOf[Ptr[Byte]], 0, sizeof[macos_stat])

      if strcmp(path, c"/") == 0 then
        (!stbuf).setMode((S_IFDIR | 0x1ed).toUShort) // 0755)
        (!stbuf).setNlink(2.toUShort)
      else if strcmp(path, hello_path) == 0 then
        (!stbuf).setMode((S_IFREG | 0x124).toUShort) // 0444
        (!stbuf).setNlink(1.toUShort)
        (!stbuf).setSize(strlen(hello_str).toSize)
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
    memset(ops, 0, sizeof[fuse_operations])
    (!ops).getattr =
      hello_getattr.asInstanceOf[CFuncPtr2[CString, Ptr[stat], CInt]]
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
