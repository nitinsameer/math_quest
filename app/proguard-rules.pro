# Add project specific ProGuard rules here.

# Kotlin Coroutines
-keepnames class kotlinx.coroutines.internal.MainDispatcherFactory {}
-keepnames class kotlinx.coroutines.CoroutineExceptionHandler {}

# Keep data/model classes
-keepclassmembers class com.nishaantech.englishquest.model.** { *; }
