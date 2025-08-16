SUMMARY = "Hello library example recipe"
DESCRIPTION = "A simple C library that provides a function to print 'Hello, World!' to the console."
LICENSE = "CLOSED"

HOMEPAGE = "https://github.com/bhstalel/yocto-hello-c-dependency.git"
SRC_URI = "git://github.com/bhstalel/yocto-hello-c-dependency.git;protocol=https;branch=main"
SRCREV = "33e4b827e21d93ba34469cda81864d7d903bab98"

S = "${WORKDIR}/git"

do_compile() {
    oe_runmake
}

do_install() {
    install -d ${D}${includedir}
    install -d ${D}${libdir}
    
    install -m 0644 ${S}/hellolib.h ${D}${includedir}/hellolib.h
    install -m 0755 ${S}/libhello.so* ${D}${libdir}/
    
    # Ensure symlinks for both libhello.so and libhello.so.1
    ln -sf libhello.so.1.0 ${D}${libdir}/libhello.so
    ln -sf libhello.so.1.0 ${D}${libdir}/libhello.so.1
}