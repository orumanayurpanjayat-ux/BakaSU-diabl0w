/* SPDX-License-Identifier: GPL-2.0 */
/*
 * Kernel version spoofing for KernelSU.
 * Spoofs the kernel release and version strings.
 * Adapted from SukiSU's version_spoof implementation.
 */

#include <linux/version.h>
#include <linux/utsname.h>
#include <linux/string.h>
#include <linux/kernel.h>
#include <linux/module.h>

static char spoof_release[65];
static char spoof_version[65];

void ksu_version_spoof_init(void)
{
    /* Initialize with current kernel version */
    strncpy(spoof_release, init_uts_ns.name.release, sizeof(spoof_release) - 1);
    spoof_release[sizeof(spoof_release) - 1] = '\0';
    strncpy(spoof_version, init_uts_ns.name.version, sizeof(spoof_version) - 1);
    spoof_version[sizeof(spoof_version) - 1] = '\0';
    pr_info("version_spoof: initialized with release=%s version=%s\n",
            spoof_release, spoof_version);
}

int ksu_set_spoof_release(const char *release)
{
    if (!release) {
        return -EINVAL;
    }
    strncpy(spoof_release, release, sizeof(spoof_release) - 1);
    spoof_release[sizeof(spoof_release) - 1] = '\0';
    pr_info("version_spoof: release set to %s\n", spoof_release);
    return 0;
}

int ksu_set_spoof_version(const char *version)
{
    if (!version) {
        return -EINVAL;
    }
    strncpy(spoof_version, version, sizeof(spoof_version) - 1);
    spoof_version[sizeof(spoof_version) - 1] = '\0';
    pr_info("version_spoof: version set to %s\n", spoof_version);
    return 0;
}

void ksu_version_spoof_exit(void)
{
    pr_info("version_spoof: exiting\n");
}