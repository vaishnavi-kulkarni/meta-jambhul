SUMMARY = "Jambhul device configuration"
LICENSE = "MIT"
LIC_FILES_CHKSUM = "file://${COMMON_LICENSE_DIR}/MIT;md5=0835ade698e0bcf8506ecda2f7b4f302"

SRC_URI = " \
    file://jambhul-hello.cpp \
"

S = "${WORKDIR}"

do_compile() {
    ${CXX} ${CXXFLAGS} ${S}/jambhul-hello.cpp ${LDFLAGS} \
        -o ${B}/jambhul-hello
}

do_install() {
    install -d ${D}${bindir}
    install -m 0755 ${B}/jambhul-hello \
        ${D}${bindir}/jambhul-hello
}