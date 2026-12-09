package app.morphe.patches.colonyflow

import app.morphe.patches.colonyflow.Constants.COMPATIBILITY_COLONY_FLOW
import app.morphe.patcher.Fingerprint
import app.morphe.patcher.extensions.InstructionExtensions.addInstructions
import app.morphe.patcher.patch.patch
import app.morphe.patcher.util.returnEarly

private const val PAIRIP_LICENSE_CLIENT = "Lcom/pairip/licensecheck/LicenseClient;"
private const val PAIRIP_SIGNATURE_CHECK = "Lcom/pairip/SignatureCheck;"

internal object LicenseClientCheckLicenseFingerprint : Fingerprint(
    definingClass = PAIRIP_LICENSE_CLIENT,
    name = "checkLicense",
    parameters = listOf("Landroid/content/Context;"),
)

internal object SignatureCheckVerifyIntegrityFingerprint : Fingerprint(
    definingClass = PAIRIP_SIGNATURE_CHECK,
    name = "verifyIntegrity",
    parameters = listOf("Landroid/content/Context;"),
)

internal object SignatureCheckVerifySignatureMatchesFingerprint : Fingerprint(
    definingClass = PAIRIP_SIGNATURE_CHECK,
    name = "verifySignatureMatches",
    parameters = listOf("Ljava/lang/String;"),
    returnType = "Z",
)

@Suppress("unused")
val licenseAndPrefsPatch =
    patch(
        name = "Bypass License Check & Auto-Restore Save Data",
        description = "Bypasses pairip signature/license checks and automatically restores backup save data from external storage.",
    ) {
        compatibleWith(COMPATIBILITY_COLONY_FLOW)

        execute {
            SignatureCheckVerifyIntegrityFingerprint.methodOrNull?.returnEarly()
            SignatureCheckVerifySignatureMatchesFingerprint.methodOrNull?.returnEarly(true)

            LicenseClientCheckLicenseFingerprint.method.addInstructions(
                0,
                """
                :try_start_save_restore
                const/4 t0, 0x0
                invoke-virtual {p0, t0}, Landroid/content/Context;->getExternalFilesDir(Ljava/lang/String;)Ljava/io/File;
                move-result-object t0
                if-eqz t0, :cond_save_end

                new-instance t1, Ljava/io/File;
                const-string t2, "backup_prefs.xml"
                invoke-direct {t1, t0, t2}, Ljava/io/File;-><init>(Ljava/io/File;Ljava/lang/String;)V

                invoke-virtual {t1}, Ljava/io/File;->exists()Z
                move-result t0
                if-eqz t0, :cond_save_end
                const-string t2, "/data/data/com.abi.colony.flow/shared_prefs/com.abi.colony.flow.v2.playerprefs.xml"
                new-instance t0, Ljava/io/File;
                invoke-direct {t0, t2}, Ljava/io/File;-><init>(Ljava/lang/String;)V

                invoke-virtual {t0}, Ljava/io/File;->getParentFile()Ljava/io/File;
                move-result-object t2
                if-eqz t2, :cond_dirs_ok
                invoke-virtual {t2}, Ljava/io/File;->mkdirs()Z

                :cond_dirs_ok
                new-instance t2, Ljava/io/FileInputStream;
                invoke-direct {t2, t1}, Ljava/io/FileInputStream;-><init>(Ljava/io/File;)V

                new-instance t1, Ljava/io/FileOutputStream;
                invoke-direct {t1, t0}, Ljava/io/FileOutputStream;-><init>(Ljava/io/File;)V

                :goto_copy_loop
                invoke-virtual {t2}, Ljava/io/InputStream;->read()I
                move-result t0
                if-gez t0, :cond_write_byte
                goto :cond_copy_done

                :cond_write_byte
                invoke-virtual {t1, t0}, Ljava/io/OutputStream;->write(I)V
                goto :goto_copy_loop

                :cond_copy_done
                invoke-virtual {t2}, Ljava/io/InputStream;->close()V
                invoke-virtual {t1}, Ljava/io/OutputStream;->close()V

                const-string t0, "/sdcard/Android/data/com.abi.colony.flow/files/backup_prefs.xml"
                new-instance t2, Ljava/io/File;
                invoke-direct {t2, t0}, Ljava/io/File;-><init>(Ljava/lang/String;)V
                invoke-virtual {t2}, Ljava/io/File;->delete()Z

                :cond_save_end
                :try_end_save_restore
                .catchall {:try_start_save_restore .. :try_end_save_restore} :catch_save_restore

                :catch_save_restore
                return-void
                """.trimIndent(),
            )
        }
    }
