bindings:
	sn-bindgen --header library/include/fuse.h --package libfuse --out libfuse.scala -- -D_FILE_OFFSET_BITS=64 -DFUSE_USE_VERSION=29
bin:
	scala-cli package *.scala -f
