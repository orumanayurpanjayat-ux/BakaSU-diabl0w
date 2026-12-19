#ifndef __KSU_H_VERSION_SPOOF
#define __KSU_H_VERSION_SPOOF

void ksu_version_spoof_init(void);
int ksu_set_spoof_release(const char *release);
int ksu_set_spoof_version(const char *version);
void ksu_version_spoof_exit(void);

#endif // __KSU_H_VERSION_SPOOF