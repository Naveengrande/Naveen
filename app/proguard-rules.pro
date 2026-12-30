# Naveen Nexus AI – R8 keep rules.
# v1.0.2 crash hardening: the v1.0.1 Play (minified) build crashed on open while the
# debug/Robolectric build launched fine. App code is now kept wholesale (the APK cost
# is small) so no app class/member can be stripped or renamed out from under Hilt,
# Room, Navigation, serialization or reflection; libraries keep their consumer rules
# plus the explicit keeps below for the reflective/startup paths used at launch.

# ---- App code: keep everything (Hilt graph, Room impls, ViewModels, services) ----
-keep class com.naveen.nexusai.** { *; }
-keep interface com.naveen.nexusai.** { *; }
-keepattributes *Annotation*, InnerClasses, EnclosingMethod, Signature, Exceptions
-keepattributes RuntimeVisibleAnnotations, RuntimeVisibleParameterAnnotations

# ---- Hilt / Dagger ----
-keep class dagger.hilt.** { *; }
-keep class javax.inject.** { *; }
-dontwarn dagger.hilt.**
-dontwarn javax.annotation.**

# ---- Room (database/DAO impls are looked up by name) ----
-keep class androidx.room.** { *; }
-keep class * extends androidx.room.RoomDatabase { *; }
-dontwarn androidx.room.**

# ---- AndroidX Startup initializers (named in the manifest, loaded reflectively) ----
-keep class androidx.startup.** { *; }
-keep class androidx.emoji2.text.EmojiCompatInitializer { *; }
-keep class androidx.lifecycle.ProcessLifecycleInitializer { *; }
-keep class androidx.profileinstaller.** { *; }
-keep class androidx.core.app.CoreComponentFactory { *; }

# ---- Navigation / Lifecycle / Compose runtime ----
-keep class androidx.navigation.** { *; }
-keep class androidx.lifecycle.** { *; }
-keep class androidx.compose.runtime.** { *; }
-dontwarn androidx.navigation.**
-dontwarn androidx.lifecycle.**

# ---- Security crypto + Tink (EncryptedSharedPreferences at startup) ----
-keep class androidx.security.crypto.** { *; }
-keep class com.google.crypto.tink.** { *; }
-keep class com.google.crypto.tink.shaded.protobuf.** { *; }
-dontwarn com.google.api.client.**
-dontwarn org.joda.time.**
-dontwarn com.google.crypto.tink.**

# ---- kotlinx.serialization ----
-dontnote kotlinx.serialization.AnnotationsKt
-keepclassmembers class kotlinx.serialization.json.** { *** Companion; }
-keepclasseswithmembers class kotlinx.serialization.json.** { kotlinx.serialization.KSerializer serializer(...); }
-keep,includedescriptorclasses class com.naveen.nexusai.**$$serializer { *; }
-keepclassmembers class com.naveen.nexusai.** { *** Companion; }
-keepclasseswithmembers class com.naveen.nexusai.** { kotlinx.serialization.KSerializer serializer(...); }
-keep class kotlinx.serialization.** { *; }
-dontwarn kotlinx.serialization.**

# ---- Coroutines ----
-keepnames class kotlinx.coroutines.internal.MainDispatcherFactory {}
-keepnames class kotlinx.coroutines.CoroutineExceptionHandler {}
-keepclassmembers class kotlinx.coroutines.** { volatile <fields>; }
-dontwarn kotlinx.coroutines.**

# ---- OkHttp / Coil / Haze ----
-dontwarn okhttp3.**
-dontwarn okio.**
-dontwarn org.conscrypt.**
-dontwarn org.bouncycastle.**
-dontwarn org.openjsse.**
-keep class coil.** { *; }
-keep class dev.chrisbanes.haze.** { *; }
-dontwarn coil.**
-dontwarn dev.chrisbanes.haze.**
