# Patches

> Generated from `patches-list.json` — **v1.5.1-dev.1** (`dev`) · **14 patches** across **2 apps** · back to [README](README.md)

---

## Cell Survivor (defense.roguelike.cell.shoot.survivor)

**Supported versions:** `2.23` `2.20` `2.15`

| Patch | Details |
|---|---|
| **Bypass Force Update** | Bypasses in-game force update check, treating app always as up-to-date. |
| **Bypass Native Signature &amp; Package Verification** | Patches libappJni.so so that CheckPackageName and CheckApkSign always return 1 (success). |
| **Bypass PairIP License Check** | Bypasses Google Play Integrity / PairIP license check. |
| **Cleanup Dexopt Profiles** | Removes baseline.prof to prevent ART installation checksum mismatch warnings. |
| **Disable Analytics, Crashlytics &amp; Error Toasts** | Completely disables AppsFlyer, Bugly, OnlineConfig and annoying Google Play Games network toasts. |
| **Fix Native Libs, Debuggable &amp; Cleanup** | Sets extractNativeLibs and debuggable to true, and removes PairIP LicenseActivity if present. |
| **Free In-App Purchases** | Bypasses Google Play billing and immediately grants purchased diamonds/packs. |
| **Instant Rewarded Ads** | Makes rewarded videos always ready and immediately grants rewards without playing ads. |
| **Save Data Backup &amp; Restore** | Automatically backs up and restores save data from Android/media directory across installs. |

---

## Colony Flow (com.abi.colony.flow)

**Supported versions:** `1.0.94` `1.0.78` `1.0.76`

| Patch | Details |
|---|---|
| **Bypass License Check &amp; Auto-Restore Save Data** | Bypasses pairip signature/license checks and automatically restores backup save data from external storage. |
| **Disable Interstitial, App Open &amp; Banner Ads** | Bypasses interstitial, app-open and banner ads by intercepting readiness and show calls. |
| **Fix Native Libs &amp; Disable Analytics** | Sets extractNativeLibs to true and adds metadata to disable Firebase/Google analytics. |
| **Free In-App Purchases (IAP Bypass)** | Bypasses Google Play billing dialog and immediately simulates a successful purchase. |
| **Instant Rewarded Ads** | Bypasses rewarded video ads and immediately grants the reward. |

---
