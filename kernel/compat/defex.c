/*
 * Samsung jailbreak compatibility layer (RKP / KDP / DEFEX bypass).
 *
 * Ported from diabl0w/KernelSU:
 *   https://github.com/diabl0w/KernelSU
 * Original author: diabl0w <b.lee2394@gmail.com>
 *
 * Credit to diabl0w for the original runtime jump-label based approach
 * to disabling Samsung DEFEX, implementing KDP cred handling, and working
 * around RKP hypervisor rodata protection by patching syscall handlers
 * with branches via aarch64_insn_patch_text.
 */

#include "compat/jailbreak.h"
#include "infra/symbol_resolver.h"
#include "klog.h"

static void *defex_enforce_fn;
static int defex_allow(void)
{
    return 0;
}

void defex_jb_init(void)
{
    void *new_fn = defex_allow;

    defex_enforce_fn = (void *)ksu_resolve_symbol_for_functable_hook("task_defex_enforce");
    if (!defex_enforce_fn)
        return;

    if (ksu_rkp_branch_patch(&defex_enforce_fn, &new_fn)) {
        pr_warn("KSU: DEFEX patch failed\n");
        return;
    }
    pr_info("KSU: Samsung DEFEX detected\n");
}
