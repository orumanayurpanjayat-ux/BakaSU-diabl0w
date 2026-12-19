#include <linux/export.h>
#include <linux/export.h>
#include <linux/export.h>
#include <linux/fs.h>
#include <linux/fs.h>
#include <linux/fs.h>
#include <linux/kobject.h>
#include <linux/kobject.h>
#include <linux/kobject.h>
#include <linux/module.h>
#include <linux/module.h>
#include <linux/module.h>
#include <linux/rcupdate.h>
#include <linux/rcupdate.h>
#include <linux/rcupdate.h>
#ifndef MODULE
#ifndef MODULE
#ifndef MODULE
#include <generated/compile.h>
#include <generated/compile.h>
#include <generated/compile.h>
#endif
#endif
#endif
#include <linux/version.h> /* LINUX_VERSION_CODE, KERNEL_VERSION macros */
#include <linux/version.h> /* LINUX_VERSION_CODE, KERNEL_VERSION macros */
#include <linux/version.h> /* LINUX_VERSION_CODE, KERNEL_VERSION macros */
#include <linux/moduleparam.h>
#include <linux/moduleparam.h>
#include <linux/moduleparam.h>



#ifdef CONFIG_KSU_SUSFS
#ifdef CONFIG_KSU_SUSFS
#ifdef CONFIG_KSU_SUSFS
#include <linux/susfs.h>
#include <linux/susfs.h>
#include <linux/susfs.h>
#endif
#endif
#endif
#include <linux/sched.h>
#include <linux/sched.h>
#include <linux/sched.h>



#include "policy/allowlist.h"
#include "policy/allowlist.h"
#include "policy/allowlist.h"
#include "policy/app_profile.h"
#include "policy/app_profile.h"
#include "policy/app_profile.h"
#include "policy/feature.h"
#include "policy/feature.h"
#include "policy/feature.h"
#include "klog.h" // IWYU pragma: keep
#include "klog.h" // IWYU pragma: keep
#include "klog.h" // IWYU pragma: keep
#include "manager/manager_observer.h"
#include "manager/manager_observer.h"
#include "manager/manager_observer.h"
#include "manager/throne_tracker.h"
#include "manager/throne_tracker.h"
#include "manager/throne_tracker.h"
#include "runtime/ksud.h"
#include "runtime/ksud.h"
#include "runtime/ksud.h"
#include "runtime/ksud_boot.h"
#include "runtime/ksud_boot.h"
#include "runtime/ksud_boot.h"
#include "supercall/supercall.h"
#include "supercall/supercall.h"
#include "supercall/supercall.h"
#include "ksu.h"
#include "ksu.h"
#include "ksu.h"
#include "infra/file_wrapper.h"
#include "infra/file_wrapper.h"
#include "infra/file_wrapper.h"
#include "selinux/selinux.h"
#include "selinux/selinux.h"
#include "selinux/selinux.h"
#include "selinux/sepolicy.h"
#include "selinux/sepolicy.h"
#include "selinux/sepolicy.h"
#include "hook/setuid_hook.h"
#include "hook/setuid_hook.h"
#include "hook/setuid_hook.h"
#include "compat/kernel_compat.h"
#include "compat/kernel_compat.h"
#include "compat/kernel_compat.h"
#include "feature/shell_su_adb_only.h"
#include "feature/shell_su_adb_only.h"
#include "feature/shell_su_adb_only.h"
#include "feature/sulog.h"
#include "feature/sulog.h"
#include "feature/sulog.h"
#include "feature/adb_root.h"
#include "feature/adb_root.h"
#include "feature/adb_root.h"
#include "feature/dynamic_manager.h"
#include "feature/dynamic_manager.h"
#include "feature/dynamic_manager.h"
#include "feature/module_blacklist.h"
#include "feature/module_blacklist.h"
#include "feature/module_blacklist.h"
#include "feature/sucompat.h"
#include "feature/sucompat.h"
#include "feature/sucompat.h"
#include "feature/selinux_hide/selinux_hide.h"
#include "feature/selinux_hide/selinux_hide.h"
#include "feature/selinux_hide/selinux_hide.h"
#include "infra/symbol_resolver.h"
#include "infra/symbol_resolver.h"
#include "infra/symbol_resolver.h"
#include "compat/jailbreak.h"
#include "compat/jailbreak.h"
#include "compat/jailbreak.h"
#include "preinit/preinit.h"
#include "preinit/preinit.h"
#include "preinit/preinit.h"
#include "uapi/supercall.h"
#include "uapi/supercall.h"
#include "uapi/supercall.h"



#ifdef CONFIG_ARM64
#ifdef CONFIG_ARM64
#ifdef CONFIG_ARM64
#include "compat/apatch_conflict.h"
#include "compat/apatch_conflict.h"
#include "compat/apatch_conflict.h"
#endif
#endif
#endif



// if we are in Tracepoint hook, and won't enable PATCH_SYSCALL_DISPATCHER, check x86-64 hooks
// if we are in Tracepoint hook, and won't enable PATCH_SYSCALL_DISPATCHER, check x86-64 hooks
// if we are in Tracepoint hook, and won't enable PATCH_SYSCALL_DISPATCHER, check x86-64 hooks
#if defined(CONFIG_KSU_TRACEPOINT_HOOK) && defined(__x86_64__) && !defined(CONFIG_KSU_X86_PATCH_SYSCALL_DISPATCHER)
#if defined(CONFIG_KSU_TRACEPOINT_HOOK) && defined(__x86_64__) && !defined(CONFIG_KSU_X86_PATCH_SYSCALL_DISPATCHER)
#if defined(CONFIG_KSU_TRACEPOINT_HOOK) && defined(__x86_64__) && !defined(CONFIG_KSU_X86_PATCH_SYSCALL_DISPATCHER)
#include <asm/cpufeature.h>
#include <asm/cpufeature.h>
#include <asm/cpufeature.h>
#include <linux/version.h>
#include <linux/version.h>
#include <linux/version.h>
#ifndef X86_FEATURE_INDIRECT_SAFE
#ifndef X86_FEATURE_INDIRECT_SAFE
#ifndef X86_FEATURE_INDIRECT_SAFE
#error "FATAL: Your kernel is missing the indirect syscall bypass patches!"
#error "FATAL: Your kernel is missing the indirect syscall bypass patches!"
#error "FATAL: Your kernel is missing the indirect syscall bypass patches!"
#endif
#endif
#endif
#endif
#endif
#endif



// workaround for A12-5.10 kernel
// workaround for A12-5.10 kernel
// workaround for A12-5.10 kernel
// Some third-party kernel (e.g. LineageOS) uses wrong toolchain, which supports
// Some third-party kernel (e.g. LineageOS) uses wrong toolchain, which supports
// Some third-party kernel (e.g. LineageOS) uses wrong toolchain, which supports
// CC_HAVE_STACKPROTECTOR_SYSREG while gki's toolchain doesn't.
// CC_HAVE_STACKPROTECTOR_SYSREG while gki's toolchain doesn't.
// CC_HAVE_STACKPROTECTOR_SYSREG while gki's toolchain doesn't.
// Therefore, ksu lkm, which uses gki toolchain, requires this __stack_chk_guard,
// Therefore, ksu lkm, which uses gki toolchain, requires this __stack_chk_guard,
// Therefore, ksu lkm, which uses gki toolchain, requires this __stack_chk_guard,
// while those third-party kernel can't provide.
// while those third-party kernel can't provide.
// while those third-party kernel can't provide.
// Thus, we manually provide it instead of using kernel's
// Thus, we manually provide it instead of using kernel's
// Thus, we manually provide it instead of using kernel's
#if defined(CONFIG_STACKPROTECTOR) &&                                                                                  \
#if defined(CONFIG_STACKPROTECTOR) &&                                                                                  \
#if defined(CONFIG_STACKPROTECTOR) &&                                                                                  \
    (defined(CONFIG_ARM64) && defined(MODULE) && !defined(CONFIG_STACKPROTECTOR_PER_TASK))
    (defined(CONFIG_ARM64) && defined(MODULE) && !defined(CONFIG_STACKPROTECTOR_PER_TASK))
    (defined(CONFIG_ARM64) && defined(MODULE) && !defined(CONFIG_STACKPROTECTOR_PER_TASK))
#include <linux/stackprotector.h>
#include <linux/stackprotector.h>
#include <linux/stackprotector.h>
#include <linux/random.h>
#include <linux/random.h>
#include <linux/random.h>
unsigned long __stack_chk_guard __ro_after_init __attribute__((visibility("hidden")));
unsigned long __stack_chk_guard __ro_after_init __attribute__((visibility("hidden")));
unsigned long __stack_chk_guard __ro_after_init __attribute__((visibility("hidden")));



__attribute__((no_stack_protector)) void __init ksu_setup_stack_chk_guard()
__attribute__((no_stack_protector)) void __init ksu_setup_stack_chk_guard()
__attribute__((no_stack_protector)) void __init ksu_setup_stack_chk_guard()
{
{
{
    unsigned long canary;
    unsigned long canary;
    unsigned long canary;



    /* Try to get a semi random initial value. */
    /* Try to get a semi random initial value. */
    /* Try to get a semi random initial value. */
    get_random_bytes(&canary, sizeof(canary));
    get_random_bytes(&canary, sizeof(canary));
    get_random_bytes(&canary, sizeof(canary));
    canary ^= LINUX_VERSION_CODE;
    canary ^= LINUX_VERSION_CODE;
    canary ^= LINUX_VERSION_CODE;
    canary &= CANARY_MASK;
    canary &= CANARY_MASK;
    canary &= CANARY_MASK;
    __stack_chk_guard = canary;
    __stack_chk_guard = canary;
    __stack_chk_guard = canary;
}
}
}



__attribute__((naked)) int __init kernelsu_init_early(void)
__attribute__((naked)) int __init kernelsu_init_early(void)
__attribute__((naked)) int __init kernelsu_init_early(void)
{
{
{
    asm("mov x19, x30;\n"
    asm("mov x19, x30;\n"
    asm("mov x19, x30;\n"
        "bl ksu_setup_stack_chk_guard;\n"
        "bl ksu_setup_stack_chk_guard;\n"
        "bl ksu_setup_stack_chk_guard;\n"
        "mov x30, x19;\n"
        "mov x30, x19;\n"
        "mov x30, x19;\n"
        "b kernelsu_init;\n");
        "b kernelsu_init;\n");
        "b kernelsu_init;\n");
}
}
}
#define NEED_OWN_STACKPROTECTOR 1
#define NEED_OWN_STACKPROTECTOR 1
#define NEED_OWN_STACKPROTECTOR 1
#else
#else
#else
#define NEED_OWN_STACKPROTECTOR 0
#define NEED_OWN_STACKPROTECTOR 0
#define NEED_OWN_STACKPROTECTOR 0
#endif
#endif
#endif



struct cred *ksu_cred;
struct cred *ksu_cred;
struct cred *ksu_cred;
bool ksu_late_loaded;
bool ksu_late_loaded;
bool ksu_late_loaded;



// dispatcher of ksu hooks
// dispatcher of ksu hooks
// dispatcher of ksu hooks
#ifdef CONFIG_KSU_TRACEPOINT_HOOK
#ifdef CONFIG_KSU_TRACEPOINT_HOOK
#ifdef CONFIG_KSU_TRACEPOINT_HOOK
#include "hook/syscall_hook_manager.h"
#include "hook/syscall_hook_manager.h"
#include "hook/syscall_hook_manager.h"
#include "hook/syscall_hook.h"
#include "hook/syscall_hook.h"
#include "hook/syscall_hook.h"
#else
#else
#else
#include "hook/lsm_hooks.h"
#include "hook/lsm_hooks.h"
#include "hook/lsm_hooks.h"
#endif
#endif
#endif



#if LINUX_VERSION_CODE >= KERNEL_VERSION(5, 10, 0)
#if LINUX_VERSION_CODE >= KERNEL_VERSION(5, 10, 0)
#if LINUX_VERSION_CODE >= KERNEL_VERSION(5, 10, 0)
#include "hook/lsm_hook_magic.h"
#include "hook/lsm_hook_magic.h"
#include "hook/lsm_hook_magic.h"
#endif
#endif
#endif



static inline void __init ksu_hook_init(void)
static inline void __init ksu_hook_init(void)
static inline void __init ksu_hook_init(void)
{
{
{
#if LINUX_VERSION_CODE >= KERNEL_VERSION(5, 10, 0)
#if LINUX_VERSION_CODE >= KERNEL_VERSION(5, 10, 0)
#if LINUX_VERSION_CODE >= KERNEL_VERSION(5, 10, 0)
    ksu_lsm_hook_magic_init();
    ksu_lsm_hook_magic_init();
    ksu_lsm_hook_magic_init();
#endif
#endif
#endif



#if defined(CONFIG_KSU_TRACEPOINT_HOOK)
#if defined(CONFIG_KSU_TRACEPOINT_HOOK)
#if defined(CONFIG_KSU_TRACEPOINT_HOOK)
    ksu_syscall_hook_init();
    ksu_syscall_hook_init();
    ksu_syscall_hook_init();
    ksu_syscall_hook_manager_init();
    ksu_syscall_hook_manager_init();
    ksu_syscall_hook_manager_init();
#elif defined(CONFIG_KSU_MANUAL_HOOK)
#elif defined(CONFIG_KSU_MANUAL_HOOK)
#elif defined(CONFIG_KSU_MANUAL_HOOK)
// only lsm hook need call init
// only lsm hook need call init
// only lsm hook need call init
#if LINUX_VERSION_CODE < KERNEL_VERSION(6, 8, 0)
#if LINUX_VERSION_CODE < KERNEL_VERSION(6, 8, 0)
#if LINUX_VERSION_CODE < KERNEL_VERSION(6, 8, 0)
    ksu_lsm_hook_built_in_init();
    ksu_lsm_hook_built_in_init();
    ksu_lsm_hook_built_in_init();
#endif
#endif
#endif
#elif defined(CONFIG_KSU_SUSFS)
#elif defined(CONFIG_KSU_SUSFS)
#elif defined(CONFIG_KSU_SUSFS)
#if LINUX_VERSION_CODE < KERNEL_VERSION(6, 8, 0)
#if LINUX_VERSION_CODE < KERNEL_VERSION(6, 8, 0)
#if LINUX_VERSION_CODE < KERNEL_VERSION(6, 8, 0)
    ksu_lsm_hook_built_in_init();
    ksu_lsm_hook_built_in_init();
    ksu_lsm_hook_built_in_init();
#endif
#endif
#endif
    susfs_init();
    susfs_init();
    susfs_init();
#else
#else
#else
#error "Unsupported hook type"
#error "Unsupported hook type"
#error "Unsupported hook type"
#endif
#endif
#endif
}
}
}



static inline void __exit ksu_hook_exit(void)
static inline void __exit ksu_hook_exit(void)
static inline void __exit ksu_hook_exit(void)
{
{
{
#if LINUX_VERSION_CODE >= KERNEL_VERSION(5, 10, 0)
#if LINUX_VERSION_CODE >= KERNEL_VERSION(5, 10, 0)
#if LINUX_VERSION_CODE >= KERNEL_VERSION(5, 10, 0)
    ksu_lsm_hook_magic_exit();
    ksu_lsm_hook_magic_exit();
    ksu_lsm_hook_magic_exit();
#endif
#endif
#endif



#if defined(CONFIG_KSU_TRACEPOINT_HOOK)
#if defined(CONFIG_KSU_TRACEPOINT_HOOK)
#if defined(CONFIG_KSU_TRACEPOINT_HOOK)
    ksu_syscall_hook_manager_exit();
    ksu_syscall_hook_manager_exit();
    ksu_syscall_hook_manager_exit();
#else
#else
#else
    ksu_sucompat_exit();
    ksu_sucompat_exit();
    ksu_sucompat_exit();
    ksu_setuid_hook_exit();
    ksu_setuid_hook_exit();
    ksu_setuid_hook_exit();
#endif
#endif
#endif
}
}
}



void setup_ksu_cred(void)
void setup_ksu_cred(void)
void setup_ksu_cred(void)
{
{
{
    setup_ksu_cred_selinux();
    setup_ksu_cred_selinux();
    setup_ksu_cred_selinux();
    if (init_session_keyring == NULL) {
    if (init_session_keyring == NULL) {
    if (init_session_keyring == NULL) {
        init_session_keyring = ksu_get_session_keyring(current_cred());
        init_session_keyring = ksu_get_session_keyring(current_cred());
        init_session_keyring = ksu_get_session_keyring(current_cred());
    }
    }
    }



    setup_ksu_cred_session_keyring();
    setup_ksu_cred_session_keyring();
    setup_ksu_cred_session_keyring();
}
}
}



#ifdef CONFIG_KSU_DEBUG
#ifdef CONFIG_KSU_DEBUG
#ifdef CONFIG_KSU_DEBUG
bool allow_shell = true;
bool allow_shell = true;
bool allow_shell = true;
#else
#else
#else
bool allow_shell = false;
bool allow_shell = false;
bool allow_shell = false;
#endif
#endif
#endif



bool ksu_no_custom_rc = false;
bool ksu_no_custom_rc = false;
bool ksu_no_custom_rc = false;
module_param_named(norc, ksu_no_custom_rc, bool, 0);
module_param_named(norc, ksu_no_custom_rc, bool, 0);
module_param_named(norc, ksu_no_custom_rc, bool, 0);



#ifdef MODULE
#ifdef MODULE
#ifdef MODULE
bool ksu_bundled = false;
bool ksu_bundled = false;
bool ksu_bundled = false;
module_param_named(bundled, ksu_bundled, bool, 0);
module_param_named(bundled, ksu_bundled, bool, 0);
module_param_named(bundled, ksu_bundled, bool, 0);
#endif
#endif
#endif



char ksu_block_modules[256];
char ksu_block_modules[256];
char ksu_block_modules[256];
module_param_string(block_modules, ksu_block_modules, sizeof(ksu_block_modules), 0);
module_param_string(block_modules, ksu_block_modules, sizeof(ksu_block_modules), 0);
module_param_string(block_modules, ksu_block_modules, sizeof(ksu_block_modules), 0);
MODULE_PARM_DESC(block_modules, "Comma-separated preset module names to acknowledge without loading");
MODULE_PARM_DESC(block_modules, "Comma-separated preset module names to acknowledge without loading");
MODULE_PARM_DESC(block_modules, "Comma-separated preset module names to acknowledge without loading");



int __init kernelsu_init(void)
int __init kernelsu_init(void)
int __init kernelsu_init(void)
{
{
{
    int ret;
    int ret;
    int ret;



    // clang-format off
    // clang-format off
    // clang-format off
    
    
    
    // ddk in x86-64 doesn't have generated/compile.h
    // ddk in x86-64 doesn't have generated/compile.h
    // ddk in x86-64 doesn't have generated/compile.h
    // manually ifdef in there...
    // manually ifdef in there...
    // manually ifdef in there...
#ifdef MODULE
#ifdef MODULE
#ifdef MODULE
    #if defined(__x86_64__) 
    #if defined(__x86_64__) 
    #if defined(__x86_64__) 
        pr_info("Initialized with driver version: %u, full_version: %s, ABI: x86-64, Work mode: LKM, ksu_uapi_version: %d\n", KSU_VERSION, KSU_VERSION_FULL, KERNEL_SU_UAPI_VERSION);
        pr_info("Initialized with driver version: %u, full_version: %s, ABI: x86-64, Work mode: LKM, ksu_uapi_version: %d\n", KSU_VERSION, KSU_VERSION_FULL, KERNEL_SU_UAPI_VERSION);
        pr_info("Initialized with driver version: %u, full_version: %s, ABI: x86-64, Work mode: LKM, ksu_uapi_version: %d\n", KSU_VERSION, KSU_VERSION_FULL, KERNEL_SU_UAPI_VERSION);
    #elif defined(CONFIG_ARM64)
    #elif defined(CONFIG_ARM64)
    #elif defined(CONFIG_ARM64)
        pr_info("Initialized with driver version: %u, full_version: %s, ABI: aarch64, Work mode: LKM, ksu_uapi_version: %d\n", KSU_VERSION, KSU_VERSION_FULL, KERNEL_SU_UAPI_VERSION);
        pr_info("Initialized with driver version: %u, full_version: %s, ABI: aarch64, Work mode: LKM, ksu_uapi_version: %d\n", KSU_VERSION, KSU_VERSION_FULL, KERNEL_SU_UAPI_VERSION);
        pr_info("Initialized with driver version: %u, full_version: %s, ABI: aarch64, Work mode: LKM, ksu_uapi_version: %d\n", KSU_VERSION, KSU_VERSION_FULL, KERNEL_SU_UAPI_VERSION);
    #else
    #else
    #else
        #error Unsupported arch!
        #error Unsupported arch!
        #error Unsupported arch!
    #endif
    #endif
    #endif
#else
#else
#else
    pr_info("Initialized with driver version: %u, full_version: %s, ABI: %s, Work mode: Built-in, ksu_uapi_version: %d\n", KSU_VERSION, KSU_VERSION_FULL, UTS_MACHINE, KERNEL_SU_UAPI_VERSION);
    pr_info("Initialized with driver version: %u, full_version: %s, ABI: %s, Work mode: Built-in, ksu_uapi_version: %d\n", KSU_VERSION, KSU_VERSION_FULL, UTS_MACHINE, KERNEL_SU_UAPI_VERSION);
    pr_info("Initialized with driver version: %u, full_version: %s, ABI: %s, Work mode: Built-in, ksu_uapi_version: %d\n", KSU_VERSION, KSU_VERSION_FULL, UTS_MACHINE, KERNEL_SU_UAPI_VERSION);
#endif
#endif
#endif
    // clang-format on
    // clang-format on
    // clang-format on



#ifdef MODULE
#ifdef MODULE
#ifdef MODULE
    ksu_late_loaded = (current->pid != 1);
    ksu_late_loaded = (current->pid != 1);
    ksu_late_loaded = (current->pid != 1);
#else
#else
#else
    ksu_late_loaded = false;
    ksu_late_loaded = false;
    ksu_late_loaded = false;
#endif
#endif
#endif



    // If we are in tracepoint hook, and won't enable PATCH_SYSCALL_DISPATCHER, check x86-64 hooks
    // If we are in tracepoint hook, and won't enable PATCH_SYSCALL_DISPATCHER, check x86-64 hooks
    // If we are in tracepoint hook, and won't enable PATCH_SYSCALL_DISPATCHER, check x86-64 hooks
#if defined(__x86_64__) && !defined(CONFIG_KSU_X86_PATCH_SYSCALL_DISPATCHER)
#if defined(__x86_64__) && !defined(CONFIG_KSU_X86_PATCH_SYSCALL_DISPATCHER)
#if defined(__x86_64__) && !defined(CONFIG_KSU_X86_PATCH_SYSCALL_DISPATCHER)
    // If the kernel has the hardening patch, X86_FEATURE_INDIRECT_SAFE must be set
    // If the kernel has the hardening patch, X86_FEATURE_INDIRECT_SAFE must be set
    // If the kernel has the hardening patch, X86_FEATURE_INDIRECT_SAFE must be set
    if (!boot_cpu_has(X86_FEATURE_INDIRECT_SAFE)) {
    if (!boot_cpu_has(X86_FEATURE_INDIRECT_SAFE)) {
    if (!boot_cpu_has(X86_FEATURE_INDIRECT_SAFE)) {
        pr_alert("*************************************************************");
        pr_alert("*************************************************************");
        pr_alert("*************************************************************");
        pr_alert("**     NOTICE NOTICE NOTICE NOTICE NOTICE NOTICE NOTICE    **");
        pr_alert("**     NOTICE NOTICE NOTICE NOTICE NOTICE NOTICE NOTICE    **");
        pr_alert("**     NOTICE NOTICE NOTICE NOTICE NOTICE NOTICE NOTICE    **");
        pr_alert("**                                                         **");
        pr_alert("**                                                         **");
        pr_alert("**                                                         **");
        pr_alert("**        X86_FEATURE_INDIRECT_SAFE is not enabled!        **");
        pr_alert("**        X86_FEATURE_INDIRECT_SAFE is not enabled!        **");
        pr_alert("**        X86_FEATURE_INDIRECT_SAFE is not enabled!        **");
        pr_alert("**      KernelSU will abort initialization to prevent      **");
        pr_alert("**      KernelSU will abort initialization to prevent      **");
        pr_alert("**      KernelSU will abort initialization to prevent      **");
        pr_alert("**                     kernel panic.                       **");
        pr_alert("**                     kernel panic.                       **");
        pr_alert("**                     kernel panic.                       **");
        pr_alert("**                                                         **");
        pr_alert("**                                                         **");
        pr_alert("**                                                         **");
        pr_alert("**     NOTICE NOTICE NOTICE NOTICE NOTICE NOTICE NOTICE    **");
        pr_alert("**     NOTICE NOTICE NOTICE NOTICE NOTICE NOTICE NOTICE    **");
        pr_alert("**     NOTICE NOTICE NOTICE NOTICE NOTICE NOTICE NOTICE    **");
        pr_alert("*************************************************************");
        pr_alert("*************************************************************");
        pr_alert("*************************************************************");
        return -ENOSYS;
        return -ENOSYS;
        return -ENOSYS;
    }
    }
    }
#endif
#endif
#endif



#ifdef CONFIG_KSU_DEBUG
#ifdef CONFIG_KSU_DEBUG
#ifdef CONFIG_KSU_DEBUG
    pr_alert("*************************************************************");
    pr_alert("*************************************************************");
    pr_alert("*************************************************************");
    pr_alert("**     NOTICE NOTICE NOTICE NOTICE NOTICE NOTICE NOTICE    **");
    pr_alert("**     NOTICE NOTICE NOTICE NOTICE NOTICE NOTICE NOTICE    **");
    pr_alert("**     NOTICE NOTICE NOTICE NOTICE NOTICE NOTICE NOTICE    **");
    pr_alert("**                                                         **");
    pr_alert("**                                                         **");
    pr_alert("**                                                         **");
    pr_alert("**          You are running KernelSU in DEBUG mode         **");
    pr_alert("**          You are running KernelSU in DEBUG mode         **");
    pr_alert("**          You are running KernelSU in DEBUG mode         **");
    pr_alert("**                                                         **");
    pr_alert("**                                                         **");
    pr_alert("**                                                         **");
    pr_alert("**     NOTICE NOTICE NOTICE NOTICE NOTICE NOTICE NOTICE    **");
    pr_alert("**     NOTICE NOTICE NOTICE NOTICE NOTICE NOTICE NOTICE    **");
    pr_alert("**     NOTICE NOTICE NOTICE NOTICE NOTICE NOTICE NOTICE    **");
    pr_alert("*************************************************************");
    pr_alert("*************************************************************");
    pr_alert("*************************************************************");
#endif
#endif
#endif



    if (allow_shell) {
    if (allow_shell) {
    if (allow_shell) {
        pr_alert("shell is allowed at init!");
        pr_alert("shell is allowed at init!");
        pr_alert("shell is allowed at init!");
    }
    }
    }



    ksu_cred = prepare_creds();
    ksu_cred = prepare_creds();
    ksu_cred = prepare_creds();
    if (!ksu_cred) {
    if (!ksu_cred) {
    if (!ksu_cred) {
        pr_err("prepare cred failed!\n");
        pr_err("prepare cred failed!\n");
        pr_err("prepare cred failed!\n");
        return -ENOSYS;
        return -ENOSYS;
        return -ENOSYS;
    }
    }
    }



    pr_info("initializing symbol resolver\n");
    pr_info("initializing symbol resolver\n");
    pr_info("initializing symbol resolver\n");
    ksu_init_symbol_resolver();
    ksu_init_symbol_resolver();
    ksu_init_symbol_resolver();



    // Detect and work around Samsung RKP/KDP/DEFEX, ported from
    // Detect and work around Samsung RKP/KDP/DEFEX, ported from
    // Detect and work around Samsung RKP/KDP/DEFEX, ported from
    // diabl0w/KernelSU (https://github.com/diabl0w/KernelSU)
    // diabl0w/KernelSU (https://github.com/diabl0w/KernelSU)
    // diabl0w/KernelSU (https://github.com/diabl0w/KernelSU)
    init_jailbreak();
    init_jailbreak();
    init_jailbreak();



    ret = ksu_selinux_inode_init();
    ret = ksu_selinux_inode_init();
    ret = ksu_selinux_inode_init();
    if (ret) {
    if (ret) {
    if (ret) {
        exit_jailbreak();
        exit_jailbreak();
        exit_jailbreak();
        put_cred(ksu_cred);
        put_cred(ksu_cred);
        put_cred(ksu_cred);
        ksu_cred = NULL;
        ksu_cred = NULL;
        ksu_cred = NULL;
        return ret;
        return ret;
        return ret;
    }
    }
    }
#ifdef CONFIG_ARM64
#ifdef CONFIG_ARM64
#ifdef CONFIG_ARM64
    ksu_start_apatch_conflict_check();
    ksu_start_apatch_conflict_check();
    ksu_start_apatch_conflict_check();
#endif
#endif
#endif
    ksu_selinux_init();
    ksu_selinux_init();
    ksu_selinux_init();
    ksu_feature_init();
    ksu_feature_init();
    ksu_feature_init();



#ifdef CONFIG_KSU_MOUNT_HIDE
#ifdef CONFIG_KSU_MOUNT_HIDE
#ifdef CONFIG_KSU_MOUNT_HIDE
    ksu_mount_hide_init();
    ksu_mount_hide_init();
    ksu_mount_hide_init();
#endif
#endif
#endif



#ifdef CONFIG_KSU_AVC_SPOOF
#ifdef CONFIG_KSU_AVC_SPOOF
#ifdef CONFIG_KSU_AVC_SPOOF
    ksu_avc_spoof_init();
    ksu_avc_spoof_init();
    ksu_avc_spoof_init();
#endif
#endif
#endif



#ifdef CONFIG_KSU_UTS_SPOOF
#ifdef CONFIG_KSU_UTS_SPOOF
#ifdef CONFIG_KSU_UTS_SPOOF
    ksu_uts_spoof_init();
    ksu_uts_spoof_init();
    ksu_uts_spoof_init();
#endif
#endif
#endif



    ksu_sulog_init();
    ksu_sulog_init();
    ksu_sulog_init();
    ksu_adb_root_init();
    ksu_adb_root_init();
    ksu_adb_root_init();
    ksu_selinux_hide_init();
    ksu_selinux_hide_init();
    ksu_selinux_hide_init();
    ksu_shell_su_adb_only_init();
    ksu_shell_su_adb_only_init();
    ksu_shell_su_adb_only_init();



    ksu_supercalls_init();
    ksu_supercalls_init();
    ksu_supercalls_init();
    ksu_app_profile_init();
    ksu_app_profile_init();
    ksu_app_profile_init();



    ksu_setuid_hook_init();
    ksu_setuid_hook_init();
    ksu_setuid_hook_init();
    ksu_sucompat_init();
    ksu_sucompat_init();
    ksu_sucompat_init();
    if (ksu_late_loaded) {
    if (ksu_late_loaded) {
    if (ksu_late_loaded) {
        // This way are only happen when tracepoint+lkm
        // This way are only happen when tracepoint+lkm
        // This way are only happen when tracepoint+lkm
        // so we use ifdef MODULE there to avoid manual hook compile failed
        // so we use ifdef MODULE there to avoid manual hook compile failed
        // so we use ifdef MODULE there to avoid manual hook compile failed
#ifdef MODULE
#ifdef MODULE
#ifdef MODULE
        pr_info("late load mode, skipping kprobe hooks\n");
        pr_info("late load mode, skipping kprobe hooks\n");
        pr_info("late load mode, skipping kprobe hooks\n");



        apply_kernelsu_rules();
        apply_kernelsu_rules();
        apply_kernelsu_rules();
        cache_sid();
        cache_sid();
        cache_sid();
        setup_ksu_cred();
        setup_ksu_cred();
        setup_ksu_cred();



        // Grant current process (ksud late-load) root
        // Grant current process (ksud late-load) root
        // Grant current process (ksud late-load) root
        // with KSU SELinux domain before enforcing SELinux, so it
        // with KSU SELinux domain before enforcing SELinux, so it
        // with KSU SELinux domain before enforcing SELinux, so it
        // can continue to access /data/app etc. after enforcement.
        // can continue to access /data/app etc. after enforcement.
        // can continue to access /data/app etc. after enforcement.
        escape_to_root_for_init();
        escape_to_root_for_init();
        escape_to_root_for_init();



        ksu_allowlist_init();
        ksu_allowlist_init();
        ksu_allowlist_init();
        ksu_load_allow_list();
        ksu_load_allow_list();
        ksu_load_allow_list();



        ksu_hook_init();
        ksu_hook_init();
        ksu_hook_init();



        ksu_throne_tracker_init();
        ksu_throne_tracker_init();
        ksu_throne_tracker_init();
        ksu_observer_init();
        ksu_observer_init();
        ksu_observer_init();
        ksu_file_wrapper_init();
        ksu_file_wrapper_init();
        ksu_file_wrapper_init();



        ksu_boot_completed = true;
        ksu_boot_completed = true;
        ksu_boot_completed = true;
        track_throne(TRACK_THRONE_FORCE_SYNCHRONOUS);
        track_throne(TRACK_THRONE_FORCE_SYNCHRONOUS);
        track_throne(TRACK_THRONE_FORCE_SYNCHRONOUS);



        ksu_feature_apply_forced();
        ksu_feature_apply_forced();
        ksu_feature_apply_forced();



        if (!getenforce()) {
        if (!getenforce()) {
        if (!getenforce()) {
            pr_info("Permissive SELinux, enforcing\n");
            pr_info("Permissive SELinux, enforcing\n");
            pr_info("Permissive SELinux, enforcing\n");
            setenforce(true);
            setenforce(true);
            setenforce(true);
        }
        }
        }
#endif
#endif
#endif
    } else {
    } else {
    } else {
        ksu_hook_init();
        ksu_hook_init();
        ksu_hook_init();



        ksu_module_blacklist_init(ksu_block_modules);
        ksu_module_blacklist_init(ksu_block_modules);
        ksu_module_blacklist_init(ksu_block_modules);



        ksu_allowlist_init();
        ksu_allowlist_init();
        ksu_allowlist_init();



        ksu_throne_tracker_init();
        ksu_throne_tracker_init();
        ksu_throne_tracker_init();



        ksu_ksud_init();
        ksu_ksud_init();
        ksu_ksud_init();



        ksu_preinit_init();
        ksu_preinit_init();
        ksu_preinit_init();



        ksu_file_wrapper_init();
        ksu_file_wrapper_init();
        ksu_file_wrapper_init();
    }
    }
    }



#ifdef MODULE
#ifdef MODULE
#ifdef MODULE
#ifndef CONFIG_KSU_DEBUG
#ifndef CONFIG_KSU_DEBUG
#ifndef CONFIG_KSU_DEBUG
    kobject_del(&THIS_MODULE->mkobj.kobj);
    kobject_del(&THIS_MODULE->mkobj.kobj);
    kobject_del(&THIS_MODULE->mkobj.kobj);
#endif
#endif
#endif
#endif
#endif
#endif
    return 0;
    return 0;
    return 0;
}
}
}



void __exit kernelsu_exit(void)
void __exit kernelsu_exit(void)
void __exit kernelsu_exit(void)
{
{
{
    // Phase 1: Stop all hooks first to prevent new callbacks
    // Phase 1: Stop all hooks first to prevent new callbacks
    // Phase 1: Stop all hooks first to prevent new callbacks
    ksu_hook_exit();
    ksu_hook_exit();
    ksu_hook_exit();
    ksu_supercalls_exit();
    ksu_supercalls_exit();
    ksu_supercalls_exit();



    if (!ksu_late_loaded) {
    if (!ksu_late_loaded) {
    if (!ksu_late_loaded) {
        ksu_ksud_exit();
        ksu_ksud_exit();
        ksu_ksud_exit();
        ksu_preinit_exit();
        ksu_preinit_exit();
        ksu_preinit_exit();
    }
    }
    }



    // Wait for any in-flight RCU readers (e.g. handler traversing allow_list)
    // Wait for any in-flight RCU readers (e.g. handler traversing allow_list)
    // Wait for any in-flight RCU readers (e.g. handler traversing allow_list)
    synchronize_rcu();
    synchronize_rcu();
    synchronize_rcu();



    // Phase 2: Now safe to release data structures
    // Phase 2: Now safe to release data structures
    // Phase 2: Now safe to release data structures
    ksu_observer_exit();
    ksu_observer_exit();
    ksu_observer_exit();



    ksu_throne_tracker_exit();
    ksu_throne_tracker_exit();
    ksu_throne_tracker_exit();



    ksu_allowlist_exit();
    ksu_allowlist_exit();
    ksu_allowlist_exit();



    ksu_shell_su_adb_only_exit();
    ksu_shell_su_adb_only_exit();
    ksu_shell_su_adb_only_exit();
    ksu_selinux_hide_exit();
    ksu_selinux_hide_exit();
    ksu_selinux_hide_exit();
    ksu_original_symbols_exit();
    ksu_original_symbols_exit();
    ksu_original_symbols_exit();
    ksu_adb_root_exit();
    ksu_adb_root_exit();
    ksu_adb_root_exit();
    ksu_sulog_exit();
    ksu_sulog_exit();
    ksu_sulog_exit();
    ksu_feature_exit();
    ksu_feature_exit();
    ksu_feature_exit();
    ksu_module_blacklist_exit();
    ksu_module_blacklist_exit();
    ksu_module_blacklist_exit();



    exit_jailbreak();
    exit_jailbreak();
    exit_jailbreak();
    ksu_put_cred(ksu_cred);
    ksu_put_cred(ksu_cred);
    ksu_put_cred(ksu_cred);
}
}
}



#if NEED_OWN_STACKPROTECTOR
#if NEED_OWN_STACKPROTECTOR
#if NEED_OWN_STACKPROTECTOR
module_init(kernelsu_init_early);
module_init(kernelsu_init_early);
module_init(kernelsu_init_early);
#else
#else
#else
module_init(kernelsu_init);
module_init(kernelsu_init);
module_init(kernelsu_init);
#endif
#endif
#endif
module_exit(kernelsu_exit);
module_exit(kernelsu_exit);
module_exit(kernelsu_exit);
module_param(allow_shell, bool, 0);
module_param(allow_shell, bool, 0);
module_param(allow_shell, bool, 0);



MODULE_LICENSE("GPL");
MODULE_LICENSE("GPL");
MODULE_LICENSE("GPL");
MODULE_AUTHOR("weishu");
MODULE_AUTHOR("weishu");
MODULE_AUTHOR("weishu");
MODULE_DESCRIPTION("Android KernelSU");
MODULE_DESCRIPTION("Android KernelSU");
MODULE_DESCRIPTION("Android KernelSU");



#if LINUX_VERSION_CODE >= KERNEL_VERSION(5, 0, 0)
#if LINUX_VERSION_CODE >= KERNEL_VERSION(5, 0, 0)
#if LINUX_VERSION_CODE >= KERNEL_VERSION(5, 0, 0)
#if LINUX_VERSION_CODE >= KERNEL_VERSION(6, 13, 0)
#if LINUX_VERSION_CODE >= KERNEL_VERSION(6, 13, 0)
#if LINUX_VERSION_CODE >= KERNEL_VERSION(6, 13, 0)
MODULE_IMPORT_NS("VFS_internal_I_am_really_a_filesystem_and_am_NOT_a_driver");
MODULE_IMPORT_NS("VFS_internal_I_am_really_a_filesystem_and_am_NOT_a_driver");
MODULE_IMPORT_NS("VFS_internal_I_am_really_a_filesystem_and_am_NOT_a_driver");
#else
#else
#else
MODULE_IMPORT_NS(VFS_internal_I_am_really_a_filesystem_and_am_NOT_a_driver);
MODULE_IMPORT_NS(VFS_internal_I_am_really_a_filesystem_and_am_NOT_a_driver);
MODULE_IMPORT_NS(VFS_internal_I_am_really_a_filesystem_and_am_NOT_a_driver);
#endif
#endif
#endif
#endif
#endif
#endif
