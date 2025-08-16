SUMMARY = "C Hello world example recipe"
DESCRIPTION = "A simple C program that prints 'Hello, Techleef!' to the console."

HOMEPAGE = "https://github.com/bhstalel/yocto-hello-c-makefile"
SECTION = "apps"

LICENSE = "CLOSED"

SRC_URI = "git://github.com/bhstalel/yocto-hello-c-makefile.git;protocol=https;branch=main"
SRCREV = "c0b0245eed82bdf16cdefc76bb821917b9996dfb"

S = "${WORKDIR}/git"

DEPENDS += "hellolib"
RDEPENDS:${PN} += "hellolib"

do_compile() {
    oe_runmake
}

do_install() {
    install -d ${D}${bindir}
    install -m 0755 ${S}/hello ${D}${bindir}/hellotechleef
}