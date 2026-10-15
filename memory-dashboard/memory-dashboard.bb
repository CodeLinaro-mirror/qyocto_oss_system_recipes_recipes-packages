DESCRIPTION = "Userspace memory dashboard utilities and memory event hooks."
SECTION = "utils"
LICENSE = "ISC"
LIC_FILES_CHKSUM = "file://${COREBASE}/meta/files/common-licenses/${LICENSE};md5=f3b90e78ea0cffb20bf5cca7947a896d"

SRC_URI = " \
    file://etc/hotplug.d/ieee80211/00-wifi-mem \
    file://etc/hotplug.d/iface/00-net-mem \
    file://lib/dashboard/reserved_memory.sh \
    file://usr/sbin/mem_analyzer.sh \
    file://usr/sbin/mem_stage_delta.sh \
    file://usr/sbin/memory_dashboard.sh \
"

S = "${WORKDIR}"

do_install() {
    install -d ${D}${sysconfdir}/hotplug.d/ieee80211
    install -m 0755 ${WORKDIR}/etc/hotplug.d/ieee80211/00-wifi-mem \
        ${D}${sysconfdir}/hotplug.d/ieee80211/00-wifi-mem

    install -d ${D}${sysconfdir}/hotplug.d/iface
    install -m 0755 ${WORKDIR}/etc/hotplug.d/iface/00-net-mem \
        ${D}${sysconfdir}/hotplug.d/iface/00-net-mem

    install -d ${D}${libdir}/dashboard
    install -m 0755 ${WORKDIR}/lib/dashboard/reserved_memory.sh \
        ${D}${libdir}/dashboard/reserved_memory.sh

    install -d ${D}${sbindir}
    install -m 0755 ${WORKDIR}/usr/sbin/mem_analyzer.sh \
        ${D}${sbindir}/mem_analyzer.sh
    install -m 0755 ${WORKDIR}/usr/sbin/mem_stage_delta.sh \
        ${D}${sbindir}/mem_stage_delta.sh
    install -m 0755 ${WORKDIR}/usr/sbin/memory_dashboard.sh \
        ${D}${sbindir}/memory_dashboard.sh
}

FILES:${PN} += " \
    ${sysconfdir}/hotplug.d/ieee80211/00-wifi-mem \
    ${sysconfdir}/hotplug.d/iface/00-net-mem \
    ${libdir}/dashboard/reserved_memory.sh \
    ${sbindir}/mem_analyzer.sh \
    ${sbindir}/mem_stage_delta.sh \
    ${sbindir}/memory_dashboard.sh \
"
