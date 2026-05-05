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

# CRITICAL: Keep Gson data classes for JSON deserialization
# These are used in QuizRepository to parse asset JSON files
-keep class com.nishaantech.mathwiz.data.SubjectJson { *; }
-keep class com.nishaantech.mathwiz.data.ChapterJson { *; }
-keep class com.nishaantech.mathwiz.data.LevelJson { *; }
-keep class com.nishaantech.mathwiz.data.SetJson { *; }
-keep class com.nishaantech.mathwiz.data.QuestionJson { *; }
-keepclassmembers class com.nishaantech.mathwiz.data.SubjectJson { *; }
-keepclassmembers class com.nishaantech.mathwiz.data.ChapterJson { *; }
-keepclassmembers class com.nishaantech.mathwiz.data.LevelJson { *; }
-keepclassmembers class com.nishaantech.mathwiz.data.SetJson { *; }
-keepclassmembers class com.nishaantech.mathwiz.data.QuestionJson { *; }

# Gson configuration
-keepattributes Signature
-keepattributes *Annotation*
-keep class sun.misc.Unsafe { *; }
-keep class com.google.gson.stream.** { *; }

# DataStore
-keep class androidx.datastore.*.** { *; }

# Firebase
-keepattributes SourceFile,LineNumberTable
-keep public class * extends java.lang.Exception
-keep class com.google.firebase.** { *; }
-dontwarn com.google.firebase.**

# OkHttp
-dontwarn okhttp3.**
-dontwarn okio.**
-keep class okhttp3.** { *; }
-keep interface okhttp3.** { *; }
