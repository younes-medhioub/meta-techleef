SUMMARY = "bitbake-layers recipe"
DESCRIPTION = "Recipe created by bitbake-layers"
LICENSE = "CLOSED"

SRC_URI = "file://techleef.c;subdir=techleef"
S = "${WORKDIR}/techleef"

PACKAGES += "${PN}-demo"



do_compile() {
    ${CC} techleef.c ${LDFLAGS} -o techleef
}


do_install() {
    install -d ${D}${bindir}
    install -m 0744 techleef ${D}${bindir}
}

FILES:${PN}-demo = "${bindir}/*"