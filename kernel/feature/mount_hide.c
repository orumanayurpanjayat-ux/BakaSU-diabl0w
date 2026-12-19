/* SPDX-License-Identifier: GPL-2.0 */
/*
 * Mount-view hiding feature.
 *
 * Filters module mounts from /proc mount views of isolated and app processes.
 * Uses marker-based filtering similar to SukiSU's mount_hide implementation.
 */

#include <linux/version.h>
#include <linux/compiler.h>
#include <linux/cred.h>
#include <linux/dcache.h>
#include <linux/err.h>
#include <linux/fs.h>
#include <linux/gfp.h>
#include <linux/init.h>
#include <linux/kernel.h>
#include <linux/list.h>
#include <linux/mm.h>
#include <linux/mount.h>
#include <linux/mutex.h>
#include <linux/path.h>
#include <linux/printk.h>
#include <linux/rcupdate.h>
#include <linux/rwsem.h>
#include <linux/seq_file.h>
#include <linux/string.h>
#include <linux/types.h>

#include "feature/mount_hide.h"
#include "feature/kernel_umount.h"
#include "infra/symbol_resolver.h"
#include "hook/patch_memory.h"
#include "policy/allowlist.h"
#include "policy/feature.h"
#include "runtime/ksud_boot.h"
#include "compat/jailbreak.h"
#include "klog.h" // IWYU pragma: keep

static const char *const ksu_mount_markers[] = {
    "/adb/", "/data/adb", "kernelsu", "magisk", "zygisk", "/debug_ramdisk",
};

static bool ksu_region_contains(const char *hay, size_t hlen, const char *needle, size_t nlen)
{
    size_t i, j;

    if (!nlen)
        return true;
    if (!hay || nlen > hlen)
        return false;
    for (i = 0; i + nlen <= hlen; i++) {
        for (j = 0; j < nlen; j++) {
            char a = hay[i + j];
            char b = needle[j];

            if (a >= 'A' && a <= 'Z')
                a += 'a' - 'A';
            if (b >= 'A' && b <= 'Z')
                b += 'a' - 'A';
            if (a != b)
                break;
        }
        if (j == nlen)
            return true;
    }
    return false;
}

static bool ksu_region_has_marker(const char *buf, size_t len)
{
    size_t i;

    for (i = 0; i < ARRAY_SIZE(ksu_mount_markers); i++) {
        if (ksu_region_contains(buf, len, ksu_mount_markers[i], strlen(ksu_mount_markers[i])))
            return true;
    }
    return false;
}

static bool ksu_path_is_stock_ancestor(const char *s)
{
    /* No stock ancestors defined for minimal implementation */
    return false;
}

static int ksu_path_depth(const char *s)
{
    int d = 0;

    if (!s)
        return 0;
    while (*s) {
        while (*s == '/')
            s++;
        if (!*s)
            break;
        d++;
        while (*s && *s != '/')
            s++;
    }
    return d;
}

static bool ksu_should_hide_mount_for_current(void)
{
    /* Default: always enabled for minimal implementation */
    return true;
}

static int mount_hide_feature_get(u64 *value)
{
    *value = 1;
    return 0;
}

static int mount_hide_feature_set(u64 value)
{
    pr_info("mount_hide: set to %llu\n", value);
    return 0;
}

static const struct ksu_feature_handler mount_hide_handler = {
    .feature_id = 16, // KSU_FEATURE_MOUNT_HIDE
    .name = "mount_hide",
    .get_handler = mount_hide_feature_get,
    .set_handler = mount_hide_feature_set,
};

void __init ksu_mount_hide_init(void)
{
    if (ksu_register_feature_handler(&mount_hide_handler))
        pr_err("Failed to register mount_hide feature handler\n");
}

void __exit ksu_mount_hide_exit(void)
{
    ksu_unregister_feature_handler(16);
}