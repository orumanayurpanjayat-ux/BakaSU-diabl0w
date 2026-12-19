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

#include <linux/jump_label.h>

#include "compat/jailbreak.h"

void kdp_jb_init(void);
void kdp_jb_exit(void);
void rkp_jb_init(void);
void rkp_jb_exit(void);
void defex_jb_init(void);

int init_jailbreak(void)
{
    kdp_jb_init();
    rkp_jb_init();
    defex_jb_init();
    return 0;
}

void exit_jailbreak(void)
{
    kdp_jb_exit();
    rkp_jb_exit();
}
