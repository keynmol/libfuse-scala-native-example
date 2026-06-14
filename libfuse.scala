package libfuse

import _root_.scala.scalanative.unsafe.*
import _root_.scala.scalanative.unsigned.*
import _root_.scala.scalanative.libc.*
import _root_.scala.scalanative.*

object predef:
  private[libfuse] trait _BindgenEnumCUnsignedInt[T](using
      eq: T =:= CUnsignedInt
  ):
    given Tag[T] = Tag.UInt.asInstanceOf[Tag[T]]
    extension (inline t: T)
      inline def value: CUnsignedInt = eq.apply(t)
      inline def int: CInt = eq.apply(t).toInt
      inline def uint: CUnsignedInt = eq.apply(t)
  end _BindgenEnumCUnsignedInt
end predef

object enumerations:
  import predef.*

  /** Buffer copy flags
    *
    * [bindgen] header: library/include/fuse_common.h
    */
  opaque type fuse_buf_copy_flags = CUnsignedInt
  object fuse_buf_copy_flags
      extends _BindgenEnumCUnsignedInt[fuse_buf_copy_flags]:
    given _tag: Tag[fuse_buf_copy_flags] = Tag.UInt
    inline def define(inline a: Long): fuse_buf_copy_flags = a.toUInt
    val FUSE_BUF_NO_SPLICE = define(2)
    val FUSE_BUF_FORCE_SPLICE = define(4)
    val FUSE_BUF_SPLICE_MOVE = define(8)
    val FUSE_BUF_SPLICE_NONBLOCK = define(16)
    inline def getName(inline value: fuse_buf_copy_flags): Option[String] =
      inline value match
        case FUSE_BUF_NO_SPLICE       => Some("FUSE_BUF_NO_SPLICE")
        case FUSE_BUF_FORCE_SPLICE    => Some("FUSE_BUF_FORCE_SPLICE")
        case FUSE_BUF_SPLICE_MOVE     => Some("FUSE_BUF_SPLICE_MOVE")
        case FUSE_BUF_SPLICE_NONBLOCK => Some("FUSE_BUF_SPLICE_NONBLOCK")
        case _                        => _root_.scala.None
    extension (a: fuse_buf_copy_flags)
      inline def &(b: fuse_buf_copy_flags): fuse_buf_copy_flags = a & b
      inline def |(b: fuse_buf_copy_flags): fuse_buf_copy_flags = a | b
      inline def is(b: fuse_buf_copy_flags): Boolean = (a & b) == b
  end fuse_buf_copy_flags

  /** Buffer flags
    *
    * [bindgen] header: library/include/fuse_common.h
    */
  opaque type fuse_buf_flags = CUnsignedInt
  object fuse_buf_flags extends _BindgenEnumCUnsignedInt[fuse_buf_flags]:
    given _tag: Tag[fuse_buf_flags] = Tag.UInt
    inline def define(inline a: Long): fuse_buf_flags = a.toUInt
    val FUSE_BUF_IS_FD = define(2)
    val FUSE_BUF_FD_SEEK = define(4)
    val FUSE_BUF_FD_RETRY = define(8)
    inline def getName(inline value: fuse_buf_flags): Option[String] =
      inline value match
        case FUSE_BUF_IS_FD    => Some("FUSE_BUF_IS_FD")
        case FUSE_BUF_FD_SEEK  => Some("FUSE_BUF_FD_SEEK")
        case FUSE_BUF_FD_RETRY => Some("FUSE_BUF_FD_RETRY")
        case _                 => _root_.scala.None
    extension (a: fuse_buf_flags)
      inline def &(b: fuse_buf_flags): fuse_buf_flags = a & b
      inline def |(b: fuse_buf_flags): fuse_buf_flags = a | b
      inline def is(b: fuse_buf_flags): Boolean = (a & b) == b
  end fuse_buf_flags
end enumerations

object aliases:
  import _root_.libfuse.enumerations.*
  import _root_.libfuse.predef.*
  import _root_.libfuse.aliases.*
  import _root_.libfuse.structs.*
  type dev_t = posix.sys.types.dev_t
  object dev_t:
    val _tag: Tag[dev_t] = summon[Tag[posix.sys.types.dev_t]]
    inline def apply(inline o: posix.sys.types.dev_t): dev_t = o
    extension (v: dev_t) inline def value: posix.sys.types.dev_t = v

  type flock = posix.fcntl.flock
  object flock:
    val _tag: Tag[flock] = summon[Tag[posix.fcntl.flock]]
    inline def apply(inline o: posix.fcntl.flock): flock = o
    extension (v: flock) inline def value: posix.fcntl.flock = v

  /** [bindgen] header: library/include/fuse.h
    */
  opaque type fuse_dirfil_t = CFuncPtr4[fuse_dirh_t, CString, CInt, ino_t, CInt]
  object fuse_dirfil_t:
    given _tag: Tag[fuse_dirfil_t] =
      Tag.materializeCFuncPtr4[fuse_dirh_t, CString, CInt, ino_t, CInt]
    inline def fromPtr(ptr: Ptr[Byte] | Ptr[?]): fuse_dirfil_t =
      CFuncPtr.fromPtr(ptr.asInstanceOf[Ptr[Byte]])
    inline def apply(
        inline o: CFuncPtr4[fuse_dirh_t, CString, CInt, ino_t, CInt]
    ): fuse_dirfil_t = o
    extension (v: fuse_dirfil_t)
      inline def value: CFuncPtr4[fuse_dirh_t, CString, CInt, ino_t, CInt] = v
      inline def toPtr: Ptr[?] = CFuncPtr.toPtr(v)
  end fuse_dirfil_t

  /** [bindgen] header: library/include/fuse.h
    */
  opaque type fuse_dirh_t = Ptr[fuse_dirhandle]
  object fuse_dirh_t:
    given _tag: Tag[fuse_dirh_t] = Tag.Ptr[fuse_dirhandle](fuse_dirhandle._tag)
    inline def apply(inline o: Ptr[fuse_dirhandle]): fuse_dirh_t = o
    extension (v: fuse_dirh_t) inline def value: Ptr[fuse_dirhandle] = v

  /** Function to add an entry in a readdir() operation
    *
    * [bindgen] header: library/include/fuse.h
    */
  opaque type fuse_fill_dir_t =
    CFuncPtr4[Ptr[Byte], CString, Ptr[stat], off_t, CInt]
  object fuse_fill_dir_t:
    given _tag: Tag[fuse_fill_dir_t] =
      Tag.materializeCFuncPtr4[Ptr[Byte], CString, Ptr[stat], off_t, CInt]
    inline def fromPtr(ptr: Ptr[Byte] | Ptr[?]): fuse_fill_dir_t =
      CFuncPtr.fromPtr(ptr.asInstanceOf[Ptr[Byte]])
    inline def apply(
        inline o: CFuncPtr4[Ptr[Byte], CString, Ptr[stat], off_t, CInt]
    ): fuse_fill_dir_t = o
    extension (v: fuse_fill_dir_t)
      inline def value: CFuncPtr4[Ptr[Byte], CString, Ptr[stat], off_t, CInt] =
        v
      inline def toPtr: Ptr[?] = CFuncPtr.toPtr(v)
  end fuse_fill_dir_t

  /** Processing function
    *
    * [bindgen] header: library/include/fuse_opt.h
    */
  opaque type fuse_opt_proc_t =
    CFuncPtr4[Ptr[Byte], CString, CInt, Ptr[fuse_args], CInt]
  object fuse_opt_proc_t:
    given _tag: Tag[fuse_opt_proc_t] =
      Tag.materializeCFuncPtr4[Ptr[Byte], CString, CInt, Ptr[fuse_args], CInt]
    inline def fromPtr(ptr: Ptr[Byte] | Ptr[?]): fuse_opt_proc_t =
      CFuncPtr.fromPtr(ptr.asInstanceOf[Ptr[Byte]])
    inline def apply(
        inline o: CFuncPtr4[Ptr[Byte], CString, CInt, Ptr[fuse_args], CInt]
    ): fuse_opt_proc_t = o
    extension (v: fuse_opt_proc_t)
      inline def value
          : CFuncPtr4[Ptr[Byte], CString, CInt, Ptr[fuse_args], CInt] = v
      inline def toPtr: Ptr[?] = CFuncPtr.toPtr(v)
  end fuse_opt_proc_t

  /** Function type used to process commands
    *
    * [bindgen] header: library/include/fuse.h
    */
  opaque type fuse_processor_t =
    CFuncPtr3[Ptr[fuse], Ptr[fuse_cmd], Ptr[Byte], Unit]
  object fuse_processor_t:
    given _tag: Tag[fuse_processor_t] =
      Tag.materializeCFuncPtr3[Ptr[fuse], Ptr[fuse_cmd], Ptr[Byte], Unit]
    inline def fromPtr(ptr: Ptr[Byte] | Ptr[?]): fuse_processor_t =
      CFuncPtr.fromPtr(ptr.asInstanceOf[Ptr[Byte]])
    inline def apply(
        inline o: CFuncPtr3[Ptr[fuse], Ptr[fuse_cmd], Ptr[Byte], Unit]
    ): fuse_processor_t = o
    extension (v: fuse_processor_t)
      inline def value: CFuncPtr3[Ptr[fuse], Ptr[fuse_cmd], Ptr[Byte], Unit] = v
      inline def toPtr: Ptr[?] = CFuncPtr.toPtr(v)
  end fuse_processor_t

  type gid_t = posix.sys.types.gid_t
  object gid_t:
    val _tag: Tag[gid_t] = summon[Tag[posix.sys.types.gid_t]]
    inline def apply(inline o: posix.sys.types.gid_t): gid_t = o
    extension (v: gid_t) inline def value: posix.sys.types.gid_t = v

  type ino_t = posix.sys.types.ino_t
  object ino_t:
    val _tag: Tag[ino_t] = summon[Tag[posix.sys.types.ino_t]]
    inline def apply(inline o: posix.sys.types.ino_t): ino_t = o
    extension (v: ino_t) inline def value: posix.sys.types.ino_t = v

  type int32_t = scala.scalanative.unsafe.CInt
  object int32_t:
    val _tag: Tag[int32_t] = summon[Tag[scala.scalanative.unsafe.CInt]]
    inline def apply(inline o: scala.scalanative.unsafe.CInt): int32_t = o
    extension (v: int32_t) inline def value: scala.scalanative.unsafe.CInt = v

  type mode_t = posix.sys.types.mode_t
  object mode_t:
    val _tag: Tag[mode_t] = summon[Tag[posix.sys.types.mode_t]]
    inline def apply(inline o: posix.sys.types.mode_t): mode_t = o
    extension (v: mode_t) inline def value: posix.sys.types.mode_t = v

  type off_t = posix.unistd.off_t
  object off_t:
    val _tag: Tag[off_t] = summon[Tag[posix.unistd.off_t]]
    inline def apply(inline o: posix.unistd.off_t): off_t = o
    extension (v: off_t) inline def value: posix.unistd.off_t = v

  type pid_t = posix.sys.types.pid_t
  object pid_t:
    val _tag: Tag[pid_t] = summon[Tag[posix.sys.types.pid_t]]
    inline def apply(inline o: posix.sys.types.pid_t): pid_t = o
    extension (v: pid_t) inline def value: posix.sys.types.pid_t = v

  type size_t = libc.stddef.size_t
  object size_t:
    val _tag: Tag[size_t] = summon[Tag[libc.stddef.size_t]]
    inline def apply(inline o: libc.stddef.size_t): size_t = o
    extension (v: size_t) inline def value: libc.stddef.size_t = v

  type ssize_t = posix.sys.types.ssize_t
  object ssize_t:
    val _tag: Tag[ssize_t] = summon[Tag[posix.sys.types.ssize_t]]
    inline def apply(inline o: posix.sys.types.ssize_t): ssize_t = o
    extension (v: ssize_t) inline def value: posix.sys.types.ssize_t = v

  type stat = posix.sys.stat.stat
  object stat:
    val _tag: Tag[stat] = summon[Tag[posix.sys.stat.stat]]
    inline def apply(inline o: posix.sys.stat.stat): stat = o
    extension (v: stat) inline def value: posix.sys.stat.stat = v

  type statvfs = posix.sys.statvfs.statvfs
  object statvfs:
    val _tag: Tag[statvfs] = summon[Tag[posix.sys.statvfs.statvfs]]
    inline def apply(inline o: posix.sys.statvfs.statvfs): statvfs = o
    extension (v: statvfs) inline def value: posix.sys.statvfs.statvfs = v

  type timespec = posix.time.timespec
  object timespec:
    val _tag: Tag[timespec] = summon[Tag[posix.time.timespec]]
    inline def apply(inline o: posix.time.timespec): timespec = o
    extension (v: timespec) inline def value: posix.time.timespec = v

  type uid_t = posix.sys.types.uid_t
  object uid_t:
    val _tag: Tag[uid_t] = summon[Tag[posix.sys.types.uid_t]]
    inline def apply(inline o: posix.sys.types.uid_t): uid_t = o
    extension (v: uid_t) inline def value: posix.sys.types.uid_t = v

  type uint32_t = scala.scalanative.unsigned.UInt
  object uint32_t:
    val _tag: Tag[uint32_t] = summon[Tag[scala.scalanative.unsigned.UInt]]
    inline def apply(inline o: scala.scalanative.unsigned.UInt): uint32_t = o
    extension (v: uint32_t)
      inline def value: scala.scalanative.unsigned.UInt = v
  end uint32_t

  type uint64_t = scala.scalanative.unsigned.ULong
  object uint64_t:
    val _tag: Tag[uint64_t] = summon[Tag[scala.scalanative.unsigned.ULong]]
    inline def apply(inline o: scala.scalanative.unsigned.ULong): uint64_t = o
    extension (v: uint64_t)
      inline def value: scala.scalanative.unsigned.ULong = v
  end uint64_t

  type utimbuf = posix.utime.utimbuf
  object utimbuf:
    val _tag: Tag[utimbuf] = summon[Tag[posix.utime.utimbuf]]
    inline def apply(inline o: posix.utime.utimbuf): utimbuf = o
    extension (v: utimbuf) inline def value: posix.utime.utimbuf = v
end aliases

object structs:
  import _root_.libfuse.enumerations.*
  import _root_.libfuse.predef.*
  import _root_.libfuse.aliases.*
  import _root_.libfuse.structs.*

  /** [bindgen] header:
    * /Applications/Xcode.app/Contents/Developer/Platforms/MacOSX.platform/Developer/SDKs/MacOSX.sdk/usr/include/sys/_types/_fsid_t.h
    */
  opaque type fsid_t = CStruct1[CArray[int32_t, Nat._2]]
  object fsid_t:
    given _tag: Tag[fsid_t] =
      Tag.materializeCStruct1Tag[CArray[int32_t, Nat._2]]
    def apply()(using Zone): Ptr[fsid_t] =
      scala.scalanative.unsafe.alloc[fsid_t](1)
    def apply(`val`: CArray[int32_t, Nat._2])(using Zone): Ptr[fsid_t] =
      val ____ptr = apply()
      (!____ptr).`val` = `val`
      ____ptr
    extension (struct: fsid_t)
      def `val`: CArray[int32_t, Nat._2] = struct._1
      def val_=(value: CArray[int32_t, Nat._2]): Unit = !struct.at1 = value
  end fsid_t

  /** Handle for a FUSE filesystem
    *
    * [bindgen] header: library/include/fuse.h
    */
  opaque type fuse = CStruct0
  object fuse:
    given _tag: Tag[fuse] = Tag.materializeCStruct0Tag

  /** Argument list
    *
    * [bindgen] header: library/include/fuse_opt.h
    */
  opaque type fuse_args = CStruct3[CInt, Ptr[CString], CInt]
  object fuse_args:
    given _tag: Tag[fuse_args] =
      Tag.materializeCStruct3Tag[CInt, Ptr[CString], CInt]
    def apply()(using Zone): Ptr[fuse_args] =
      scala.scalanative.unsafe.alloc[fuse_args](1)
    def apply(argc: CInt, argv: Ptr[CString], allocated: CInt)(using
        Zone
    ): Ptr[fuse_args] =
      val ____ptr = apply()
      (!____ptr).argc = argc
      (!____ptr).argv = argv
      (!____ptr).allocated = allocated
      ____ptr
    end apply
    extension (struct: fuse_args)
      def argc: CInt = struct._1
      def argc_=(value: CInt): Unit = !struct.at1 = value
      def argv: Ptr[CString] = struct._2
      def argv_=(value: Ptr[CString]): Unit = !struct.at2 = value
      def allocated: CInt = struct._3
      def allocated_=(value: CInt): Unit = !struct.at3 = value
    end extension
  end fuse_args

  /** Single data buffer
    *
    * [bindgen] header: library/include/fuse_common.h
    */
  opaque type fuse_buf =
    CStruct5[size_t, fuse_buf_flags, Ptr[Byte], CInt, off_t]
  object fuse_buf:
    given _tag: Tag[fuse_buf] =
      Tag.materializeCStruct5Tag[size_t, fuse_buf_flags, Ptr[Byte], CInt, off_t]
    def apply()(using Zone): Ptr[fuse_buf] =
      scala.scalanative.unsafe.alloc[fuse_buf](1)
    def apply(
        size: size_t,
        flags: fuse_buf_flags,
        mem: Ptr[Byte],
        fd: CInt,
        pos: off_t
    )(using Zone): Ptr[fuse_buf] =
      val ____ptr = apply()
      (!____ptr).size = size
      (!____ptr).flags = flags
      (!____ptr).mem = mem
      (!____ptr).fd = fd
      (!____ptr).pos = pos
      ____ptr
    end apply
    extension (struct: fuse_buf)
      def size: size_t = struct._1
      def size_=(value: size_t): Unit = !struct.at1 = value
      def flags: fuse_buf_flags = struct._2
      def flags_=(value: fuse_buf_flags): Unit = !struct.at2 = value
      def mem: Ptr[Byte] = struct._3
      def mem_=(value: Ptr[Byte]): Unit = !struct.at3 = value
      def fd: CInt = struct._4
      def fd_=(value: CInt): Unit = !struct.at4 = value
      def pos: off_t = struct._5
      def pos_=(value: off_t): Unit = !struct.at5 = value
    end extension
  end fuse_buf

  /** Data buffer vector
    *
    * [bindgen] header: library/include/fuse_common.h
    */
  opaque type fuse_bufvec =
    CStruct4[size_t, size_t, size_t, CArray[fuse_buf, Nat._1]]
  object fuse_bufvec:
    given _tag: Tag[fuse_bufvec] = Tag
      .materializeCStruct4Tag[size_t, size_t, size_t, CArray[fuse_buf, Nat._1]]
    def apply()(using Zone): Ptr[fuse_bufvec] =
      scala.scalanative.unsafe.alloc[fuse_bufvec](1)
    def apply(
        count: size_t,
        idx: size_t,
        off: size_t,
        buf: CArray[fuse_buf, Nat._1]
    )(using Zone): Ptr[fuse_bufvec] =
      val ____ptr = apply()
      (!____ptr).count = count
      (!____ptr).idx = idx
      (!____ptr).off = off
      (!____ptr).buf = buf
      ____ptr
    end apply
    extension (struct: fuse_bufvec)
      def count: size_t = struct._1
      def count_=(value: size_t): Unit = !struct.at1 = value
      def idx: size_t = struct._2
      def idx_=(value: size_t): Unit = !struct.at2 = value
      def off: size_t = struct._3
      def off_=(value: size_t): Unit = !struct.at3 = value
      def buf: CArray[fuse_buf, Nat._1] = struct._4
      def buf_=(value: CArray[fuse_buf, Nat._1]): Unit = !struct.at4 = value
    end extension
  end fuse_bufvec

  /** [bindgen] header: library/include/fuse_common.h
    */
  opaque type fuse_chan = CStruct0
  object fuse_chan:
    given _tag: Tag[fuse_chan] = Tag.materializeCStruct0Tag

  /** Structure containing a raw command
    *
    * [bindgen] header: library/include/fuse.h
    */
  opaque type fuse_cmd = CStruct0
  object fuse_cmd:
    given _tag: Tag[fuse_cmd] = Tag.materializeCStruct0Tag

  /** Connection information, passed to the ->init() method
    *
    * [bindgen] header: library/include/fuse_common.h
    */
  opaque type fuse_conn_info = CStruct11[
    CUnsignedInt,
    CUnsignedInt,
    CUnsignedInt,
    CUnsignedInt,
    CUnsignedInt,
    fuse_conn_info.Struct0,
    CUnsignedInt,
    CUnsignedInt,
    CUnsignedInt,
    CUnsignedInt,
    CArray[CUnsignedInt, Nat.Digit2[Nat._2, Nat._2]]
  ]
  object fuse_conn_info:
    /** [bindgen] header: library/include/fuse_common.h
      */
    opaque type Struct0 = CStruct3[CUnsignedInt, CUnsignedInt, CUnsignedInt]
    object Struct0:
      given _tag: Tag[Struct0] =
        Tag.materializeCStruct3Tag[CUnsignedInt, CUnsignedInt, CUnsignedInt]
      def apply()(using Zone): Ptr[Struct0] =
        scala.scalanative.unsafe.alloc[Struct0](1)
      def apply(
          case_insensitive: CUnsignedInt,
          setvolname: CUnsignedInt,
          xtimes: CUnsignedInt
      )(using Zone): Ptr[Struct0] =
        val ____ptr = apply()
        (!____ptr).case_insensitive = case_insensitive
        (!____ptr).setvolname = setvolname
        (!____ptr).xtimes = xtimes
        ____ptr
      end apply
      extension (struct: Struct0)
        def case_insensitive: CUnsignedInt = struct._1
        def case_insensitive_=(value: CUnsignedInt): Unit = !struct.at1 = value
        def setvolname: CUnsignedInt = struct._2
        def setvolname_=(value: CUnsignedInt): Unit = !struct.at2 = value
        def xtimes: CUnsignedInt = struct._3
        def xtimes_=(value: CUnsignedInt): Unit = !struct.at3 = value
      end extension
    end Struct0
    given _tag: Tag[fuse_conn_info] = Tag.materializeCStruct11Tag[
      CUnsignedInt,
      CUnsignedInt,
      CUnsignedInt,
      CUnsignedInt,
      CUnsignedInt,
      fuse_conn_info.Struct0,
      CUnsignedInt,
      CUnsignedInt,
      CUnsignedInt,
      CUnsignedInt,
      CArray[CUnsignedInt, Nat.Digit2[Nat._2, Nat._2]]
    ]
    def apply()(using Zone): Ptr[fuse_conn_info] =
      scala.scalanative.unsafe.alloc[fuse_conn_info](1)
    def apply(
        proto_major: CUnsignedInt,
        proto_minor: CUnsignedInt,
        async_read: CUnsignedInt,
        max_write: CUnsignedInt,
        max_readahead: CUnsignedInt,
        enable: fuse_conn_info.Struct0,
        capable: CUnsignedInt,
        want: CUnsignedInt,
        max_background: CUnsignedInt,
        congestion_threshold: CUnsignedInt,
        reserved: CArray[CUnsignedInt, Nat.Digit2[Nat._2, Nat._2]]
    )(using Zone): Ptr[fuse_conn_info] =
      val ____ptr = apply()
      (!____ptr).proto_major = proto_major
      (!____ptr).proto_minor = proto_minor
      (!____ptr).async_read = async_read
      (!____ptr).max_write = max_write
      (!____ptr).max_readahead = max_readahead
      (!____ptr).enable = enable
      (!____ptr).capable = capable
      (!____ptr).want = want
      (!____ptr).max_background = max_background
      (!____ptr).congestion_threshold = congestion_threshold
      (!____ptr).reserved = reserved
      ____ptr
    end apply
    extension (struct: fuse_conn_info)
      def proto_major: CUnsignedInt = struct._1
      def proto_major_=(value: CUnsignedInt): Unit = !struct.at1 = value
      def proto_minor: CUnsignedInt = struct._2
      def proto_minor_=(value: CUnsignedInt): Unit = !struct.at2 = value
      def async_read: CUnsignedInt = struct._3
      def async_read_=(value: CUnsignedInt): Unit = !struct.at3 = value
      def max_write: CUnsignedInt = struct._4
      def max_write_=(value: CUnsignedInt): Unit = !struct.at4 = value
      def max_readahead: CUnsignedInt = struct._5
      def max_readahead_=(value: CUnsignedInt): Unit = !struct.at5 = value
      def enable: fuse_conn_info.Struct0 = struct._6
      def enable_=(value: fuse_conn_info.Struct0): Unit = !struct.at6 = value
      def capable: CUnsignedInt = struct._7
      def capable_=(value: CUnsignedInt): Unit = !struct.at7 = value
      def want: CUnsignedInt = struct._8
      def want_=(value: CUnsignedInt): Unit = !struct.at8 = value
      def max_background: CUnsignedInt = struct._9
      def max_background_=(value: CUnsignedInt): Unit = !struct.at9 = value
      def congestion_threshold: CUnsignedInt = struct._10
      def congestion_threshold_=(value: CUnsignedInt): Unit = !struct.at10 =
        value
      def reserved: CArray[CUnsignedInt, Nat.Digit2[Nat._2, Nat._2]] =
        struct._11
      def reserved_=(
          value: CArray[CUnsignedInt, Nat.Digit2[Nat._2, Nat._2]]
      ): Unit = !struct.at11 = value
    end extension
  end fuse_conn_info

  /** Extra context that may be needed by some filesystems
    *
    * [bindgen] header: library/include/fuse.h
    */
  opaque type fuse_context =
    CStruct6[Ptr[fuse], uid_t, gid_t, pid_t, Ptr[Byte], mode_t]
  object fuse_context:
    given _tag: Tag[fuse_context] = Tag
      .materializeCStruct6Tag[Ptr[fuse], uid_t, gid_t, pid_t, Ptr[Byte], mode_t]
    def apply()(using Zone): Ptr[fuse_context] =
      scala.scalanative.unsafe.alloc[fuse_context](1)
    def apply(
        fuse: Ptr[fuse],
        uid: uid_t,
        gid: gid_t,
        pid: pid_t,
        private_data: Ptr[Byte],
        umask: mode_t
    )(using Zone): Ptr[fuse_context] =
      val ____ptr = apply()
      (!____ptr).fuse = fuse
      (!____ptr).uid = uid
      (!____ptr).gid = gid
      (!____ptr).pid = pid
      (!____ptr).private_data = private_data
      (!____ptr).umask = umask
      ____ptr
    end apply
    extension (struct: fuse_context)
      def fuse: Ptr[fuse] = struct._1
      def fuse_=(value: Ptr[fuse]): Unit = !struct.at1 = value
      def uid: uid_t = struct._2
      def uid_=(value: uid_t): Unit = !struct.at2 = value
      def gid: gid_t = struct._3
      def gid_=(value: gid_t): Unit = !struct.at3 = value
      def pid: pid_t = struct._4
      def pid_=(value: pid_t): Unit = !struct.at4 = value
      def private_data: Ptr[Byte] = struct._5
      def private_data_=(value: Ptr[Byte]): Unit = !struct.at5 = value
      def umask: mode_t = struct._6
      def umask_=(value: mode_t): Unit = !struct.at6 = value
    end extension
  end fuse_context

  /** [bindgen] header: library/include/fuse.h
    */
  opaque type fuse_dirhandle = CStruct0
  object fuse_dirhandle:
    given _tag: Tag[fuse_dirhandle] = Tag.materializeCStruct0Tag

  /** Information about open files
    *
    * [bindgen] header: library/include/fuse_common.h
    */
  opaque type fuse_file_info = CStruct13[
    CInt,
    CUnsignedLongInt,
    CInt,
    CUnsignedInt,
    CUnsignedInt,
    CUnsignedInt,
    CUnsignedInt,
    CUnsignedInt,
    CUnsignedInt,
    CUnsignedInt,
    CUnsignedInt,
    uint64_t,
    uint64_t
  ]
  object fuse_file_info:
    given _tag: Tag[fuse_file_info] = Tag.materializeCStruct13Tag[
      CInt,
      CUnsignedLongInt,
      CInt,
      CUnsignedInt,
      CUnsignedInt,
      CUnsignedInt,
      CUnsignedInt,
      CUnsignedInt,
      CUnsignedInt,
      CUnsignedInt,
      CUnsignedInt,
      uint64_t,
      uint64_t
    ]
    def apply()(using Zone): Ptr[fuse_file_info] =
      scala.scalanative.unsafe.alloc[fuse_file_info](1)
    def apply(
        flags: CInt,
        fh_old: CUnsignedLongInt,
        writepage: CInt,
        direct_io: CUnsignedInt,
        keep_cache: CUnsignedInt,
        flush: CUnsignedInt,
        nonseekable: CUnsignedInt,
        flock_release: CUnsignedInt,
        padding: CUnsignedInt,
        purge_attr: CUnsignedInt,
        purge_ubc: CUnsignedInt,
        fh: uint64_t,
        lock_owner: uint64_t
    )(using Zone): Ptr[fuse_file_info] =
      val ____ptr = apply()
      (!____ptr).flags = flags
      (!____ptr).fh_old = fh_old
      (!____ptr).writepage = writepage
      (!____ptr).direct_io = direct_io
      (!____ptr).keep_cache = keep_cache
      (!____ptr).flush = flush
      (!____ptr).nonseekable = nonseekable
      (!____ptr).flock_release = flock_release
      (!____ptr).padding = padding
      (!____ptr).purge_attr = purge_attr
      (!____ptr).purge_ubc = purge_ubc
      (!____ptr).fh = fh
      (!____ptr).lock_owner = lock_owner
      ____ptr
    end apply
    extension (struct: fuse_file_info)
      def flags: CInt = struct._1
      def flags_=(value: CInt): Unit = !struct.at1 = value
      def fh_old: CUnsignedLongInt = struct._2
      def fh_old_=(value: CUnsignedLongInt): Unit = !struct.at2 = value
      def writepage: CInt = struct._3
      def writepage_=(value: CInt): Unit = !struct.at3 = value
      def direct_io: CUnsignedInt = struct._4
      def direct_io_=(value: CUnsignedInt): Unit = !struct.at4 = value
      def keep_cache: CUnsignedInt = struct._5
      def keep_cache_=(value: CUnsignedInt): Unit = !struct.at5 = value
      def flush: CUnsignedInt = struct._6
      def flush_=(value: CUnsignedInt): Unit = !struct.at6 = value
      def nonseekable: CUnsignedInt = struct._7
      def nonseekable_=(value: CUnsignedInt): Unit = !struct.at7 = value
      def flock_release: CUnsignedInt = struct._8
      def flock_release_=(value: CUnsignedInt): Unit = !struct.at8 = value
      def padding: CUnsignedInt = struct._9
      def padding_=(value: CUnsignedInt): Unit = !struct.at9 = value
      def purge_attr: CUnsignedInt = struct._10
      def purge_attr_=(value: CUnsignedInt): Unit = !struct.at10 = value
      def purge_ubc: CUnsignedInt = struct._11
      def purge_ubc_=(value: CUnsignedInt): Unit = !struct.at11 = value
      def fh: uint64_t = struct._12
      def fh_=(value: uint64_t): Unit = !struct.at12 = value
      def lock_owner: uint64_t = struct._13
      def lock_owner_=(value: uint64_t): Unit = !struct.at13 = value
    end extension
  end fuse_file_info

  /** Fuse filesystem object
    *
    * [bindgen] header: library/include/fuse.h
    */
  opaque type fuse_fs = CStruct0
  object fuse_fs:
    given _tag: Tag[fuse_fs] = Tag.materializeCStruct0Tag

  /** Filesystem module
    *
    * [bindgen] header: library/include/fuse.h
    */
  opaque type fuse_module = CStruct6[CString, CFuncPtr2[Ptr[fuse_args], Ptr[
    Ptr[fuse_fs]
  ], Ptr[fuse_fs]], Ptr[Byte], CStruct0, Ptr[fusemod_so], CInt]
  object fuse_module:
    /** [bindgen] header: library/include/fuse.h
      */
    opaque type Struct0 = CStruct0
    object Struct0:
      given _tag: Tag[Struct0] = Tag.materializeCStruct0Tag
    given _tag: Tag[fuse_module] =
      Tag.materializeCStruct6Tag[CString, CFuncPtr2[Ptr[fuse_args], Ptr[
        Ptr[fuse_fs]
      ], Ptr[fuse_fs]], Ptr[Byte], CStruct0, Ptr[fusemod_so], CInt]
    def apply()(using Zone): Ptr[fuse_module] =
      scala.scalanative.unsafe.alloc[fuse_module](1)
    def apply(
        name: CString,
        factory: CFuncPtr2[Ptr[fuse_args], Ptr[Ptr[fuse_fs]], Ptr[fuse_fs]],
        next: Ptr[fuse_module],
        so: Ptr[fusemod_so],
        ctr: CInt
    )(using Zone): Ptr[fuse_module] =
      val ____ptr = apply()
      (!____ptr).name = name
      (!____ptr).factory = factory
      (!____ptr).next = next
      (!____ptr).so = so
      (!____ptr).ctr = ctr
      ____ptr
    end apply
    extension (struct: fuse_module)
      def name: CString = struct._1
      def name_=(value: CString): Unit = !struct.at1 = value
      def factory: CFuncPtr2[Ptr[fuse_args], Ptr[Ptr[fuse_fs]], Ptr[fuse_fs]] =
        struct._2
      def factory_=(
          value: CFuncPtr2[Ptr[fuse_args], Ptr[Ptr[fuse_fs]], Ptr[fuse_fs]]
      ): Unit = !struct.at2 = value
      def next: Ptr[fuse_module] = struct._3.asInstanceOf[Ptr[fuse_module]]
      def next_=(value: Ptr[fuse_module]): Unit = !struct.at3 =
        value.asInstanceOf[Ptr[Byte]]
      def so: Ptr[fusemod_so] = struct._5
      def so_=(value: Ptr[fusemod_so]): Unit = !struct.at5 = value
      def ctr: CInt = struct._6
      def ctr_=(value: CInt): Unit = !struct.at6 = value
    end extension
  end fuse_module

  /** The file system operations:
    *
    * [bindgen] header: library/include/fuse.h
    */
  opaque type fuse_operations =
    CArray[CChar, Nat.Digit3[Nat._4, Nat._6, Nat._4]]
  object fuse_operations:
    given _tag: Tag[fuse_operations] =
      Tag.CArray[CChar, Nat.Digit3[Nat._4, Nat._6, Nat._4]](
        Tag.Byte,
        Tag.Digit3[Nat._4, Nat._6, Nat._4](Tag.Nat4, Tag.Nat6, Tag.Nat4)
      )
    def apply()(using Zone): Ptr[fuse_operations] =
      scala.scalanative.unsafe.alloc[fuse_operations](1)
    def apply(
        getattr: CFuncPtr2[CString, Ptr[stat], CInt],
        readlink: CFuncPtr3[CString, CString, size_t, CInt],
        getdir: CFuncPtr3[CString, fuse_dirh_t, fuse_dirfil_t, CInt],
        mknod: CFuncPtr3[CString, mode_t, dev_t, CInt],
        mkdir: CFuncPtr2[CString, mode_t, CInt],
        unlink: CFuncPtr1[CString, CInt],
        rmdir: CFuncPtr1[CString, CInt],
        symlink: CFuncPtr2[CString, CString, CInt],
        rename: CFuncPtr2[CString, CString, CInt],
        link: CFuncPtr2[CString, CString, CInt],
        chmod: CFuncPtr2[CString, mode_t, CInt],
        chown: CFuncPtr3[CString, uid_t, gid_t, CInt],
        truncate: CFuncPtr2[CString, off_t, CInt],
        utime: CFuncPtr2[CString, Ptr[utimbuf], CInt],
        open: CFuncPtr2[CString, Ptr[fuse_file_info], CInt],
        read: CFuncPtr5[CString, CString, size_t, off_t, Ptr[
          fuse_file_info
        ], CInt],
        write: CFuncPtr5[CString, CString, size_t, off_t, Ptr[
          fuse_file_info
        ], CInt],
        statfs: CFuncPtr2[CString, Ptr[statvfs], CInt],
        flush: CFuncPtr2[CString, Ptr[fuse_file_info], CInt],
        release: CFuncPtr2[CString, Ptr[fuse_file_info], CInt],
        fsync: CFuncPtr3[CString, CInt, Ptr[fuse_file_info], CInt],
        setxattr: CFuncPtr6[
          CString,
          CString,
          CString,
          size_t,
          CInt,
          uint32_t,
          CInt
        ],
        getxattr: CFuncPtr5[CString, CString, CString, size_t, uint32_t, CInt],
        listxattr: CFuncPtr3[CString, CString, size_t, CInt],
        removexattr: CFuncPtr2[CString, CString, CInt],
        opendir: CFuncPtr2[CString, Ptr[fuse_file_info], CInt],
        readdir: CFuncPtr5[CString, Ptr[Byte], fuse_fill_dir_t, off_t, Ptr[
          fuse_file_info
        ], CInt],
        releasedir: CFuncPtr2[CString, Ptr[fuse_file_info], CInt],
        fsyncdir: CFuncPtr3[CString, CInt, Ptr[fuse_file_info], CInt],
        init: CFuncPtr1[Ptr[fuse_conn_info], Ptr[Byte]],
        destroy: CFuncPtr1[Ptr[Byte], Unit],
        access: CFuncPtr2[CString, CInt, CInt],
        create: CFuncPtr3[CString, mode_t, Ptr[fuse_file_info], CInt],
        ftruncate: CFuncPtr3[CString, off_t, Ptr[fuse_file_info], CInt],
        fgetattr: CFuncPtr3[CString, Ptr[stat], Ptr[fuse_file_info], CInt],
        lock: CFuncPtr4[CString, Ptr[fuse_file_info], CInt, Ptr[flock], CInt],
        utimens: CFuncPtr2[CString, CArray[timespec, Nat._2], CInt],
        bmap: CFuncPtr3[CString, size_t, Ptr[uint64_t], CInt],
        flag_nullpath_ok: CUnsignedInt,
        flag_nopath: CUnsignedInt,
        flag_utime_omit_ok: CUnsignedInt,
        flag_reserved: CUnsignedInt,
        ioctl: CFuncPtr6[CString, CInt, Ptr[Byte], Ptr[
          fuse_file_info
        ], CUnsignedInt, Ptr[Byte], CInt],
        poll: CFuncPtr4[CString, Ptr[fuse_file_info], Ptr[fuse_pollhandle], Ptr[
          CUnsignedInt
        ], CInt],
        write_buf: CFuncPtr4[CString, Ptr[fuse_bufvec], off_t, Ptr[
          fuse_file_info
        ], CInt],
        read_buf: CFuncPtr5[CString, Ptr[Ptr[fuse_bufvec]], size_t, off_t, Ptr[
          fuse_file_info
        ], CInt],
        flock: CFuncPtr3[CString, Ptr[fuse_file_info], CInt, CInt],
        fallocate: CFuncPtr5[CString, CInt, off_t, off_t, Ptr[
          fuse_file_info
        ], CInt],
        reserved00: CFuncPtr8[Ptr[Byte], Ptr[Byte], Ptr[Byte], Ptr[Byte], Ptr[
          Byte
        ], Ptr[Byte], Ptr[Byte], Ptr[Byte], CInt],
        reserved01: CFuncPtr8[Ptr[Byte], Ptr[Byte], Ptr[Byte], Ptr[Byte], Ptr[
          Byte
        ], Ptr[Byte], Ptr[Byte], Ptr[Byte], CInt],
        renamex: CFuncPtr3[CString, CString, CUnsignedInt, CInt],
        statfs_x: CFuncPtr2[CString, Ptr[statfs], CInt],
        setvolname: CFuncPtr1[CString, CInt],
        exchange: CFuncPtr3[CString, CString, CUnsignedLongInt, CInt],
        getxtimes: CFuncPtr3[CString, Ptr[timespec], Ptr[timespec], CInt],
        setbkuptime: CFuncPtr2[CString, Ptr[timespec], CInt],
        setchgtime: CFuncPtr2[CString, Ptr[timespec], CInt],
        setcrtime: CFuncPtr2[CString, Ptr[timespec], CInt],
        chflags: CFuncPtr2[CString, uint32_t, CInt],
        setattr_x: CFuncPtr2[CString, Ptr[setattr_x], CInt],
        fsetattr_x: CFuncPtr3[CString, Ptr[setattr_x], Ptr[
          fuse_file_info
        ], CInt]
    )(using Zone): Ptr[fuse_operations] =
      val ____ptr = apply()
      (!____ptr).getattr = getattr
      (!____ptr).readlink = readlink
      (!____ptr).getdir = getdir
      (!____ptr).mknod = mknod
      (!____ptr).mkdir = mkdir
      (!____ptr).unlink = unlink
      (!____ptr).rmdir = rmdir
      (!____ptr).symlink = symlink
      (!____ptr).rename = rename
      (!____ptr).link = link
      (!____ptr).chmod = chmod
      (!____ptr).chown = chown
      (!____ptr).truncate = truncate
      (!____ptr).utime = utime
      (!____ptr).open = open
      (!____ptr).read = read
      (!____ptr).write = write
      (!____ptr).statfs = statfs
      (!____ptr).flush = flush
      (!____ptr).release = release
      (!____ptr).fsync = fsync
      (!____ptr).setxattr = setxattr
      (!____ptr).getxattr = getxattr
      (!____ptr).listxattr = listxattr
      (!____ptr).removexattr = removexattr
      (!____ptr).opendir = opendir
      (!____ptr).readdir = readdir
      (!____ptr).releasedir = releasedir
      (!____ptr).fsyncdir = fsyncdir
      (!____ptr).init = init
      (!____ptr).destroy = destroy
      (!____ptr).access = access
      (!____ptr).create = create
      (!____ptr).ftruncate = ftruncate
      (!____ptr).fgetattr = fgetattr
      (!____ptr).lock = lock
      (!____ptr).utimens = utimens
      (!____ptr).bmap = bmap
      (!____ptr).flag_nullpath_ok = flag_nullpath_ok
      (!____ptr).flag_nopath = flag_nopath
      (!____ptr).flag_utime_omit_ok = flag_utime_omit_ok
      (!____ptr).flag_reserved = flag_reserved
      (!____ptr).ioctl = ioctl
      (!____ptr).poll = poll
      (!____ptr).write_buf = write_buf
      (!____ptr).read_buf = read_buf
      (!____ptr).flock = flock
      (!____ptr).fallocate = fallocate
      (!____ptr).reserved00 = reserved00
      (!____ptr).reserved01 = reserved01
      (!____ptr).renamex = renamex
      (!____ptr).statfs_x = statfs_x
      (!____ptr).setvolname = setvolname
      (!____ptr).exchange = exchange
      (!____ptr).getxtimes = getxtimes
      (!____ptr).setbkuptime = setbkuptime
      (!____ptr).setchgtime = setchgtime
      (!____ptr).setcrtime = setcrtime
      (!____ptr).chflags = chflags
      (!____ptr).setattr_x = setattr_x
      (!____ptr).fsetattr_x = fsetattr_x
      ____ptr
    end apply
    extension (struct: fuse_operations)
      def getattr: CFuncPtr2[CString, Ptr[stat], CInt] = !struct
        .at(offsets(0))
        .asInstanceOf[Ptr[CFuncPtr2[CString, Ptr[stat], CInt]]]
      def getattr_=(value: CFuncPtr2[CString, Ptr[stat], CInt]): Unit = !struct
        .at(offsets(0))
        .asInstanceOf[Ptr[CFuncPtr2[CString, Ptr[stat], CInt]]] = value
      def readlink: CFuncPtr3[CString, CString, size_t, CInt] = !struct
        .at(offsets(1))
        .asInstanceOf[Ptr[CFuncPtr3[CString, CString, size_t, CInt]]]
      def readlink_=(value: CFuncPtr3[CString, CString, size_t, CInt]): Unit =
        !struct
          .at(offsets(1))
          .asInstanceOf[Ptr[CFuncPtr3[CString, CString, size_t, CInt]]] = value
      def getdir: CFuncPtr3[CString, fuse_dirh_t, fuse_dirfil_t, CInt] = !struct
        .at(offsets(2))
        .asInstanceOf[Ptr[CFuncPtr3[CString, fuse_dirh_t, fuse_dirfil_t, CInt]]]
      def getdir_=(
          value: CFuncPtr3[CString, fuse_dirh_t, fuse_dirfil_t, CInt]
      ): Unit = !struct
        .at(offsets(2))
        .asInstanceOf[Ptr[
          CFuncPtr3[CString, fuse_dirh_t, fuse_dirfil_t, CInt]
        ]] = value
      def mknod: CFuncPtr3[CString, mode_t, dev_t, CInt] = !struct
        .at(offsets(3))
        .asInstanceOf[Ptr[CFuncPtr3[CString, mode_t, dev_t, CInt]]]
      def mknod_=(value: CFuncPtr3[CString, mode_t, dev_t, CInt]): Unit =
        !struct
          .at(offsets(3))
          .asInstanceOf[Ptr[CFuncPtr3[CString, mode_t, dev_t, CInt]]] = value
      def mkdir: CFuncPtr2[CString, mode_t, CInt] = !struct
        .at(offsets(4))
        .asInstanceOf[Ptr[CFuncPtr2[CString, mode_t, CInt]]]
      def mkdir_=(value: CFuncPtr2[CString, mode_t, CInt]): Unit = !struct
        .at(offsets(4))
        .asInstanceOf[Ptr[CFuncPtr2[CString, mode_t, CInt]]] = value
      def unlink: CFuncPtr1[CString, CInt] =
        !struct.at(offsets(5)).asInstanceOf[Ptr[CFuncPtr1[CString, CInt]]]
      def unlink_=(value: CFuncPtr1[CString, CInt]): Unit =
        !struct.at(offsets(5)).asInstanceOf[Ptr[CFuncPtr1[CString, CInt]]] =
          value
      def rmdir: CFuncPtr1[CString, CInt] =
        !struct.at(offsets(6)).asInstanceOf[Ptr[CFuncPtr1[CString, CInt]]]
      def rmdir_=(value: CFuncPtr1[CString, CInt]): Unit =
        !struct.at(offsets(6)).asInstanceOf[Ptr[CFuncPtr1[CString, CInt]]] =
          value
      def symlink: CFuncPtr2[CString, CString, CInt] = !struct
        .at(offsets(7))
        .asInstanceOf[Ptr[CFuncPtr2[CString, CString, CInt]]]
      def symlink_=(value: CFuncPtr2[CString, CString, CInt]): Unit = !struct
        .at(offsets(7))
        .asInstanceOf[Ptr[CFuncPtr2[CString, CString, CInt]]] = value
      def rename: CFuncPtr2[CString, CString, CInt] = !struct
        .at(offsets(8))
        .asInstanceOf[Ptr[CFuncPtr2[CString, CString, CInt]]]
      def rename_=(value: CFuncPtr2[CString, CString, CInt]): Unit = !struct
        .at(offsets(8))
        .asInstanceOf[Ptr[CFuncPtr2[CString, CString, CInt]]] = value
      def link: CFuncPtr2[CString, CString, CInt] = !struct
        .at(offsets(9))
        .asInstanceOf[Ptr[CFuncPtr2[CString, CString, CInt]]]
      def link_=(value: CFuncPtr2[CString, CString, CInt]): Unit = !struct
        .at(offsets(9))
        .asInstanceOf[Ptr[CFuncPtr2[CString, CString, CInt]]] = value
      def chmod: CFuncPtr2[CString, mode_t, CInt] = !struct
        .at(offsets(10))
        .asInstanceOf[Ptr[CFuncPtr2[CString, mode_t, CInt]]]
      def chmod_=(value: CFuncPtr2[CString, mode_t, CInt]): Unit = !struct
        .at(offsets(10))
        .asInstanceOf[Ptr[CFuncPtr2[CString, mode_t, CInt]]] = value
      def chown: CFuncPtr3[CString, uid_t, gid_t, CInt] = !struct
        .at(offsets(11))
        .asInstanceOf[Ptr[CFuncPtr3[CString, uid_t, gid_t, CInt]]]
      def chown_=(value: CFuncPtr3[CString, uid_t, gid_t, CInt]): Unit = !struct
        .at(offsets(11))
        .asInstanceOf[Ptr[CFuncPtr3[CString, uid_t, gid_t, CInt]]] = value
      def truncate: CFuncPtr2[CString, off_t, CInt] = !struct
        .at(offsets(12))
        .asInstanceOf[Ptr[CFuncPtr2[CString, off_t, CInt]]]
      def truncate_=(value: CFuncPtr2[CString, off_t, CInt]): Unit = !struct
        .at(offsets(12))
        .asInstanceOf[Ptr[CFuncPtr2[CString, off_t, CInt]]] = value
      def utime: CFuncPtr2[CString, Ptr[utimbuf], CInt] = !struct
        .at(offsets(13))
        .asInstanceOf[Ptr[CFuncPtr2[CString, Ptr[utimbuf], CInt]]]
      def utime_=(value: CFuncPtr2[CString, Ptr[utimbuf], CInt]): Unit = !struct
        .at(offsets(13))
        .asInstanceOf[Ptr[CFuncPtr2[CString, Ptr[utimbuf], CInt]]] = value
      def open: CFuncPtr2[CString, Ptr[fuse_file_info], CInt] = !struct
        .at(offsets(14))
        .asInstanceOf[Ptr[CFuncPtr2[CString, Ptr[fuse_file_info], CInt]]]
      def open_=(value: CFuncPtr2[CString, Ptr[fuse_file_info], CInt]): Unit =
        !struct
          .at(offsets(14))
          .asInstanceOf[Ptr[CFuncPtr2[CString, Ptr[fuse_file_info], CInt]]] =
          value
      def read: CFuncPtr5[CString, CString, size_t, off_t, Ptr[
        fuse_file_info
      ], CInt] = !struct
        .at(offsets(15))
        .asInstanceOf[Ptr[
          CFuncPtr5[CString, CString, size_t, off_t, Ptr[fuse_file_info], CInt]
        ]]
      def read_=(
          value: CFuncPtr5[CString, CString, size_t, off_t, Ptr[
            fuse_file_info
          ], CInt]
      ): Unit = !struct
        .at(offsets(15))
        .asInstanceOf[Ptr[
          CFuncPtr5[CString, CString, size_t, off_t, Ptr[fuse_file_info], CInt]
        ]] = value
      def write: CFuncPtr5[CString, CString, size_t, off_t, Ptr[
        fuse_file_info
      ], CInt] = !struct
        .at(offsets(16))
        .asInstanceOf[Ptr[
          CFuncPtr5[CString, CString, size_t, off_t, Ptr[fuse_file_info], CInt]
        ]]
      def write_=(
          value: CFuncPtr5[CString, CString, size_t, off_t, Ptr[
            fuse_file_info
          ], CInt]
      ): Unit = !struct
        .at(offsets(16))
        .asInstanceOf[Ptr[
          CFuncPtr5[CString, CString, size_t, off_t, Ptr[fuse_file_info], CInt]
        ]] = value
      def statfs: CFuncPtr2[CString, Ptr[statvfs], CInt] = !struct
        .at(offsets(17))
        .asInstanceOf[Ptr[CFuncPtr2[CString, Ptr[statvfs], CInt]]]
      def statfs_=(value: CFuncPtr2[CString, Ptr[statvfs], CInt]): Unit =
        !struct
          .at(offsets(17))
          .asInstanceOf[Ptr[CFuncPtr2[CString, Ptr[statvfs], CInt]]] = value
      def flush: CFuncPtr2[CString, Ptr[fuse_file_info], CInt] = !struct
        .at(offsets(18))
        .asInstanceOf[Ptr[CFuncPtr2[CString, Ptr[fuse_file_info], CInt]]]
      def flush_=(value: CFuncPtr2[CString, Ptr[fuse_file_info], CInt]): Unit =
        !struct
          .at(offsets(18))
          .asInstanceOf[Ptr[CFuncPtr2[CString, Ptr[fuse_file_info], CInt]]] =
          value
      def release: CFuncPtr2[CString, Ptr[fuse_file_info], CInt] = !struct
        .at(offsets(19))
        .asInstanceOf[Ptr[CFuncPtr2[CString, Ptr[fuse_file_info], CInt]]]
      def release_=(
          value: CFuncPtr2[CString, Ptr[fuse_file_info], CInt]
      ): Unit = !struct
        .at(offsets(19))
        .asInstanceOf[Ptr[CFuncPtr2[CString, Ptr[fuse_file_info], CInt]]] =
        value
      def fsync: CFuncPtr3[CString, CInt, Ptr[fuse_file_info], CInt] = !struct
        .at(offsets(20))
        .asInstanceOf[Ptr[CFuncPtr3[CString, CInt, Ptr[fuse_file_info], CInt]]]
      def fsync_=(
          value: CFuncPtr3[CString, CInt, Ptr[fuse_file_info], CInt]
      ): Unit = !struct
        .at(offsets(20))
        .asInstanceOf[Ptr[
          CFuncPtr3[CString, CInt, Ptr[fuse_file_info], CInt]
        ]] = value
      def setxattr
          : CFuncPtr6[CString, CString, CString, size_t, CInt, uint32_t, CInt] =
        !struct
          .at(offsets(21))
          .asInstanceOf[Ptr[
            CFuncPtr6[CString, CString, CString, size_t, CInt, uint32_t, CInt]
          ]]
      def setxattr_=(
          value: CFuncPtr6[
            CString,
            CString,
            CString,
            size_t,
            CInt,
            uint32_t,
            CInt
          ]
      ): Unit = !struct
        .at(offsets(21))
        .asInstanceOf[Ptr[
          CFuncPtr6[CString, CString, CString, size_t, CInt, uint32_t, CInt]
        ]] = value
      def getxattr
          : CFuncPtr5[CString, CString, CString, size_t, uint32_t, CInt] =
        !struct
          .at(offsets(22))
          .asInstanceOf[Ptr[
            CFuncPtr5[CString, CString, CString, size_t, uint32_t, CInt]
          ]]
      def getxattr_=(
          value: CFuncPtr5[CString, CString, CString, size_t, uint32_t, CInt]
      ): Unit = !struct
        .at(offsets(22))
        .asInstanceOf[Ptr[
          CFuncPtr5[CString, CString, CString, size_t, uint32_t, CInt]
        ]] = value
      def listxattr: CFuncPtr3[CString, CString, size_t, CInt] = !struct
        .at(offsets(23))
        .asInstanceOf[Ptr[CFuncPtr3[CString, CString, size_t, CInt]]]
      def listxattr_=(value: CFuncPtr3[CString, CString, size_t, CInt]): Unit =
        !struct
          .at(offsets(23))
          .asInstanceOf[Ptr[CFuncPtr3[CString, CString, size_t, CInt]]] = value
      def removexattr: CFuncPtr2[CString, CString, CInt] = !struct
        .at(offsets(24))
        .asInstanceOf[Ptr[CFuncPtr2[CString, CString, CInt]]]
      def removexattr_=(value: CFuncPtr2[CString, CString, CInt]): Unit =
        !struct
          .at(offsets(24))
          .asInstanceOf[Ptr[CFuncPtr2[CString, CString, CInt]]] = value
      def opendir: CFuncPtr2[CString, Ptr[fuse_file_info], CInt] = !struct
        .at(offsets(25))
        .asInstanceOf[Ptr[CFuncPtr2[CString, Ptr[fuse_file_info], CInt]]]
      def opendir_=(
          value: CFuncPtr2[CString, Ptr[fuse_file_info], CInt]
      ): Unit = !struct
        .at(offsets(25))
        .asInstanceOf[Ptr[CFuncPtr2[CString, Ptr[fuse_file_info], CInt]]] =
        value
      def readdir: CFuncPtr5[CString, Ptr[Byte], fuse_fill_dir_t, off_t, Ptr[
        fuse_file_info
      ], CInt] = !struct
        .at(offsets(26))
        .asInstanceOf[Ptr[CFuncPtr5[CString, Ptr[
          Byte
        ], fuse_fill_dir_t, off_t, Ptr[fuse_file_info], CInt]]]
      def readdir_=(
          value: CFuncPtr5[CString, Ptr[Byte], fuse_fill_dir_t, off_t, Ptr[
            fuse_file_info
          ], CInt]
      ): Unit = !struct
        .at(offsets(26))
        .asInstanceOf[Ptr[CFuncPtr5[CString, Ptr[
          Byte
        ], fuse_fill_dir_t, off_t, Ptr[fuse_file_info], CInt]]] = value
      def releasedir: CFuncPtr2[CString, Ptr[fuse_file_info], CInt] = !struct
        .at(offsets(27))
        .asInstanceOf[Ptr[CFuncPtr2[CString, Ptr[fuse_file_info], CInt]]]
      def releasedir_=(
          value: CFuncPtr2[CString, Ptr[fuse_file_info], CInt]
      ): Unit = !struct
        .at(offsets(27))
        .asInstanceOf[Ptr[CFuncPtr2[CString, Ptr[fuse_file_info], CInt]]] =
        value
      def fsyncdir
          : CFuncPtr3[CString, CInt, Ptr[fuse_file_info], CInt] = !struct
        .at(offsets(28))
        .asInstanceOf[Ptr[CFuncPtr3[CString, CInt, Ptr[fuse_file_info], CInt]]]
      def fsyncdir_=(
          value: CFuncPtr3[CString, CInt, Ptr[fuse_file_info], CInt]
      ): Unit = !struct
        .at(offsets(28))
        .asInstanceOf[Ptr[
          CFuncPtr3[CString, CInt, Ptr[fuse_file_info], CInt]
        ]] = value
      def init: CFuncPtr1[Ptr[fuse_conn_info], Ptr[Byte]] = !struct
        .at(offsets(29))
        .asInstanceOf[Ptr[CFuncPtr1[Ptr[fuse_conn_info], Ptr[Byte]]]]
      def init_=(value: CFuncPtr1[Ptr[fuse_conn_info], Ptr[Byte]]): Unit =
        !struct
          .at(offsets(29))
          .asInstanceOf[Ptr[CFuncPtr1[Ptr[fuse_conn_info], Ptr[Byte]]]] = value
      def destroy: CFuncPtr1[Ptr[Byte], Unit] =
        !struct.at(offsets(30)).asInstanceOf[Ptr[CFuncPtr1[Ptr[Byte], Unit]]]
      def destroy_=(value: CFuncPtr1[Ptr[Byte], Unit]): Unit =
        !struct.at(offsets(30)).asInstanceOf[Ptr[CFuncPtr1[Ptr[Byte], Unit]]] =
          value
      def access: CFuncPtr2[CString, CInt, CInt] = !struct
        .at(offsets(31))
        .asInstanceOf[Ptr[CFuncPtr2[CString, CInt, CInt]]]
      def access_=(value: CFuncPtr2[CString, CInt, CInt]): Unit = !struct
        .at(offsets(31))
        .asInstanceOf[Ptr[CFuncPtr2[CString, CInt, CInt]]] = value
      def create: CFuncPtr3[CString, mode_t, Ptr[fuse_file_info], CInt] =
        !struct
          .at(offsets(32))
          .asInstanceOf[Ptr[
            CFuncPtr3[CString, mode_t, Ptr[fuse_file_info], CInt]
          ]]
      def create_=(
          value: CFuncPtr3[CString, mode_t, Ptr[fuse_file_info], CInt]
      ): Unit = !struct
        .at(offsets(32))
        .asInstanceOf[Ptr[
          CFuncPtr3[CString, mode_t, Ptr[fuse_file_info], CInt]
        ]] = value
      def ftruncate
          : CFuncPtr3[CString, off_t, Ptr[fuse_file_info], CInt] = !struct
        .at(offsets(33))
        .asInstanceOf[Ptr[CFuncPtr3[CString, off_t, Ptr[fuse_file_info], CInt]]]
      def ftruncate_=(
          value: CFuncPtr3[CString, off_t, Ptr[fuse_file_info], CInt]
      ): Unit = !struct
        .at(offsets(33))
        .asInstanceOf[Ptr[
          CFuncPtr3[CString, off_t, Ptr[fuse_file_info], CInt]
        ]] = value
      def fgetattr: CFuncPtr3[CString, Ptr[stat], Ptr[fuse_file_info], CInt] =
        !struct
          .at(offsets(34))
          .asInstanceOf[Ptr[
            CFuncPtr3[CString, Ptr[stat], Ptr[fuse_file_info], CInt]
          ]]
      def fgetattr_=(
          value: CFuncPtr3[CString, Ptr[stat], Ptr[fuse_file_info], CInt]
      ): Unit = !struct
        .at(offsets(34))
        .asInstanceOf[Ptr[
          CFuncPtr3[CString, Ptr[stat], Ptr[fuse_file_info], CInt]
        ]] = value
      def lock
          : CFuncPtr4[CString, Ptr[fuse_file_info], CInt, Ptr[flock], CInt] =
        !struct
          .at(offsets(35))
          .asInstanceOf[Ptr[
            CFuncPtr4[CString, Ptr[fuse_file_info], CInt, Ptr[flock], CInt]
          ]]
      def lock_=(
          value: CFuncPtr4[CString, Ptr[fuse_file_info], CInt, Ptr[flock], CInt]
      ): Unit = !struct
        .at(offsets(35))
        .asInstanceOf[Ptr[
          CFuncPtr4[CString, Ptr[fuse_file_info], CInt, Ptr[flock], CInt]
        ]] = value
      def utimens: CFuncPtr2[CString, CArray[timespec, Nat._2], CInt] = !struct
        .at(offsets(36))
        .asInstanceOf[Ptr[CFuncPtr2[CString, CArray[timespec, Nat._2], CInt]]]
      def utimens_=(
          value: CFuncPtr2[CString, CArray[timespec, Nat._2], CInt]
      ): Unit = !struct
        .at(offsets(36))
        .asInstanceOf[Ptr[CFuncPtr2[CString, CArray[timespec, Nat._2], CInt]]] =
        value
      def bmap: CFuncPtr3[CString, size_t, Ptr[uint64_t], CInt] = !struct
        .at(offsets(37))
        .asInstanceOf[Ptr[CFuncPtr3[CString, size_t, Ptr[uint64_t], CInt]]]
      def bmap_=(value: CFuncPtr3[CString, size_t, Ptr[uint64_t], CInt]): Unit =
        !struct
          .at(offsets(37))
          .asInstanceOf[Ptr[CFuncPtr3[CString, size_t, Ptr[uint64_t], CInt]]] =
          value
      def flag_nullpath_ok: CUnsignedInt =
        !struct.at(offsets(38)).asInstanceOf[Ptr[CUnsignedInt]]
      def flag_nullpath_ok_=(value: CUnsignedInt): Unit =
        !struct.at(offsets(38)).asInstanceOf[Ptr[CUnsignedInt]] = value
      def flag_nopath: CUnsignedInt =
        !struct.at(offsets(39)).asInstanceOf[Ptr[CUnsignedInt]]
      def flag_nopath_=(value: CUnsignedInt): Unit =
        !struct.at(offsets(39)).asInstanceOf[Ptr[CUnsignedInt]] = value
      def flag_utime_omit_ok: CUnsignedInt =
        !struct.at(offsets(40)).asInstanceOf[Ptr[CUnsignedInt]]
      def flag_utime_omit_ok_=(value: CUnsignedInt): Unit =
        !struct.at(offsets(40)).asInstanceOf[Ptr[CUnsignedInt]] = value
      def flag_reserved: CUnsignedInt =
        !struct.at(offsets(41)).asInstanceOf[Ptr[CUnsignedInt]]
      def flag_reserved_=(value: CUnsignedInt): Unit =
        !struct.at(offsets(41)).asInstanceOf[Ptr[CUnsignedInt]] = value
      def ioctl: CFuncPtr6[CString, CInt, Ptr[Byte], Ptr[
        fuse_file_info
      ], CUnsignedInt, Ptr[Byte], CInt] = !struct
        .at(offsets(42))
        .asInstanceOf[Ptr[CFuncPtr6[CString, CInt, Ptr[Byte], Ptr[
          fuse_file_info
        ], CUnsignedInt, Ptr[Byte], CInt]]]
      def ioctl_=(
          value: CFuncPtr6[CString, CInt, Ptr[Byte], Ptr[
            fuse_file_info
          ], CUnsignedInt, Ptr[Byte], CInt]
      ): Unit = !struct
        .at(offsets(42))
        .asInstanceOf[Ptr[CFuncPtr6[CString, CInt, Ptr[Byte], Ptr[
          fuse_file_info
        ], CUnsignedInt, Ptr[Byte], CInt]]] = value
      def poll: CFuncPtr4[CString, Ptr[fuse_file_info], Ptr[
        fuse_pollhandle
      ], Ptr[CUnsignedInt], CInt] = !struct
        .at(offsets(43))
        .asInstanceOf[Ptr[CFuncPtr4[CString, Ptr[fuse_file_info], Ptr[
          fuse_pollhandle
        ], Ptr[CUnsignedInt], CInt]]]
      def poll_=(
          value: CFuncPtr4[CString, Ptr[fuse_file_info], Ptr[
            fuse_pollhandle
          ], Ptr[CUnsignedInt], CInt]
      ): Unit = !struct
        .at(offsets(43))
        .asInstanceOf[Ptr[CFuncPtr4[CString, Ptr[fuse_file_info], Ptr[
          fuse_pollhandle
        ], Ptr[CUnsignedInt], CInt]]] = value
      def write_buf: CFuncPtr4[CString, Ptr[fuse_bufvec], off_t, Ptr[
        fuse_file_info
      ], CInt] = !struct
        .at(offsets(44))
        .asInstanceOf[Ptr[
          CFuncPtr4[CString, Ptr[fuse_bufvec], off_t, Ptr[fuse_file_info], CInt]
        ]]
      def write_buf_=(
          value: CFuncPtr4[CString, Ptr[fuse_bufvec], off_t, Ptr[
            fuse_file_info
          ], CInt]
      ): Unit = !struct
        .at(offsets(44))
        .asInstanceOf[Ptr[
          CFuncPtr4[CString, Ptr[fuse_bufvec], off_t, Ptr[fuse_file_info], CInt]
        ]] = value
      def read_buf: CFuncPtr5[CString, Ptr[
        Ptr[fuse_bufvec]
      ], size_t, off_t, Ptr[fuse_file_info], CInt] = !struct
        .at(offsets(45))
        .asInstanceOf[Ptr[CFuncPtr5[CString, Ptr[
          Ptr[fuse_bufvec]
        ], size_t, off_t, Ptr[fuse_file_info], CInt]]]
      def read_buf_=(
          value: CFuncPtr5[CString, Ptr[Ptr[fuse_bufvec]], size_t, off_t, Ptr[
            fuse_file_info
          ], CInt]
      ): Unit = !struct
        .at(offsets(45))
        .asInstanceOf[Ptr[CFuncPtr5[CString, Ptr[
          Ptr[fuse_bufvec]
        ], size_t, off_t, Ptr[fuse_file_info], CInt]]] = value
      def flock: CFuncPtr3[CString, Ptr[fuse_file_info], CInt, CInt] = !struct
        .at(offsets(46))
        .asInstanceOf[Ptr[CFuncPtr3[CString, Ptr[fuse_file_info], CInt, CInt]]]
      def flock_=(
          value: CFuncPtr3[CString, Ptr[fuse_file_info], CInt, CInt]
      ): Unit = !struct
        .at(offsets(46))
        .asInstanceOf[Ptr[
          CFuncPtr3[CString, Ptr[fuse_file_info], CInt, CInt]
        ]] = value
      def fallocate
          : CFuncPtr5[CString, CInt, off_t, off_t, Ptr[fuse_file_info], CInt] =
        !struct
          .at(offsets(47))
          .asInstanceOf[Ptr[
            CFuncPtr5[CString, CInt, off_t, off_t, Ptr[fuse_file_info], CInt]
          ]]
      def fallocate_=(
          value: CFuncPtr5[CString, CInt, off_t, off_t, Ptr[
            fuse_file_info
          ], CInt]
      ): Unit = !struct
        .at(offsets(47))
        .asInstanceOf[Ptr[
          CFuncPtr5[CString, CInt, off_t, off_t, Ptr[fuse_file_info], CInt]
        ]] = value
      def reserved00: CFuncPtr8[Ptr[Byte], Ptr[Byte], Ptr[Byte], Ptr[Byte], Ptr[
        Byte
      ], Ptr[Byte], Ptr[Byte], Ptr[Byte], CInt] = !struct
        .at(offsets(48))
        .asInstanceOf[Ptr[CFuncPtr8[Ptr[Byte], Ptr[Byte], Ptr[Byte], Ptr[
          Byte
        ], Ptr[Byte], Ptr[Byte], Ptr[Byte], Ptr[Byte], CInt]]]
      def reserved00_=(
          value: CFuncPtr8[Ptr[Byte], Ptr[Byte], Ptr[Byte], Ptr[Byte], Ptr[
            Byte
          ], Ptr[Byte], Ptr[Byte], Ptr[Byte], CInt]
      ): Unit = !struct
        .at(offsets(48))
        .asInstanceOf[Ptr[CFuncPtr8[Ptr[Byte], Ptr[Byte], Ptr[Byte], Ptr[
          Byte
        ], Ptr[Byte], Ptr[Byte], Ptr[Byte], Ptr[Byte], CInt]]] = value
      def reserved01: CFuncPtr8[Ptr[Byte], Ptr[Byte], Ptr[Byte], Ptr[Byte], Ptr[
        Byte
      ], Ptr[Byte], Ptr[Byte], Ptr[Byte], CInt] = !struct
        .at(offsets(49))
        .asInstanceOf[Ptr[CFuncPtr8[Ptr[Byte], Ptr[Byte], Ptr[Byte], Ptr[
          Byte
        ], Ptr[Byte], Ptr[Byte], Ptr[Byte], Ptr[Byte], CInt]]]
      def reserved01_=(
          value: CFuncPtr8[Ptr[Byte], Ptr[Byte], Ptr[Byte], Ptr[Byte], Ptr[
            Byte
          ], Ptr[Byte], Ptr[Byte], Ptr[Byte], CInt]
      ): Unit = !struct
        .at(offsets(49))
        .asInstanceOf[Ptr[CFuncPtr8[Ptr[Byte], Ptr[Byte], Ptr[Byte], Ptr[
          Byte
        ], Ptr[Byte], Ptr[Byte], Ptr[Byte], Ptr[Byte], CInt]]] = value
      def renamex: CFuncPtr3[CString, CString, CUnsignedInt, CInt] = !struct
        .at(offsets(50))
        .asInstanceOf[Ptr[CFuncPtr3[CString, CString, CUnsignedInt, CInt]]]
      def renamex_=(
          value: CFuncPtr3[CString, CString, CUnsignedInt, CInt]
      ): Unit = !struct
        .at(offsets(50))
        .asInstanceOf[Ptr[CFuncPtr3[CString, CString, CUnsignedInt, CInt]]] =
        value
      def statfs_x: CFuncPtr2[CString, Ptr[statfs], CInt] = !struct
        .at(offsets(51))
        .asInstanceOf[Ptr[CFuncPtr2[CString, Ptr[statfs], CInt]]]
      def statfs_x_=(value: CFuncPtr2[CString, Ptr[statfs], CInt]): Unit =
        !struct
          .at(offsets(51))
          .asInstanceOf[Ptr[CFuncPtr2[CString, Ptr[statfs], CInt]]] = value
      def setvolname: CFuncPtr1[CString, CInt] =
        !struct.at(offsets(52)).asInstanceOf[Ptr[CFuncPtr1[CString, CInt]]]
      def setvolname_=(value: CFuncPtr1[CString, CInt]): Unit =
        !struct.at(offsets(52)).asInstanceOf[Ptr[CFuncPtr1[CString, CInt]]] =
          value
      def exchange
          : CFuncPtr3[CString, CString, CUnsignedLongInt, CInt] = !struct
        .at(offsets(53))
        .asInstanceOf[Ptr[CFuncPtr3[CString, CString, CUnsignedLongInt, CInt]]]
      def exchange_=(
          value: CFuncPtr3[CString, CString, CUnsignedLongInt, CInt]
      ): Unit = !struct
        .at(offsets(53))
        .asInstanceOf[Ptr[
          CFuncPtr3[CString, CString, CUnsignedLongInt, CInt]
        ]] = value
      def getxtimes: CFuncPtr3[CString, Ptr[timespec], Ptr[timespec], CInt] =
        !struct
          .at(offsets(54))
          .asInstanceOf[Ptr[
            CFuncPtr3[CString, Ptr[timespec], Ptr[timespec], CInt]
          ]]
      def getxtimes_=(
          value: CFuncPtr3[CString, Ptr[timespec], Ptr[timespec], CInt]
      ): Unit = !struct
        .at(offsets(54))
        .asInstanceOf[Ptr[
          CFuncPtr3[CString, Ptr[timespec], Ptr[timespec], CInt]
        ]] = value
      def setbkuptime: CFuncPtr2[CString, Ptr[timespec], CInt] = !struct
        .at(offsets(55))
        .asInstanceOf[Ptr[CFuncPtr2[CString, Ptr[timespec], CInt]]]
      def setbkuptime_=(value: CFuncPtr2[CString, Ptr[timespec], CInt]): Unit =
        !struct
          .at(offsets(55))
          .asInstanceOf[Ptr[CFuncPtr2[CString, Ptr[timespec], CInt]]] = value
      def setchgtime: CFuncPtr2[CString, Ptr[timespec], CInt] = !struct
        .at(offsets(56))
        .asInstanceOf[Ptr[CFuncPtr2[CString, Ptr[timespec], CInt]]]
      def setchgtime_=(value: CFuncPtr2[CString, Ptr[timespec], CInt]): Unit =
        !struct
          .at(offsets(56))
          .asInstanceOf[Ptr[CFuncPtr2[CString, Ptr[timespec], CInt]]] = value
      def setcrtime: CFuncPtr2[CString, Ptr[timespec], CInt] = !struct
        .at(offsets(57))
        .asInstanceOf[Ptr[CFuncPtr2[CString, Ptr[timespec], CInt]]]
      def setcrtime_=(value: CFuncPtr2[CString, Ptr[timespec], CInt]): Unit =
        !struct
          .at(offsets(57))
          .asInstanceOf[Ptr[CFuncPtr2[CString, Ptr[timespec], CInt]]] = value
      def chflags: CFuncPtr2[CString, uint32_t, CInt] = !struct
        .at(offsets(58))
        .asInstanceOf[Ptr[CFuncPtr2[CString, uint32_t, CInt]]]
      def chflags_=(value: CFuncPtr2[CString, uint32_t, CInt]): Unit = !struct
        .at(offsets(58))
        .asInstanceOf[Ptr[CFuncPtr2[CString, uint32_t, CInt]]] = value
      def setattr_x: CFuncPtr2[CString, Ptr[setattr_x], CInt] = !struct
        .at(offsets(59))
        .asInstanceOf[Ptr[CFuncPtr2[CString, Ptr[setattr_x], CInt]]]
      def setattr_x_=(value: CFuncPtr2[CString, Ptr[setattr_x], CInt]): Unit =
        !struct
          .at(offsets(59))
          .asInstanceOf[Ptr[CFuncPtr2[CString, Ptr[setattr_x], CInt]]] = value
      def fsetattr_x
          : CFuncPtr3[CString, Ptr[setattr_x], Ptr[fuse_file_info], CInt] =
        !struct
          .at(offsets(60))
          .asInstanceOf[Ptr[
            CFuncPtr3[CString, Ptr[setattr_x], Ptr[fuse_file_info], CInt]
          ]]
      def fsetattr_x_=(
          value: CFuncPtr3[CString, Ptr[setattr_x], Ptr[fuse_file_info], CInt]
      ): Unit = !struct
        .at(offsets(60))
        .asInstanceOf[Ptr[
          CFuncPtr3[CString, Ptr[setattr_x], Ptr[fuse_file_info], CInt]
        ]] = value
    end extension
    val offsets: Array[Int] =
      val res = Array.ofDim[Int](61)
      def align(offset: Int, alignment: Int) =
        val alignmentMask = alignment - 1
        val padding =
          if (offset & alignmentMask) == 0 then 0
          else alignment - (offset & alignmentMask)
        offset + padding
      end align

      res(0) = align(0, alignmentof[CFuncPtr2[CString, Ptr[stat], CInt]].toInt)
      res(1) = align(
        res(0) + sizeof[CFuncPtr2[CString, Ptr[stat], CInt]].toInt,
        alignmentof[CFuncPtr3[CString, CString, size_t, CInt]].toInt
      )
      res(2) = align(
        res(1) + sizeof[CFuncPtr3[CString, CString, size_t, CInt]].toInt,
        alignmentof[CFuncPtr3[CString, fuse_dirh_t, fuse_dirfil_t, CInt]].toInt
      )
      res(3) = align(
        res(2) + sizeof[
          CFuncPtr3[CString, fuse_dirh_t, fuse_dirfil_t, CInt]
        ].toInt,
        alignmentof[CFuncPtr3[CString, mode_t, dev_t, CInt]].toInt
      )
      res(4) = align(
        res(3) + sizeof[CFuncPtr3[CString, mode_t, dev_t, CInt]].toInt,
        alignmentof[CFuncPtr2[CString, mode_t, CInt]].toInt
      )
      res(5) = align(
        res(4) + sizeof[CFuncPtr2[CString, mode_t, CInt]].toInt,
        alignmentof[CFuncPtr1[CString, CInt]].toInt
      )
      res(6) = align(
        res(5) + sizeof[CFuncPtr1[CString, CInt]].toInt,
        alignmentof[CFuncPtr1[CString, CInt]].toInt
      )
      res(7) = align(
        res(6) + sizeof[CFuncPtr1[CString, CInt]].toInt,
        alignmentof[CFuncPtr2[CString, CString, CInt]].toInt
      )
      res(8) = align(
        res(7) + sizeof[CFuncPtr2[CString, CString, CInt]].toInt,
        alignmentof[CFuncPtr2[CString, CString, CInt]].toInt
      )
      res(9) = align(
        res(8) + sizeof[CFuncPtr2[CString, CString, CInt]].toInt,
        alignmentof[CFuncPtr2[CString, CString, CInt]].toInt
      )
      res(10) = align(
        res(9) + sizeof[CFuncPtr2[CString, CString, CInt]].toInt,
        alignmentof[CFuncPtr2[CString, mode_t, CInt]].toInt
      )
      res(11) = align(
        res(10) + sizeof[CFuncPtr2[CString, mode_t, CInt]].toInt,
        alignmentof[CFuncPtr3[CString, uid_t, gid_t, CInt]].toInt
      )
      res(12) = align(
        res(11) + sizeof[CFuncPtr3[CString, uid_t, gid_t, CInt]].toInt,
        alignmentof[CFuncPtr2[CString, off_t, CInt]].toInt
      )
      res(13) = align(
        res(12) + sizeof[CFuncPtr2[CString, off_t, CInt]].toInt,
        alignmentof[CFuncPtr2[CString, Ptr[utimbuf], CInt]].toInt
      )
      res(14) = align(
        res(13) + sizeof[CFuncPtr2[CString, Ptr[utimbuf], CInt]].toInt,
        alignmentof[CFuncPtr2[CString, Ptr[fuse_file_info], CInt]].toInt
      )
      res(15) = align(
        res(14) + sizeof[CFuncPtr2[CString, Ptr[fuse_file_info], CInt]].toInt,
        alignmentof[
          CFuncPtr5[CString, CString, size_t, off_t, Ptr[fuse_file_info], CInt]
        ].toInt
      )
      res(16) = align(
        res(15) + sizeof[
          CFuncPtr5[CString, CString, size_t, off_t, Ptr[fuse_file_info], CInt]
        ].toInt,
        alignmentof[
          CFuncPtr5[CString, CString, size_t, off_t, Ptr[fuse_file_info], CInt]
        ].toInt
      )
      res(17) = align(
        res(16) + sizeof[
          CFuncPtr5[CString, CString, size_t, off_t, Ptr[fuse_file_info], CInt]
        ].toInt,
        alignmentof[CFuncPtr2[CString, Ptr[statvfs], CInt]].toInt
      )
      res(18) = align(
        res(17) + sizeof[CFuncPtr2[CString, Ptr[statvfs], CInt]].toInt,
        alignmentof[CFuncPtr2[CString, Ptr[fuse_file_info], CInt]].toInt
      )
      res(19) = align(
        res(18) + sizeof[CFuncPtr2[CString, Ptr[fuse_file_info], CInt]].toInt,
        alignmentof[CFuncPtr2[CString, Ptr[fuse_file_info], CInt]].toInt
      )
      res(20) = align(
        res(19) + sizeof[CFuncPtr2[CString, Ptr[fuse_file_info], CInt]].toInt,
        alignmentof[CFuncPtr3[CString, CInt, Ptr[fuse_file_info], CInt]].toInt
      )
      res(21) = align(
        res(20) + sizeof[
          CFuncPtr3[CString, CInt, Ptr[fuse_file_info], CInt]
        ].toInt,
        alignmentof[
          CFuncPtr6[CString, CString, CString, size_t, CInt, uint32_t, CInt]
        ].toInt
      )
      res(22) = align(
        res(21) + sizeof[
          CFuncPtr6[CString, CString, CString, size_t, CInt, uint32_t, CInt]
        ].toInt,
        alignmentof[
          CFuncPtr5[CString, CString, CString, size_t, uint32_t, CInt]
        ].toInt
      )
      res(23) = align(
        res(22) + sizeof[
          CFuncPtr5[CString, CString, CString, size_t, uint32_t, CInt]
        ].toInt,
        alignmentof[CFuncPtr3[CString, CString, size_t, CInt]].toInt
      )
      res(24) = align(
        res(23) + sizeof[CFuncPtr3[CString, CString, size_t, CInt]].toInt,
        alignmentof[CFuncPtr2[CString, CString, CInt]].toInt
      )
      res(25) = align(
        res(24) + sizeof[CFuncPtr2[CString, CString, CInt]].toInt,
        alignmentof[CFuncPtr2[CString, Ptr[fuse_file_info], CInt]].toInt
      )
      res(26) = align(
        res(25) + sizeof[CFuncPtr2[CString, Ptr[fuse_file_info], CInt]].toInt,
        alignmentof[CFuncPtr5[CString, Ptr[Byte], fuse_fill_dir_t, off_t, Ptr[
          fuse_file_info
        ], CInt]].toInt
      )
      res(27) = align(
        res(26) + sizeof[CFuncPtr5[CString, Ptr[
          Byte
        ], fuse_fill_dir_t, off_t, Ptr[fuse_file_info], CInt]].toInt,
        alignmentof[CFuncPtr2[CString, Ptr[fuse_file_info], CInt]].toInt
      )
      res(28) = align(
        res(27) + sizeof[CFuncPtr2[CString, Ptr[fuse_file_info], CInt]].toInt,
        alignmentof[CFuncPtr3[CString, CInt, Ptr[fuse_file_info], CInt]].toInt
      )
      res(29) = align(
        res(28) + sizeof[
          CFuncPtr3[CString, CInt, Ptr[fuse_file_info], CInt]
        ].toInt,
        alignmentof[CFuncPtr1[Ptr[fuse_conn_info], Ptr[Byte]]].toInt
      )
      res(30) = align(
        res(29) + sizeof[CFuncPtr1[Ptr[fuse_conn_info], Ptr[Byte]]].toInt,
        alignmentof[CFuncPtr1[Ptr[Byte], Unit]].toInt
      )
      res(31) = align(
        res(30) + sizeof[CFuncPtr1[Ptr[Byte], Unit]].toInt,
        alignmentof[CFuncPtr2[CString, CInt, CInt]].toInt
      )
      res(32) = align(
        res(31) + sizeof[CFuncPtr2[CString, CInt, CInt]].toInt,
        alignmentof[CFuncPtr3[CString, mode_t, Ptr[fuse_file_info], CInt]].toInt
      )
      res(33) = align(
        res(32) + sizeof[
          CFuncPtr3[CString, mode_t, Ptr[fuse_file_info], CInt]
        ].toInt,
        alignmentof[CFuncPtr3[CString, off_t, Ptr[fuse_file_info], CInt]].toInt
      )
      res(34) = align(
        res(33) + sizeof[
          CFuncPtr3[CString, off_t, Ptr[fuse_file_info], CInt]
        ].toInt,
        alignmentof[
          CFuncPtr3[CString, Ptr[stat], Ptr[fuse_file_info], CInt]
        ].toInt
      )
      res(35) = align(
        res(34) + sizeof[
          CFuncPtr3[CString, Ptr[stat], Ptr[fuse_file_info], CInt]
        ].toInt,
        alignmentof[
          CFuncPtr4[CString, Ptr[fuse_file_info], CInt, Ptr[flock], CInt]
        ].toInt
      )
      res(36) = align(
        res(35) + sizeof[
          CFuncPtr4[CString, Ptr[fuse_file_info], CInt, Ptr[flock], CInt]
        ].toInt,
        alignmentof[CFuncPtr2[CString, CArray[timespec, Nat._2], CInt]].toInt
      )
      res(37) = align(
        res(36) + sizeof[
          CFuncPtr2[CString, CArray[timespec, Nat._2], CInt]
        ].toInt,
        alignmentof[CFuncPtr3[CString, size_t, Ptr[uint64_t], CInt]].toInt
      )
      res(38) = align(
        res(37) + sizeof[CFuncPtr3[CString, size_t, Ptr[uint64_t], CInt]].toInt,
        alignmentof[CUnsignedInt].toInt
      )
      res(39) = align(
        res(38) + sizeof[CUnsignedInt].toInt,
        alignmentof[CUnsignedInt].toInt
      )
      res(40) = align(
        res(39) + sizeof[CUnsignedInt].toInt,
        alignmentof[CUnsignedInt].toInt
      )
      res(41) = align(
        res(40) + sizeof[CUnsignedInt].toInt,
        alignmentof[CUnsignedInt].toInt
      )
      res(42) = align(
        res(41) + sizeof[CUnsignedInt].toInt,
        alignmentof[CFuncPtr6[CString, CInt, Ptr[Byte], Ptr[
          fuse_file_info
        ], CUnsignedInt, Ptr[Byte], CInt]].toInt
      )
      res(43) = align(
        res(42) + sizeof[CFuncPtr6[CString, CInt, Ptr[Byte], Ptr[
          fuse_file_info
        ], CUnsignedInt, Ptr[Byte], CInt]].toInt,
        alignmentof[CFuncPtr4[CString, Ptr[fuse_file_info], Ptr[
          fuse_pollhandle
        ], Ptr[CUnsignedInt], CInt]].toInt
      )
      res(44) = align(
        res(43) + sizeof[CFuncPtr4[CString, Ptr[fuse_file_info], Ptr[
          fuse_pollhandle
        ], Ptr[CUnsignedInt], CInt]].toInt,
        alignmentof[
          CFuncPtr4[CString, Ptr[fuse_bufvec], off_t, Ptr[fuse_file_info], CInt]
        ].toInt
      )
      res(45) = align(
        res(44) + sizeof[
          CFuncPtr4[CString, Ptr[fuse_bufvec], off_t, Ptr[fuse_file_info], CInt]
        ].toInt,
        alignmentof[CFuncPtr5[CString, Ptr[
          Ptr[fuse_bufvec]
        ], size_t, off_t, Ptr[fuse_file_info], CInt]].toInt
      )
      res(46) = align(
        res(45) + sizeof[CFuncPtr5[CString, Ptr[
          Ptr[fuse_bufvec]
        ], size_t, off_t, Ptr[fuse_file_info], CInt]].toInt,
        alignmentof[CFuncPtr3[CString, Ptr[fuse_file_info], CInt, CInt]].toInt
      )
      res(47) = align(
        res(46) + sizeof[
          CFuncPtr3[CString, Ptr[fuse_file_info], CInt, CInt]
        ].toInt,
        alignmentof[
          CFuncPtr5[CString, CInt, off_t, off_t, Ptr[fuse_file_info], CInt]
        ].toInt
      )
      res(48) = align(
        res(47) + sizeof[
          CFuncPtr5[CString, CInt, off_t, off_t, Ptr[fuse_file_info], CInt]
        ].toInt,
        alignmentof[CFuncPtr8[Ptr[Byte], Ptr[Byte], Ptr[Byte], Ptr[Byte], Ptr[
          Byte
        ], Ptr[Byte], Ptr[Byte], Ptr[Byte], CInt]].toInt
      )
      res(49) = align(
        res(48) + sizeof[CFuncPtr8[Ptr[Byte], Ptr[Byte], Ptr[Byte], Ptr[
          Byte
        ], Ptr[Byte], Ptr[Byte], Ptr[Byte], Ptr[Byte], CInt]].toInt,
        alignmentof[CFuncPtr8[Ptr[Byte], Ptr[Byte], Ptr[Byte], Ptr[Byte], Ptr[
          Byte
        ], Ptr[Byte], Ptr[Byte], Ptr[Byte], CInt]].toInt
      )
      res(50) = align(
        res(49) + sizeof[CFuncPtr8[Ptr[Byte], Ptr[Byte], Ptr[Byte], Ptr[
          Byte
        ], Ptr[Byte], Ptr[Byte], Ptr[Byte], Ptr[Byte], CInt]].toInt,
        alignmentof[CFuncPtr3[CString, CString, CUnsignedInt, CInt]].toInt
      )
      res(51) = align(
        res(50) + sizeof[CFuncPtr3[CString, CString, CUnsignedInt, CInt]].toInt,
        alignmentof[CFuncPtr2[CString, Ptr[statfs], CInt]].toInt
      )
      res(52) = align(
        res(51) + sizeof[CFuncPtr2[CString, Ptr[statfs], CInt]].toInt,
        alignmentof[CFuncPtr1[CString, CInt]].toInt
      )
      res(53) = align(
        res(52) + sizeof[CFuncPtr1[CString, CInt]].toInt,
        alignmentof[CFuncPtr3[CString, CString, CUnsignedLongInt, CInt]].toInt
      )
      res(54) = align(
        res(53) + sizeof[
          CFuncPtr3[CString, CString, CUnsignedLongInt, CInt]
        ].toInt,
        alignmentof[
          CFuncPtr3[CString, Ptr[timespec], Ptr[timespec], CInt]
        ].toInt
      )
      res(55) = align(
        res(54) + sizeof[
          CFuncPtr3[CString, Ptr[timespec], Ptr[timespec], CInt]
        ].toInt,
        alignmentof[CFuncPtr2[CString, Ptr[timespec], CInt]].toInt
      )
      res(56) = align(
        res(55) + sizeof[CFuncPtr2[CString, Ptr[timespec], CInt]].toInt,
        alignmentof[CFuncPtr2[CString, Ptr[timespec], CInt]].toInt
      )
      res(57) = align(
        res(56) + sizeof[CFuncPtr2[CString, Ptr[timespec], CInt]].toInt,
        alignmentof[CFuncPtr2[CString, Ptr[timespec], CInt]].toInt
      )
      res(58) = align(
        res(57) + sizeof[CFuncPtr2[CString, Ptr[timespec], CInt]].toInt,
        alignmentof[CFuncPtr2[CString, uint32_t, CInt]].toInt
      )
      res(59) = align(
        res(58) + sizeof[CFuncPtr2[CString, uint32_t, CInt]].toInt,
        alignmentof[CFuncPtr2[CString, Ptr[setattr_x], CInt]].toInt
      )
      res(60) = align(
        res(59) + sizeof[CFuncPtr2[CString, Ptr[setattr_x], CInt]].toInt,
        alignmentof[
          CFuncPtr3[CString, Ptr[setattr_x], Ptr[fuse_file_info], CInt]
        ].toInt
      )
      res
    end offsets
  end fuse_operations

  /** Option description
    *
    * [bindgen] header: library/include/fuse_opt.h
    */
  opaque type fuse_opt = CStruct3[CString, CUnsignedLongInt, CInt]
  object fuse_opt:
    given _tag: Tag[fuse_opt] =
      Tag.materializeCStruct3Tag[CString, CUnsignedLongInt, CInt]
    def apply()(using Zone): Ptr[fuse_opt] =
      scala.scalanative.unsafe.alloc[fuse_opt](1)
    def apply(templ: CString, offset: CUnsignedLongInt, value: CInt)(using
        Zone
    ): Ptr[fuse_opt] =
      val ____ptr = apply()
      (!____ptr).templ = templ
      (!____ptr).offset = offset
      (!____ptr).value = value
      ____ptr
    end apply
    extension (struct: fuse_opt)
      def templ: CString = struct._1
      def templ_=(value: CString): Unit = !struct.at1 = value
      def offset: CUnsignedLongInt = struct._2
      def offset_=(value: CUnsignedLongInt): Unit = !struct.at2 = value
      def value: CInt = struct._3
      def value_=(value: CInt): Unit = !struct.at3 = value
    end extension
  end fuse_opt

  /** [bindgen] header: library/include/fuse_common.h
    */
  opaque type fuse_pollhandle = CStruct0
  object fuse_pollhandle:
    given _tag: Tag[fuse_pollhandle] = Tag.materializeCStruct0Tag

  /** [bindgen] header: library/include/fuse_common.h
    */
  opaque type fuse_session = CStruct0
  object fuse_session:
    given _tag: Tag[fuse_session] = Tag.materializeCStruct0Tag

  /** [bindgen] header: library/include/fuse.h
    */
  opaque type fusemod_so = CStruct0
  object fusemod_so:
    given _tag: Tag[fusemod_so] = Tag.materializeCStruct0Tag

  /** [bindgen] header: library/include/fuse_common.h
    */
  opaque type setattr_x = CStruct11[
    int32_t,
    mode_t,
    uid_t,
    gid_t,
    off_t,
    timespec,
    timespec,
    timespec,
    timespec,
    timespec,
    uint32_t
  ]
  object setattr_x:
    given _tag: Tag[setattr_x] = Tag.materializeCStruct11Tag[
      int32_t,
      mode_t,
      uid_t,
      gid_t,
      off_t,
      timespec,
      timespec,
      timespec,
      timespec,
      timespec,
      uint32_t
    ]
    def apply()(using Zone): Ptr[setattr_x] =
      scala.scalanative.unsafe.alloc[setattr_x](1)
    def apply(
        valid: int32_t,
        mode: mode_t,
        uid: uid_t,
        gid: gid_t,
        size: off_t,
        acctime: timespec,
        modtime: timespec,
        crtime: timespec,
        chgtime: timespec,
        bkuptime: timespec,
        flags: uint32_t
    )(using Zone): Ptr[setattr_x] =
      val ____ptr = apply()
      (!____ptr).valid = valid
      (!____ptr).mode = mode
      (!____ptr).uid = uid
      (!____ptr).gid = gid
      (!____ptr).size = size
      (!____ptr).acctime = acctime
      (!____ptr).modtime = modtime
      (!____ptr).crtime = crtime
      (!____ptr).chgtime = chgtime
      (!____ptr).bkuptime = bkuptime
      (!____ptr).flags = flags
      ____ptr
    end apply
    extension (struct: setattr_x)
      def valid: int32_t = struct._1
      def valid_=(value: int32_t): Unit = !struct.at1 = value
      def mode: mode_t = struct._2
      def mode_=(value: mode_t): Unit = !struct.at2 = value
      def uid: uid_t = struct._3
      def uid_=(value: uid_t): Unit = !struct.at3 = value
      def gid: gid_t = struct._4
      def gid_=(value: gid_t): Unit = !struct.at4 = value
      def size: off_t = struct._5
      def size_=(value: off_t): Unit = !struct.at5 = value
      def acctime: timespec = struct._6
      def acctime_=(value: timespec): Unit = !struct.at6 = value
      def modtime: timespec = struct._7
      def modtime_=(value: timespec): Unit = !struct.at7 = value
      def crtime: timespec = struct._8
      def crtime_=(value: timespec): Unit = !struct.at8 = value
      def chgtime: timespec = struct._9
      def chgtime_=(value: timespec): Unit = !struct.at9 = value
      def bkuptime: timespec = struct._10
      def bkuptime_=(value: timespec): Unit = !struct.at10 = value
      def flags: uint32_t = struct._11
      def flags_=(value: uint32_t): Unit = !struct.at11 = value
    end extension
  end setattr_x

  /** [bindgen] header:
    * /Applications/Xcode.app/Contents/Developer/Platforms/MacOSX.platform/Developer/SDKs/MacOSX.sdk/usr/include/sys/mount.h
    */
  opaque type statfs = CStruct17[
    uint32_t,
    int32_t,
    uint64_t,
    uint64_t,
    uint64_t,
    uint64_t,
    uint64_t,
    fsid_t,
    uid_t,
    uint32_t,
    uint32_t,
    uint32_t,
    CArray[CChar, Nat.Digit2[Nat._1, Nat._6]],
    CArray[CChar, Nat.Digit4[Nat._1, Nat._0, Nat._2, Nat._4]],
    CArray[CChar, Nat.Digit4[Nat._1, Nat._0, Nat._2, Nat._4]],
    uint32_t,
    CArray[uint32_t, Nat._7]
  ]
  object statfs:
    given _tag: Tag[statfs] = Tag.materializeCStruct17Tag[
      uint32_t,
      int32_t,
      uint64_t,
      uint64_t,
      uint64_t,
      uint64_t,
      uint64_t,
      fsid_t,
      uid_t,
      uint32_t,
      uint32_t,
      uint32_t,
      CArray[CChar, Nat.Digit2[Nat._1, Nat._6]],
      CArray[CChar, Nat.Digit4[Nat._1, Nat._0, Nat._2, Nat._4]],
      CArray[CChar, Nat.Digit4[Nat._1, Nat._0, Nat._2, Nat._4]],
      uint32_t,
      CArray[uint32_t, Nat._7]
    ]
    def apply()(using Zone): Ptr[statfs] =
      scala.scalanative.unsafe.alloc[statfs](1)
    def apply(
        f_bsize: uint32_t,
        f_iosize: int32_t,
        f_blocks: uint64_t,
        f_bfree: uint64_t,
        f_bavail: uint64_t,
        f_files: uint64_t,
        f_ffree: uint64_t,
        f_fsid: fsid_t,
        f_owner: uid_t,
        f_type: uint32_t,
        f_flags: uint32_t,
        f_fssubtype: uint32_t,
        f_fstypename: CArray[CChar, Nat.Digit2[Nat._1, Nat._6]],
        f_mntonname: CArray[CChar, Nat.Digit4[Nat._1, Nat._0, Nat._2, Nat._4]],
        f_mntfromname: CArray[
          CChar,
          Nat.Digit4[Nat._1, Nat._0, Nat._2, Nat._4]
        ],
        f_flags_ext: uint32_t,
        f_reserved: CArray[uint32_t, Nat._7]
    )(using Zone): Ptr[statfs] =
      val ____ptr = apply()
      (!____ptr).f_bsize = f_bsize
      (!____ptr).f_iosize = f_iosize
      (!____ptr).f_blocks = f_blocks
      (!____ptr).f_bfree = f_bfree
      (!____ptr).f_bavail = f_bavail
      (!____ptr).f_files = f_files
      (!____ptr).f_ffree = f_ffree
      (!____ptr).f_fsid = f_fsid
      (!____ptr).f_owner = f_owner
      (!____ptr).f_type = f_type
      (!____ptr).f_flags = f_flags
      (!____ptr).f_fssubtype = f_fssubtype
      (!____ptr).f_fstypename = f_fstypename
      (!____ptr).f_mntonname = f_mntonname
      (!____ptr).f_mntfromname = f_mntfromname
      (!____ptr).f_flags_ext = f_flags_ext
      (!____ptr).f_reserved = f_reserved
      ____ptr
    end apply
    extension (struct: statfs)
      def f_bsize: uint32_t = struct._1
      def f_bsize_=(value: uint32_t): Unit = !struct.at1 = value
      def f_iosize: int32_t = struct._2
      def f_iosize_=(value: int32_t): Unit = !struct.at2 = value
      def f_blocks: uint64_t = struct._3
      def f_blocks_=(value: uint64_t): Unit = !struct.at3 = value
      def f_bfree: uint64_t = struct._4
      def f_bfree_=(value: uint64_t): Unit = !struct.at4 = value
      def f_bavail: uint64_t = struct._5
      def f_bavail_=(value: uint64_t): Unit = !struct.at5 = value
      def f_files: uint64_t = struct._6
      def f_files_=(value: uint64_t): Unit = !struct.at6 = value
      def f_ffree: uint64_t = struct._7
      def f_ffree_=(value: uint64_t): Unit = !struct.at7 = value
      def f_fsid: fsid_t = struct._8
      def f_fsid_=(value: fsid_t): Unit = !struct.at8 = value
      def f_owner: uid_t = struct._9
      def f_owner_=(value: uid_t): Unit = !struct.at9 = value
      def f_type: uint32_t = struct._10
      def f_type_=(value: uint32_t): Unit = !struct.at10 = value
      def f_flags: uint32_t = struct._11
      def f_flags_=(value: uint32_t): Unit = !struct.at11 = value
      def f_fssubtype: uint32_t = struct._12
      def f_fssubtype_=(value: uint32_t): Unit = !struct.at12 = value
      def f_fstypename: CArray[CChar, Nat.Digit2[Nat._1, Nat._6]] = struct._13
      def f_fstypename_=(
          value: CArray[CChar, Nat.Digit2[Nat._1, Nat._6]]
      ): Unit = !struct.at13 = value
      def f_mntonname
          : CArray[CChar, Nat.Digit4[Nat._1, Nat._0, Nat._2, Nat._4]] =
        struct._14
      def f_mntonname_=(
          value: CArray[CChar, Nat.Digit4[Nat._1, Nat._0, Nat._2, Nat._4]]
      ): Unit = !struct.at14 = value
      def f_mntfromname
          : CArray[CChar, Nat.Digit4[Nat._1, Nat._0, Nat._2, Nat._4]] =
        struct._15
      def f_mntfromname_=(
          value: CArray[CChar, Nat.Digit4[Nat._1, Nat._0, Nat._2, Nat._4]]
      ): Unit = !struct.at15 = value
      def f_flags_ext: uint32_t = struct._16
      def f_flags_ext_=(value: uint32_t): Unit = !struct.at16 = value
      def f_reserved: CArray[uint32_t, Nat._7] = struct._17
      def f_reserved_=(value: CArray[uint32_t, Nat._7]): Unit = !struct.at17 =
        value
    end extension
  end statfs
end structs

@extern
private[libfuse] object extern_functions:
  import _root_.libfuse.enumerations.*
  import _root_.libfuse.predef.*
  import _root_.libfuse.aliases.*
  import _root_.libfuse.structs.*

  /** [bindgen] header:
    * /Applications/Xcode.app/Contents/Developer/Platforms/MacOSX.platform/Developer/SDKs/MacOSX.sdk/usr/include/sys/fcntl.h
    */
  def flock(_0: CInt, _1: CInt): CInt = extern

  /** Copy data from one buffer vector to another
    *
    * [bindgen] header: library/include/fuse_common.h
    */
  def fuse_buf_copy(
      dst: Ptr[fuse_bufvec],
      src: Ptr[fuse_bufvec],
      flags: fuse_buf_copy_flags
  ): ssize_t = extern

  /** Get total size of data in a fuse buffer vector
    *
    * [bindgen] header: library/include/fuse_common.h
    */
  def fuse_buf_size(bufv: Ptr[fuse_bufvec]): size_t = extern

  /** Iterate over cache removing stale entries use in conjunction with
    * "-oremember"
    *
    * [bindgen] header: library/include/fuse.h
    */
  def fuse_clean_cache(fuse: Ptr[fuse]): CInt = extern

  /** Go into the background
    *
    * [bindgen] header: library/include/fuse_common.h
    */
  def fuse_daemonize(foreground: CInt): CInt = extern

  /** Destroy the FUSE handle.
    *
    * [bindgen] header: library/include/fuse.h
    */
  def fuse_destroy(f: Ptr[fuse]): Unit = extern

  /** Exit from event loop
    *
    * [bindgen] header: library/include/fuse.h
    */
  def fuse_exit(f: Ptr[fuse]): Unit = extern

  /** Return the exited flag, which indicates if fuse_exit() has been called
    *
    * [bindgen] header: library/include/fuse.h
    */
  def fuse_exited(f: Ptr[fuse]): CInt = extern

  /** [bindgen] header: library/include/fuse.h
    */
  def fuse_fs_access(fs: Ptr[fuse_fs], path: CString, mask: CInt): CInt = extern

  /** [bindgen] header: library/include/fuse.h
    */
  def fuse_fs_bmap(
      fs: Ptr[fuse_fs],
      path: CString,
      blocksize: size_t,
      idx: Ptr[uint64_t]
  ): CInt = extern

  /** [bindgen] header: library/include/fuse.h
    */
  def fuse_fs_chflags(fs: Ptr[fuse_fs], path: CString, flags: uint32_t): CInt =
    extern

  /** [bindgen] header: library/include/fuse.h
    */
  def fuse_fs_chmod(fs: Ptr[fuse_fs], path: CString, mode: mode_t): CInt =
    extern

  /** [bindgen] header: library/include/fuse.h
    */
  def fuse_fs_chown(
      fs: Ptr[fuse_fs],
      path: CString,
      uid: uid_t,
      gid: gid_t
  ): CInt = extern

  /** [bindgen] header: library/include/fuse.h
    */
  def fuse_fs_create(
      fs: Ptr[fuse_fs],
      path: CString,
      mode: mode_t,
      fi: Ptr[fuse_file_info]
  ): CInt = extern

  /** [bindgen] header: library/include/fuse.h
    */
  def fuse_fs_destroy(fs: Ptr[fuse_fs]): Unit = extern

  /** [bindgen] header: library/include/fuse.h
    */
  def fuse_fs_exchange(
      fs: Ptr[fuse_fs],
      oldpath: CString,
      newpath: CString,
      flags: CUnsignedLongInt
  ): CInt = extern

  /** [bindgen] header: library/include/fuse.h
    */
  def fuse_fs_fallocate(
      fs: Ptr[fuse_fs],
      path: CString,
      mode: CInt,
      offset: off_t,
      length: off_t,
      fi: Ptr[fuse_file_info]
  ): CInt = extern

  /** [bindgen] header: library/include/fuse.h
    */
  def fuse_fs_fgetattr(
      fs: Ptr[fuse_fs],
      path: CString,
      buf: Ptr[stat],
      fi: Ptr[fuse_file_info]
  ): CInt = extern

  /** [bindgen] header: library/include/fuse.h
    */
  def fuse_fs_flock(
      fs: Ptr[fuse_fs],
      path: CString,
      fi: Ptr[fuse_file_info],
      op: CInt
  ): CInt = extern

  /** [bindgen] header: library/include/fuse.h
    */
  def fuse_fs_flush(
      fs: Ptr[fuse_fs],
      path: CString,
      fi: Ptr[fuse_file_info]
  ): CInt = extern

  /** [bindgen] header: library/include/fuse.h
    */
  def fuse_fs_fsetattr_x(
      fs: Ptr[fuse_fs],
      path: CString,
      attr: Ptr[setattr_x],
      fi: Ptr[fuse_file_info]
  ): CInt = extern

  /** [bindgen] header: library/include/fuse.h
    */
  def fuse_fs_fsync(
      fs: Ptr[fuse_fs],
      path: CString,
      datasync: CInt,
      fi: Ptr[fuse_file_info]
  ): CInt = extern

  /** [bindgen] header: library/include/fuse.h
    */
  def fuse_fs_fsyncdir(
      fs: Ptr[fuse_fs],
      path: CString,
      datasync: CInt,
      fi: Ptr[fuse_file_info]
  ): CInt = extern

  /** [bindgen] header: library/include/fuse.h
    */
  def fuse_fs_ftruncate(
      fs: Ptr[fuse_fs],
      path: CString,
      size: off_t,
      fi: Ptr[fuse_file_info]
  ): CInt = extern

  /** [bindgen] header: library/include/fuse.h
    */
  def fuse_fs_getattr(fs: Ptr[fuse_fs], path: CString, buf: Ptr[stat]): CInt =
    extern

  /** [bindgen] header: library/include/fuse.h
    */
  def fuse_fs_getxattr(
      fs: Ptr[fuse_fs],
      path: CString,
      name: CString,
      value: CString,
      size: size_t,
      position: uint32_t
  ): CInt = extern

  /** [bindgen] header: library/include/fuse.h
    */
  def fuse_fs_getxtimes(
      fs: Ptr[fuse_fs],
      path: CString,
      bkuptime: Ptr[timespec],
      crtime: Ptr[timespec]
  ): CInt = extern

  /** [bindgen] header: library/include/fuse.h
    */
  def fuse_fs_init(fs: Ptr[fuse_fs], conn: Ptr[fuse_conn_info]): Unit = extern

  /** [bindgen] header: library/include/fuse.h
    */
  def fuse_fs_ioctl(
      fs: Ptr[fuse_fs],
      path: CString,
      cmd: CInt,
      arg: Ptr[Byte],
      fi: Ptr[fuse_file_info],
      flags: CUnsignedInt,
      data: Ptr[Byte]
  ): CInt = extern

  /** [bindgen] header: library/include/fuse.h
    */
  def fuse_fs_link(fs: Ptr[fuse_fs], oldpath: CString, newpath: CString): CInt =
    extern

  /** [bindgen] header: library/include/fuse.h
    */
  def fuse_fs_listxattr(
      fs: Ptr[fuse_fs],
      path: CString,
      list: CString,
      size: size_t
  ): CInt = extern

  /** [bindgen] header: library/include/fuse.h
    */
  def fuse_fs_lock(
      fs: Ptr[fuse_fs],
      path: CString,
      fi: Ptr[fuse_file_info],
      cmd: CInt,
      lock: Ptr[flock]
  ): CInt = extern

  /** [bindgen] header: library/include/fuse.h
    */
  def fuse_fs_mkdir(fs: Ptr[fuse_fs], path: CString, mode: mode_t): CInt =
    extern

  /** [bindgen] header: library/include/fuse.h
    */
  def fuse_fs_mknod(
      fs: Ptr[fuse_fs],
      path: CString,
      mode: mode_t,
      rdev: dev_t
  ): CInt = extern

  /** Create a new fuse filesystem object
    *
    * [bindgen] header: library/include/fuse.h
    */
  def fuse_fs_new(
      op: Ptr[fuse_operations],
      op_size: size_t,
      user_data: Ptr[Byte]
  ): Ptr[fuse_fs] = extern

  /** [bindgen] header: library/include/fuse.h
    */
  def fuse_fs_open(
      fs: Ptr[fuse_fs],
      path: CString,
      fi: Ptr[fuse_file_info]
  ): CInt = extern

  /** [bindgen] header: library/include/fuse.h
    */
  def fuse_fs_opendir(
      fs: Ptr[fuse_fs],
      path: CString,
      fi: Ptr[fuse_file_info]
  ): CInt = extern

  /** [bindgen] header: library/include/fuse.h
    */
  def fuse_fs_poll(
      fs: Ptr[fuse_fs],
      path: CString,
      fi: Ptr[fuse_file_info],
      ph: Ptr[fuse_pollhandle],
      reventsp: Ptr[CUnsignedInt]
  ): CInt = extern

  /** [bindgen] header: library/include/fuse.h
    */
  def fuse_fs_read(
      fs: Ptr[fuse_fs],
      path: CString,
      buf: CString,
      size: size_t,
      off: off_t,
      fi: Ptr[fuse_file_info]
  ): CInt = extern

  /** [bindgen] header: library/include/fuse.h
    */
  def fuse_fs_read_buf(
      fs: Ptr[fuse_fs],
      path: CString,
      bufp: Ptr[Ptr[fuse_bufvec]],
      size: size_t,
      off: off_t,
      fi: Ptr[fuse_file_info]
  ): CInt = extern

  /** [bindgen] header: library/include/fuse.h
    */
  def fuse_fs_readdir(
      fs: Ptr[fuse_fs],
      path: CString,
      buf: Ptr[Byte],
      filler: fuse_fill_dir_t,
      off: off_t,
      fi: Ptr[fuse_file_info]
  ): CInt = extern

  /** [bindgen] header: library/include/fuse.h
    */
  def fuse_fs_readlink(
      fs: Ptr[fuse_fs],
      path: CString,
      buf: CString,
      len: size_t
  ): CInt = extern

  /** [bindgen] header: library/include/fuse.h
    */
  def fuse_fs_release(
      fs: Ptr[fuse_fs],
      path: CString,
      fi: Ptr[fuse_file_info]
  ): CInt = extern

  /** [bindgen] header: library/include/fuse.h
    */
  def fuse_fs_releasedir(
      fs: Ptr[fuse_fs],
      path: CString,
      fi: Ptr[fuse_file_info]
  ): CInt = extern

  /** [bindgen] header: library/include/fuse.h
    */
  def fuse_fs_removexattr(
      fs: Ptr[fuse_fs],
      path: CString,
      name: CString
  ): CInt = extern

  /** [bindgen] header: library/include/fuse.h
    */
  def fuse_fs_rename(
      fs: Ptr[fuse_fs],
      oldpath: CString,
      newpath: CString
  ): CInt = extern

  /** [bindgen] header: library/include/fuse.h
    */
  def fuse_fs_renamex(
      fs: Ptr[fuse_fs],
      oldpath: CString,
      newpath: CString,
      flags: CUnsignedInt
  ): CInt = extern

  /** [bindgen] header: library/include/fuse.h
    */
  def fuse_fs_rmdir(fs: Ptr[fuse_fs], path: CString): CInt = extern

  /** [bindgen] header: library/include/fuse.h
    */
  def fuse_fs_setattr_x(
      fs: Ptr[fuse_fs],
      path: CString,
      attr: Ptr[setattr_x]
  ): CInt = extern

  /** [bindgen] header: library/include/fuse.h
    */
  def fuse_fs_setbkuptime(
      fs: Ptr[fuse_fs],
      path: CString,
      tv: Ptr[timespec]
  ): CInt = extern

  /** [bindgen] header: library/include/fuse.h
    */
  def fuse_fs_setchgtime(
      fs: Ptr[fuse_fs],
      path: CString,
      tv: Ptr[timespec]
  ): CInt = extern

  /** [bindgen] header: library/include/fuse.h
    */
  def fuse_fs_setcrtime(
      fs: Ptr[fuse_fs],
      path: CString,
      tv: Ptr[timespec]
  ): CInt = extern

  /** [bindgen] header: library/include/fuse.h
    */
  def fuse_fs_setvolname(fs: Ptr[fuse_fs], volname: CString): CInt = extern

  /** [bindgen] header: library/include/fuse.h
    */
  def fuse_fs_setxattr(
      fs: Ptr[fuse_fs],
      path: CString,
      name: CString,
      value: CString,
      size: size_t,
      flags: CInt,
      position: uint32_t
  ): CInt = extern

  /** [bindgen] header: library/include/fuse.h
    */
  def fuse_fs_statfs(fs: Ptr[fuse_fs], path: CString, buf: Ptr[statvfs]): CInt =
    extern

  /** [bindgen] header: library/include/fuse.h
    */
  def fuse_fs_statfs_x(
      fs: Ptr[fuse_fs],
      path: CString,
      buf: Ptr[statfs]
  ): CInt = extern

  /** [bindgen] header: library/include/fuse.h
    */
  def fuse_fs_symlink(
      fs: Ptr[fuse_fs],
      linkname: CString,
      path: CString
  ): CInt = extern

  /** [bindgen] header: library/include/fuse.h
    */
  def fuse_fs_truncate(fs: Ptr[fuse_fs], path: CString, size: off_t): CInt =
    extern

  /** [bindgen] header: library/include/fuse.h
    */
  def fuse_fs_unlink(fs: Ptr[fuse_fs], path: CString): CInt = extern

  /** [bindgen] header: library/include/fuse.h
    */
  def fuse_fs_utimens(
      fs: Ptr[fuse_fs],
      path: CString,
      tv: CArray[timespec, Nat._2]
  ): CInt = extern

  /** [bindgen] header: library/include/fuse.h
    */
  def fuse_fs_write(
      fs: Ptr[fuse_fs],
      path: CString,
      buf: CString,
      size: size_t,
      off: off_t,
      fi: Ptr[fuse_file_info]
  ): CInt = extern

  /** [bindgen] header: library/include/fuse.h
    */
  def fuse_fs_write_buf(
      fs: Ptr[fuse_fs],
      path: CString,
      buf: Ptr[fuse_bufvec],
      off: off_t,
      fi: Ptr[fuse_file_info]
  ): CInt = extern

  /** Get the current context
    *
    * [bindgen] header: library/include/fuse.h
    */
  def fuse_get_context(): Ptr[fuse_context] = extern

  /** Get session from fuse object
    *
    * [bindgen] header: library/include/fuse.h
    */
  def fuse_get_session(f: Ptr[fuse]): Ptr[fuse_session] = extern

  /** Get the current supplementary group IDs for the current request
    *
    * [bindgen] header: library/include/fuse.h
    */
  def fuse_getgroups(size: CInt, list: Ptr[gid_t]): CInt = extern

  /** Check if the current request has already been interrupted
    *
    * [bindgen] header: library/include/fuse.h
    */
  def fuse_interrupted(): CInt = extern

  /** Obsolete, doesn't do anything
    *
    * [bindgen] header: library/include/fuse.h
    */
  def fuse_invalidate(f: Ptr[fuse], path: CString): CInt = extern

  /** Invalidates cache for the given path.
    *
    * [bindgen] header: library/include/fuse.h
    */
  def fuse_invalidate_path(f: Ptr[fuse], path: CString): CInt = extern

  /** [bindgen] header: library/include/fuse.h
    */
  def fuse_is_lib_option(opt: CString): CInt = extern

  /** FUSE event loop.
    *
    * [bindgen] header: library/include/fuse.h
    */
  def fuse_loop(f: Ptr[fuse]): CInt = extern

  /** FUSE event loop based on libdispatch
    *
    * [bindgen] header: library/include/fuse.h
    */
  def fuse_loop_dispatch(f: Ptr[fuse]): CInt = extern

  /** FUSE event loop with multiple threads
    *
    * [bindgen] header: library/include/fuse.h
    */
  def fuse_loop_mt(f: Ptr[fuse]): CInt = extern

  /** Multi threaded event loop, which calls the custom command processor
    * function
    *
    * [bindgen] header: library/include/fuse.h
    */
  def fuse_loop_mt_proc(
      f: Ptr[fuse],
      proc: fuse_processor_t,
      data: Ptr[Byte]
  ): CInt = extern

  /** The real main function
    *
    * [bindgen] header: library/include/fuse.h
    */
  def fuse_main_real(
      argc: CInt,
      argv: Ptr[CString],
      op: Ptr[fuse_operations],
      op_size: size_t,
      user_data: Ptr[Byte]
  ): CInt = extern

  /** Create a FUSE mountpoint
    *
    * [bindgen] header: library/include/fuse_common.h
    */
  def fuse_mount(mountpoint: CString, args: Ptr[fuse_args]): Ptr[fuse_chan] =
    extern

  /** Create a new FUSE filesystem.
    *
    * [bindgen] header: library/include/fuse.h
    */
  def fuse_new(
      ch: Ptr[fuse_chan],
      args: Ptr[fuse_args],
      op: Ptr[fuse_operations],
      op_size: size_t,
      user_data: Ptr[Byte]
  ): Ptr[fuse] = extern

  /** [bindgen] header: library/include/fuse.h
    */
  def fuse_notify_poll(ph: Ptr[fuse_pollhandle]): CInt = extern

  /** Add an argument to a NULL terminated argument vector
    *
    * [bindgen] header: library/include/fuse_opt.h
    */
  def fuse_opt_add_arg(args: Ptr[fuse_args], arg: CString): CInt = extern

  /** Add an option to a comma separated option list
    *
    * [bindgen] header: library/include/fuse_opt.h
    */
  def fuse_opt_add_opt(opts: Ptr[CString], opt: CString): CInt = extern

  /** Add an option, escaping commas, to a comma separated option list
    *
    * [bindgen] header: library/include/fuse_opt.h
    */
  def fuse_opt_add_opt_escaped(opts: Ptr[CString], opt: CString): CInt = extern

  /** Free the contents of argument list
    *
    * [bindgen] header: library/include/fuse_opt.h
    */
  def fuse_opt_free_args(args: Ptr[fuse_args]): Unit = extern

  /** Add an argument at the specified position in a NULL terminated argument
    * vector
    *
    * [bindgen] header: library/include/fuse_opt.h
    */
  def fuse_opt_insert_arg(args: Ptr[fuse_args], pos: CInt, arg: CString): CInt =
    extern

  /** Check if an option matches
    *
    * [bindgen] header: library/include/fuse_opt.h
    */
  def fuse_opt_match(opts: Ptr[fuse_opt], opt: CString): CInt = extern

  /** Option parsing function
    *
    * [bindgen] header: library/include/fuse_opt.h
    */
  def fuse_opt_parse(
      args: Ptr[fuse_args],
      data: Ptr[Byte],
      opts: Ptr[fuse_opt],
      proc: fuse_opt_proc_t
  ): CInt = extern

  /** Parse common options
    *
    * [bindgen] header: library/include/fuse_common.h
    */
  def fuse_parse_cmdline(
      args: Ptr[fuse_args],
      mountpoint: Ptr[CString],
      multithreaded: Ptr[CInt],
      foreground: Ptr[CInt]
  ): CInt = extern

  /** Destroy poll handle
    *
    * [bindgen] header: library/include/fuse_common.h
    */
  def fuse_pollhandle_destroy(ph: Ptr[fuse_pollhandle]): Unit = extern

  /** Process a single command
    *
    * [bindgen] header: library/include/fuse.h
    */
  def fuse_process_cmd(f: Ptr[fuse], cmd: Ptr[fuse_cmd]): Unit = extern

  /** Read a single command. If none are read, return NULL
    *
    * [bindgen] header: library/include/fuse.h
    */
  def fuse_read_cmd(f: Ptr[fuse]): Ptr[fuse_cmd] = extern

  /** Register a filesystem module
    *
    * [bindgen] header: library/include/fuse.h
    */
  def fuse_register_module(mod: Ptr[fuse_module]): Unit = extern

  /** Restore default signal handlers
    *
    * [bindgen] header: library/include/fuse_common.h
    */
  def fuse_remove_signal_handlers(se: Ptr[fuse_session]): Unit = extern

  /** This function is obsolete and implemented as a no-op
    *
    * [bindgen] header: library/include/fuse.h
    */
  def fuse_set_getcontext_func(func: CFuncPtr0[Ptr[fuse_context]]): Unit =
    extern

  /** Exit session on HUP, TERM and INT signals and ignore PIPE signal
    *
    * [bindgen] header: library/include/fuse_common.h
    */
  def fuse_set_signal_handlers(se: Ptr[fuse_session]): CInt = extern

  /** This is the part of fuse_main() before the event loop
    *
    * [bindgen] header: library/include/fuse.h
    */
  def fuse_setup(
      argc: CInt,
      argv: Ptr[CString],
      op: Ptr[fuse_operations],
      op_size: size_t,
      mountpoint: Ptr[CString],
      multithreaded: Ptr[CInt],
      user_data: Ptr[Byte]
  ): Ptr[fuse] = extern

  /** Start the cleanup thread when using option "remember".
    *
    * [bindgen] header: library/include/fuse.h
    */
  def fuse_start_cleanup_thread(fuse: Ptr[fuse]): CInt = extern

  /** Stop the cleanup thread when using option "remember".
    *
    * [bindgen] header: library/include/fuse.h
    */
  def fuse_stop_cleanup_thread(fuse: Ptr[fuse]): Unit = extern

  /** This is the part of fuse_main() after the event loop
    *
    * [bindgen] header: library/include/fuse.h
    */
  def fuse_teardown(fuse: Ptr[fuse], mountpoint: CString): Unit = extern

  /** Umount a FUSE mountpoint
    *
    * [bindgen] header: library/include/fuse_common.h
    */
  def fuse_unmount(mountpoint: CString, ch: Ptr[fuse_chan]): Unit = extern

  /** Get the version of the library
    *
    * [bindgen] header: library/include/fuse_common.h
    */
  def fuse_version(): CInt = extern

  /** [bindgen] header:
    * /Applications/Xcode.app/Contents/Developer/Platforms/MacOSX.platform/Developer/SDKs/MacOSX.sdk/usr/include/sys/stat.h
    */
  def stat(_0: CString, _1: Ptr[stat]): CInt = extern

  /** [bindgen] header:
    * /Applications/Xcode.app/Contents/Developer/Platforms/MacOSX.platform/Developer/SDKs/MacOSX.sdk/usr/include/sys/mount.h
    */
  def statfs(_0: CString, _1: Ptr[statfs]): CInt = extern

  /** [bindgen] header:
    * /Applications/Xcode.app/Contents/Developer/Platforms/MacOSX.platform/Developer/SDKs/MacOSX.sdk/usr/include/sys/statvfs.h
    */
  def statvfs(_0: CString, _1: Ptr[statvfs]): CInt = extern
end extern_functions

object functions:
  import _root_.libfuse.enumerations.*
  import _root_.libfuse.predef.*
  import _root_.libfuse.aliases.*
  import _root_.libfuse.structs.*
  import extern_functions.*
  export extern_functions.*
end functions

object types:
  export _root_.libfuse.structs.*
  export _root_.libfuse.aliases.*
  export _root_.libfuse.enumerations.*

object all:
  export _root_.libfuse.enumerations.fuse_buf_copy_flags
  export _root_.libfuse.enumerations.fuse_buf_flags
  export _root_.libfuse.aliases.dev_t
  export _root_.libfuse.aliases.flock
  export _root_.libfuse.aliases.fuse_dirfil_t
  export _root_.libfuse.aliases.fuse_dirh_t
  export _root_.libfuse.aliases.fuse_fill_dir_t
  export _root_.libfuse.aliases.fuse_opt_proc_t
  export _root_.libfuse.aliases.fuse_processor_t
  export _root_.libfuse.aliases.gid_t
  export _root_.libfuse.aliases.ino_t
  export _root_.libfuse.aliases.int32_t
  export _root_.libfuse.aliases.mode_t
  export _root_.libfuse.aliases.off_t
  export _root_.libfuse.aliases.pid_t
  export _root_.libfuse.aliases.size_t
  export _root_.libfuse.aliases.ssize_t
  export _root_.libfuse.aliases.stat
  export _root_.libfuse.aliases.statvfs
  export _root_.libfuse.aliases.timespec
  export _root_.libfuse.aliases.uid_t
  export _root_.libfuse.aliases.uint32_t
  export _root_.libfuse.aliases.uint64_t
  export _root_.libfuse.aliases.utimbuf
  export _root_.libfuse.structs.fsid_t
  export _root_.libfuse.structs.fuse
  export _root_.libfuse.structs.fuse_args
  export _root_.libfuse.structs.fuse_buf
  export _root_.libfuse.structs.fuse_bufvec
  export _root_.libfuse.structs.fuse_chan
  export _root_.libfuse.structs.fuse_cmd
  export _root_.libfuse.structs.fuse_conn_info
  export _root_.libfuse.structs.fuse_context
  export _root_.libfuse.structs.fuse_dirhandle
  export _root_.libfuse.structs.fuse_file_info
  export _root_.libfuse.structs.fuse_fs
  export _root_.libfuse.structs.fuse_module
  export _root_.libfuse.structs.fuse_operations
  export _root_.libfuse.structs.fuse_opt
  export _root_.libfuse.structs.fuse_pollhandle
  export _root_.libfuse.structs.fuse_session
  export _root_.libfuse.structs.fusemod_so
  export _root_.libfuse.structs.setattr_x
  export _root_.libfuse.structs.statfs
  export _root_.libfuse.functions.flock
  export _root_.libfuse.functions.fuse_buf_copy
  export _root_.libfuse.functions.fuse_buf_size
  export _root_.libfuse.functions.fuse_clean_cache
  export _root_.libfuse.functions.fuse_daemonize
  export _root_.libfuse.functions.fuse_destroy
  export _root_.libfuse.functions.fuse_exit
  export _root_.libfuse.functions.fuse_exited
  export _root_.libfuse.functions.fuse_fs_access
  export _root_.libfuse.functions.fuse_fs_bmap
  export _root_.libfuse.functions.fuse_fs_chflags
  export _root_.libfuse.functions.fuse_fs_chmod
  export _root_.libfuse.functions.fuse_fs_chown
  export _root_.libfuse.functions.fuse_fs_create
  export _root_.libfuse.functions.fuse_fs_destroy
  export _root_.libfuse.functions.fuse_fs_exchange
  export _root_.libfuse.functions.fuse_fs_fallocate
  export _root_.libfuse.functions.fuse_fs_fgetattr
  export _root_.libfuse.functions.fuse_fs_flock
  export _root_.libfuse.functions.fuse_fs_flush
  export _root_.libfuse.functions.fuse_fs_fsetattr_x
  export _root_.libfuse.functions.fuse_fs_fsync
  export _root_.libfuse.functions.fuse_fs_fsyncdir
  export _root_.libfuse.functions.fuse_fs_ftruncate
  export _root_.libfuse.functions.fuse_fs_getattr
  export _root_.libfuse.functions.fuse_fs_getxattr
  export _root_.libfuse.functions.fuse_fs_getxtimes
  export _root_.libfuse.functions.fuse_fs_init
  export _root_.libfuse.functions.fuse_fs_ioctl
  export _root_.libfuse.functions.fuse_fs_link
  export _root_.libfuse.functions.fuse_fs_listxattr
  export _root_.libfuse.functions.fuse_fs_lock
  export _root_.libfuse.functions.fuse_fs_mkdir
  export _root_.libfuse.functions.fuse_fs_mknod
  export _root_.libfuse.functions.fuse_fs_new
  export _root_.libfuse.functions.fuse_fs_open
  export _root_.libfuse.functions.fuse_fs_opendir
  export _root_.libfuse.functions.fuse_fs_poll
  export _root_.libfuse.functions.fuse_fs_read
  export _root_.libfuse.functions.fuse_fs_read_buf
  export _root_.libfuse.functions.fuse_fs_readdir
  export _root_.libfuse.functions.fuse_fs_readlink
  export _root_.libfuse.functions.fuse_fs_release
  export _root_.libfuse.functions.fuse_fs_releasedir
  export _root_.libfuse.functions.fuse_fs_removexattr
  export _root_.libfuse.functions.fuse_fs_rename
  export _root_.libfuse.functions.fuse_fs_renamex
  export _root_.libfuse.functions.fuse_fs_rmdir
  export _root_.libfuse.functions.fuse_fs_setattr_x
  export _root_.libfuse.functions.fuse_fs_setbkuptime
  export _root_.libfuse.functions.fuse_fs_setchgtime
  export _root_.libfuse.functions.fuse_fs_setcrtime
  export _root_.libfuse.functions.fuse_fs_setvolname
  export _root_.libfuse.functions.fuse_fs_setxattr
  export _root_.libfuse.functions.fuse_fs_statfs
  export _root_.libfuse.functions.fuse_fs_statfs_x
  export _root_.libfuse.functions.fuse_fs_symlink
  export _root_.libfuse.functions.fuse_fs_truncate
  export _root_.libfuse.functions.fuse_fs_unlink
  export _root_.libfuse.functions.fuse_fs_utimens
  export _root_.libfuse.functions.fuse_fs_write
  export _root_.libfuse.functions.fuse_fs_write_buf
  export _root_.libfuse.functions.fuse_get_context
  export _root_.libfuse.functions.fuse_get_session
  export _root_.libfuse.functions.fuse_getgroups
  export _root_.libfuse.functions.fuse_interrupted
  export _root_.libfuse.functions.fuse_invalidate
  export _root_.libfuse.functions.fuse_invalidate_path
  export _root_.libfuse.functions.fuse_is_lib_option
  export _root_.libfuse.functions.fuse_loop
  export _root_.libfuse.functions.fuse_loop_dispatch
  export _root_.libfuse.functions.fuse_loop_mt
  export _root_.libfuse.functions.fuse_loop_mt_proc
  export _root_.libfuse.functions.fuse_main_real
  export _root_.libfuse.functions.fuse_mount
  export _root_.libfuse.functions.fuse_new
  export _root_.libfuse.functions.fuse_notify_poll
  export _root_.libfuse.functions.fuse_opt_add_arg
  export _root_.libfuse.functions.fuse_opt_add_opt
  export _root_.libfuse.functions.fuse_opt_add_opt_escaped
  export _root_.libfuse.functions.fuse_opt_free_args
  export _root_.libfuse.functions.fuse_opt_insert_arg
  export _root_.libfuse.functions.fuse_opt_match
  export _root_.libfuse.functions.fuse_opt_parse
  export _root_.libfuse.functions.fuse_parse_cmdline
  export _root_.libfuse.functions.fuse_pollhandle_destroy
  export _root_.libfuse.functions.fuse_process_cmd
  export _root_.libfuse.functions.fuse_read_cmd
  export _root_.libfuse.functions.fuse_register_module
  export _root_.libfuse.functions.fuse_remove_signal_handlers
  export _root_.libfuse.functions.fuse_set_getcontext_func
  export _root_.libfuse.functions.fuse_set_signal_handlers
  export _root_.libfuse.functions.fuse_setup
  export _root_.libfuse.functions.fuse_start_cleanup_thread
  export _root_.libfuse.functions.fuse_stop_cleanup_thread
  export _root_.libfuse.functions.fuse_teardown
  export _root_.libfuse.functions.fuse_unmount
  export _root_.libfuse.functions.fuse_version
  export _root_.libfuse.functions.stat
  export _root_.libfuse.functions.statfs
  export _root_.libfuse.functions.statvfs
end all
