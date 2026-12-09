package app.morphe.patches.colonyflow

import app.morphe.patches.colonyflow.Constants.COMPATIBILITY_COLONY_FLOW
import app.morphe.patcher.patch.document
import app.morphe.patcher.patch.patch
import org.w3c.dom.Element

@Suppress("unused")
val manifestPatch =
    patch(
        name = "Fix Native Libs & Disable Analytics",
        description = "Sets extractNativeLibs to true and adds metadata to disable Firebase/Google analytics.",
    ) {
        compatibleWith(COMPATIBILITY_COLONY_FLOW)

        execute {
            document("AndroidManifest.xml").use { document ->
                val appList = document.getElementsByTagName("application")
                if (appList.length == 0) return@use
                val appElement = appList.item(0) as Element

                // Fix native library extraction crash on modern Android
                appElement.setAttribute("android:extractNativeLibs", "true")

                // Enable debuggable for adb run-as save data backup/restore
                appElement.setAttribute("android:debuggable", "true")

                // Remove PairIP LicenseActivity if present
                val activityList = document.getElementsByTagName("activity")
                for (i in 0 until activityList.length) {
                    val activity = activityList.item(i) as? Element ?: continue
                    if (activity.getAttribute("android:name").contains("LicenseActivity")) {
                        activity.parentNode?.removeChild(activity)
                    }
                }

                // Helper to set or append meta-data without creating duplicates
                val existingMeta = mutableMapOf<String, Element>()
                val metaList = document.getElementsByTagName("meta-data")
                for (i in 0 until metaList.length) {
                    val meta = metaList.item(i) as? Element ?: continue
                    val metaName = meta.getAttribute("android:name")
                    if (metaName.isNotEmpty()) {
                        existingMeta[metaName] = meta
                    }
                }

                fun setMetaData(name: String, value: String) {
                    val existing = existingMeta[name]
                    if (existing != null) {
                        existing.setAttribute("android:value", value)
                    } else {
                        val meta = document.createElement("meta-data")
                        meta.setAttribute("android:name", name)
                        meta.setAttribute("android:value", value)
                        appElement.appendChild(meta)
                    }
                }

                setMetaData("firebase_analytics_collection_enabled", "false")
                setMetaData("firebase_analytics_collection_deactivated", "true")
                setMetaData("firebase_crashlytics_collection_enabled", "false")
                setMetaData("google_analytics_adid_collection_enabled", "false")
                setMetaData("google_analytics_default_allow_ad_personalization_signals", "false")
            }
        }
    }
