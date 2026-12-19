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

#ifndef __KSU_JAILBREAK_H
#define __KSU_JAILBREAK_H

#include <linux/cred.h>
#include <linux/jump_label.h>

DECLARE_STATIC_KEY_FALSE(ksu_kdp_key);
DECLARE_STATIC_KEY_FALSE(ksu_rkp_key);

int init_jailbreak(void);
void exit_jailbreak(void);

int ksu_rkp_branch_patch(void *dst, void *src);
void *ksu_rkp_get_stub(void *fn);
#ifdef __aarch64__
void ksu_rkp_branch_exit(void);
#endif

void ksu_put_cred(const struct cred *cred);
int ksu_commit_creds(struct cred *cred);

#endif
