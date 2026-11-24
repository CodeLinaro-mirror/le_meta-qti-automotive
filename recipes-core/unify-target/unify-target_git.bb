SUMMARY = "Utilities to support unify build target"
DESCRIPTION = "Support different variant in single build by target"
HOMEPAGE = "https://git.codelinaro.org"
SECTION = "base"
LICENSE = "BSD-3-Clause-Clear"
LIC_FILES_CHKSUM = "file://${COMMON_LICENSE_DIR}/BSD-3-Clause-Clear;md5=7a434440b651f4a472ca93716d01033a"

DEPENDS += "systemd"

SRC_URI = "file://targets-generator.sh"
SRC_URI:append = " file://services-enabler.sh"
SRC_URI:append = " file://platform-env.sh"
SRC_URI:append = " file://safe-ivi.target"
SRC_URI:append = " file://nonsafe-ivi.target"
SRC_URI:append = " file://adas.target"
SRC_URI:append = " file://flex.target"
SRC_URI:append = " file://slt.target"
SRC_URI:append = " file://single-gvm.target"
SRC_URI:append = " file://multi-gvm.target"
SRC_URI:append = " file://dual-la-gvm.target"
SRC_URI:append = " file://dual-lv-gvm.target"
SRC_URI:append = " file://single-lv-gvm.target"
SRC_URI:append = " file://modules-blacklist.sh"
SRC_URI:append = " file://module-blacklist-single-lv-gvm.conf"

S = "${WORKDIR}"

inherit systemd

SYSTEMD_SERVICE:${PN} = "\
    safe-ivi.target \
    nonsafe-ivi.target \
    adas.target \
    flex.target \
    slt.target \
    single-gvm.target \
    multi-gvm.target \
"

# Below targets are for GVM combinations extension
# By default, only (LA-GVM) and (LA-GVM + LV-GVM) are supported
SYSTEMD_SERVICE:${PN}:append = "\
    dual-la-gvm.target \
    dual-lv-gvm.target \
    single-lv-gvm.target \
"

SYSTEMD_AUTO_ENABLE:${PN} = "disable"

FILES:${PN} += "${systemd_unitdir}/system-generators/targets-generator"
FILES:${PN} += "${systemd_unitdir}/system-generators/services-enabler"
FILES:${PN} += "${systemd_unitdir}/system-environment-generators/platform-env"
FILES:${PN} += "${systemd_unitdir}/system-generators/modules-blacklist"
FILES:${PN} += "${sysconfdir}/unified-build/module-blacklist-single-lv-gvm.conf"

do_install:append() {
    install -d ${D}/${systemd_unitdir}/system
    install -m 0644 ${S}/safe-ivi.target ${D}/${systemd_unitdir}/system/safe-ivi.target
    install -m 0644 ${S}/nonsafe-ivi.target ${D}/${systemd_unitdir}/system/nonsafe-ivi.target
    install -m 0644 ${S}/adas.target ${D}/${systemd_unitdir}/system/adas.target
    install -m 0644 ${S}/flex.target ${D}/${systemd_unitdir}/system/flex.target
    install -m 0644 ${S}/slt.target ${D}/${systemd_unitdir}/system/slt.target
    install -m 0644 ${S}/single-gvm.target ${D}/${systemd_unitdir}/system/single-gvm.target
    install -m 0644 ${S}/multi-gvm.target ${D}/${systemd_unitdir}/system/multi-gvm.target
    install -m 0644 ${S}/dual-la-gvm.target ${D}/${systemd_unitdir}/system/dual-la-gvm.target
    install -m 0644 ${S}/dual-lv-gvm.target ${D}/${systemd_unitdir}/system/dual-lv-gvm.target
    install -m 0644 ${S}/single-lv-gvm.target ${D}/${systemd_unitdir}/system/single-lv-gvm.target
    install -d ${D}/${systemd_unitdir}/system-generators
    install -m 0755 ${S}/targets-generator.sh ${D}/${systemd_unitdir}/system-generators/targets-generator
    install -m 0755 ${S}/services-enabler.sh ${D}/${systemd_unitdir}/system-generators/services-enabler
    install -d ${D}/${systemd_unitdir}/system-environment-generators
    install -m 0755 ${S}/platform-env.sh ${D}/${systemd_unitdir}/system-environment-generators/platform-env
    install -m 0755 ${S}/modules-blacklist.sh ${D}/${systemd_unitdir}/system-generators/modules-blacklist
    install -d ${D}${sysconfdir}/unified-build
    install -m 0644 ${S}/module-blacklist-single-lv-gvm.conf ${D}${sysconfdir}/unified-build/module-blacklist-single-lv-gvm.conf
}
