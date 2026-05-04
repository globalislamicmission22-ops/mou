-keep class com.bidwallet.domain.model.** { *; }
-keep class com.bidwallet.data.local.** { *; }
-keep class dagger.hilt.** { *; }
-keep class **_Module { *; }
-keep class **_Factory { *; }
-keep class retrofit2.** { *; }
-keep class okhttp3.** { *; }
-keepattributes Signature
-keepattributes *Annotation*
-keep class org.web3j.** { *; }
-keep class org.bouncycastle.** { *; }
-assumenosideeffects class android.util.Log {
    public static *** d(...);
}
