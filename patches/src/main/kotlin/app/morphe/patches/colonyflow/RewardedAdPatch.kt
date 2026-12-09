package app.morphe.patches.colonyflow

import app.morphe.patches.colonyflow.Constants.COMPATIBILITY_COLONY_FLOW
import app.morphe.patcher.Fingerprint
import app.morphe.patcher.extensions.InstructionExtensions.addInstructions
import app.morphe.patcher.patch.patch
import app.morphe.patcher.util.returnEarly

private const val MAX_UNITY_AD_MANAGER = "Lcom/applovin/mediation/unity/MaxUnityAdManager;"

internal object IsRewardedAdReadyFingerprint : Fingerprint(
    definingClass = MAX_UNITY_AD_MANAGER,
    name = "isRewardedAdReady",
    returnType = "Z",
)

internal object ShowRewardedAdFingerprint : Fingerprint(
    definingClass = MAX_UNITY_AD_MANAGER,
    name = "showRewardedAd",
    parameters = listOf("Ljava/lang/String;", "Ljava/lang/String;", "Ljava/lang/String;"),
)

@Suppress("unused")
val rewardedAdPatch =
    patch(
        name = "Instant Rewarded Ads",
        description = "Bypasses rewarded video ads and immediately grants the reward.",
    ) {
        compatibleWith(COMPATIBILITY_COLONY_FLOW)

        execute {
            IsRewardedAdReadyFingerprint.method.returnEarly(true)

            ShowRewardedAdFingerprint.method.addInstructions(
                0,
                """
                new-instance t0, Lorg/json/JSONObject;
                invoke-direct {t0}, Lorg/json/JSONObject;-><init>()V
                const-string t1, "name"
                const-string t2, "OnRewardedAdDisplayedEvent"
                invoke-virtual {t0, t1, t2}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;
                const-string t1, "adUnitId"
                invoke-virtual {t0, t1, p1}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;
                invoke-static {t0}, Lcom/applovin/mediation/unity/MaxUnityAdManager;->forwardUnityEvent(Lorg/json/JSONObject;)V

                new-instance t0, Lorg/json/JSONObject;
                invoke-direct {t0}, Lorg/json/JSONObject;-><init>()V
                const-string t1, "name"
                const-string t2, "OnRewardedAdReceivedRewardEvent"
                invoke-virtual {t0, t1, t2}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;
                const-string t1, "adUnitId"
                invoke-virtual {t0, t1, p1}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;
                const-string t1, "rewardLabel"
                const-string t2, ""
                invoke-virtual {t0, t1, t2}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;
                const-string t1, "rewardAmount"
                const-string t2, "1"
                invoke-virtual {t0, t1, t2}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;
                invoke-static {t0}, Lcom/applovin/mediation/unity/MaxUnityAdManager;->forwardUnityEvent(Lorg/json/JSONObject;)V

                new-instance t0, Lorg/json/JSONObject;
                invoke-direct {t0}, Lorg/json/JSONObject;-><init>()V
                const-string t1, "name"
                const-string t2, "OnRewardedAdHiddenEvent"
                invoke-virtual {t0, t1, t2}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;
                const-string t1, "adUnitId"
                invoke-virtual {t0, t1, p1}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;
                invoke-static {t0}, Lcom/applovin/mediation/unity/MaxUnityAdManager;->forwardUnityEvent(Lorg/json/JSONObject;)V

                return-void
                """.trimIndent(),
            )
        }
    }
