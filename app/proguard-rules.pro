# Add project specific ProGuard rules here.

# Kotlin Coroutines
-keepnames class kotlinx.coroutines.internal.MainDispatcherFactory {}
-keepnames class kotlinx.coroutines.CoroutineExceptionHandler {}

# Kotlinx Serialization
-keepattributes *Annotation*, InnerClasses
-dontnote kotlinx.serialization.AnnotationsKt
-keepclassmembers class kotlinx.serialization.json.** {
    *** Companion;
}
-keepclasseswithmembers class kotlinx.serialization.json.** {
    kotlinx.serialization.KSerializer serializer(...);
}
-keep,includedescriptorclasses class com.nishaantech.mathwiz.**$$serializer { *; }
-keepclassmembers class com.nishaantech.mathwiz.** {
    *** Companion;
}
-keepclasseswithmembers class com.nishaantech.mathwiz.** {
    kotlinx.serialization.KSerializer serializer(...);
}

# Keep data/model classes (correct path)
-keep class com.nishaantech.mathwiz.data.model.** { *; }
-keepclassmembers class com.nishaantech.mathwiz.data.model.** { *; }

# DataStore
-keep class androidx.datastore.*.** { *; }
