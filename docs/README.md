# ReBakaSU
<img align='right' src='ReBakaSU_Clean.svg' width='220px' alt="ReBakaSU Icon">

Formerly known as: ReSukiSU

**English** | [�r?��"�,-�-�](./zh/README.md)

A [`tiann/KernelSU`](https://github.com/tiann/KernelSU)'s downstream, enhanced with SukiSU features and redesigned with the ReBakaSU logo.

[![Latest release](https://img.shields.io/github/v/release/ReBakaSU/ReBakaSU?label=Release&logo=github)](https://github.com/ReBakaSU/ReBakaSU/releases/latest)
[![Latest CI build (nightly.link)](https://img.shields.io/badge/nightly.link-Latest%20CI%20Build-800080)](https://nightly.link/ReBakaSU/ReBakaSU/workflows/build-manager/main)
[![Channel](https://img.shields.io/badge/Follow-Telegram-blue.svg?logo=telegram)](https://t.me/ReBakaSU_Grp)
[![Kernel License: GPL v2](https://img.shields.io/badge/License-GPL%20v2-orange.svg?logo=gnu)](https://www.gnu.org/licenses/old-licenses/gpl-2.0.en.html)
[![Other part License:GPL v3](https://img.shields.io/github/license/ReBakaSU/ReBakaSU?logo=gnu)](../LICENSE)

## Features

1. Kernel-based `su` and root access management
2. Module system based on [metamodules](https://kernelsu.org/guide/metamodule.html): Pluggable infrastructure for systemless modifications.
3. [App Profile](https://kernelsu.org/guide/app-profile.html): Lock up the root power in a cage
4. Support non-GKI and GKI 1.0
5. Tweaks to the manager theme and the built-in susfs management tool.
6. Multi manager support, for default [Official KernelSU](https://github.com/tiann/KernelSU)/[KOWSU](https://github.com/KOWX712/KernelSU) is supported work as manager with ReBakaSU's kernel
7. **Mount Hide**: Filter module mounts from /proc mount views of isolated and app processes
8. **AVC Log Spoofing**: Prevent SELinux context leaks in AVC denial logs
9. **UTS Name Spoofing**: Spoof kernel release and version strings via uname()

## Compatibility Status

- ReBakaSU officially supports Android GKI 2.0 devices (kernel 5.10+).
- Older kernels (3.4+) are also compatible, but the kernel will have to be built manually.
- Currently, only `arm64-v8a`, `armeabi-v7a` and `X86_64` are supported.
- [SUSFS](https://gitlab.com/simonpunk/susfs4ksu) in this project is **ONLY** support backport to kernel 4.3+
- `Tracepoint Syscall Redirect hook` is only support with GKI2(5.10+) kernel

## Hook Mode
- `Tracepoint Syscall Redirect hook` The default hook mode, from [upstream](https://github.com/tiann/KernelSU), but its only support GKI2 kernel with `arm64-v8a` or `x86_64` ABI
- `Manual Hook` The most compatible Hook, support from Linux kernel 3.4 to Linux kernel 6.18
- `SUSFS Inline Hook` An hook from [SuSFS](https://github.com/simonpunk/susfs4ksu), like `Manual Hook`, but provide from `SUSFS` project, not this project
- `Mount Hide` Filter module mounts from proc views
- `AVC Spoof` Change ACD SIDs in audit logs
- `Uts Spoof` Spoof kernel release/version

## Artwork

The artwork and visual files ([`docs/ReBakaSU_Clean.svg`](./ReBakaSU_Clean.svg), [`docs/ReBakaSU_Full.svg`](./ReBakaSU_Full.svg), and [`manager/app/src/main/res/drawable/ic_launcher_foreground.xml`](../../manager/app/src/main/res/drawable/ic_launcher_foreground.xml)) are created by [OukaroMF](https://github.com/OukaroMF) and [diabl0w](https://github.com/diabl0w) under layered license arrangements. See [`ASSETS_LICENSE.md`](../ASSETS_LICENSE.md) and [`ASSETS_LICENSE.zh-CN.md`](../ASSETS_LICENSE.zh-CN.md) for details.

## License

- Kernel: GPL v2 (GPL v2 only)
- Manager: GPL v3 or later
- Artwork: See individual license files

Help translate ReBakaSU on Weblate: https://hosted.weblate.org/engage/rebakasu/