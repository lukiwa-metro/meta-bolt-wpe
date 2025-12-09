SUMMARY = "RDK Refernce Script to start the ResidentApp WebkitInstance with RefUI"
SECTION = "rdk/samples"
LICENSE = "Apache-2.0 & MIT & OFL-1.1 & CC0-1.0 & BitstreamVera"
LIC_FILES_CHKSUM = "file://${S}/../LICENSE;md5=fac1f1de1b2231cdc801d64ac2607c6b"

require residentui.inc

RDEPENDS:${PN} += "lighttpd"

SRC_URI = "git://github.com/rdkcentral/rdke-refui.git;protocol=http;nobranch=1"

S = "${WORKDIR}/git/residentapp"

do_install() {
   install -d ${D}${sysconfdir}/lighttpd.d
   install -m 0644 ${S}/ref-webui-docroot-path.conf ${D}${sysconfdir}/lighttpd.d/
}
