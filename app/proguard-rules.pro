# ============================================================================
# KOTLIN & COROUTINES
# ============================================================================
-keepnames class kotlinx.coroutines.internal.MainDispatcherFactory {}
-keepnames class kotlinx.coroutines.CoroutineExceptionHandler {}
-keep class kotlinx.coroutines.internal.** { *; }
-keep class kotlinx.coroutines.android.** { *; }

# ============================================================================
# FIREBASE
# ============================================================================
-keep class com.google.firebase.analytics.** { *; }
-keep class com.google.firebase.crashlytics.** { *; }
-keep class com.google.android.gms.common.** { *; }
-keep class com.google.android.gms.tasks.** { *; }
-dontwarn com.google.firebase.**
-dontwarn com.google.android.gms.**

# ============================================================================
# HILT DEPENDENCY INJECTION
# ============================================================================
-keep class dagger.hilt.** { *; }
-keep class * extends dagger.hilt.android.lifecycle.HiltViewModel
-keep @dagger.hilt.android.HiltAndroidApp class *
-keep @dagger.hilt.android.AndroidEntryPoint class *

# ============================================================================
# ROOM DATABASE - CRITICAL: Keep all Room classes and annotations
# ============================================================================
-keep class androidx.room.** { *; }
-keep @androidx.room.Entity class * { *; }
-keep @androidx.room.Dao class * { *; }
-keep @androidx.room.Database class * { *; }
-keepclassmembers class * {
    @androidx.room.* <methods>;
    @androidx.room.* <fields>;
}

# ============================================================================
# GSON - CRITICAL: Keep all Gson classes and reflection support
# ============================================================================
-keep class com.google.gson.** { *; }
-keep class sun.misc.Unsafe { *; }
-keepattributes Signature
-keepattributes EnclosingMethod
-keepattributes InnerClasses
-keepattributes SourceFile
-keepattributes LineNumberTable
-dontwarn sun.misc.**

# Keep Gson's internal classes
-keep class com.google.gson.internal.** { *; }
-keep class com.google.gson.stream.** { *; }
-keep class com.google.gson.reflect.** { *; }

# Keep TypeToken for generic type handling
-keep class com.google.gson.reflect.TypeToken { *; }
-keep class com.google.gson.reflect.TypeToken$* { *; }

# Keep all classes that might be deserialized by Gson
-keepclassmembers class * {
    @com.google.gson.annotations.SerializedName <fields>;
}

# Keep Gson's internal reflection classes
-keepclassmembers class com.google.gson.internal.** {
    <fields>;
    <init>(...);
    public <methods>;
}

# ============================================================================
# JSON DATA CLASSES - CRITICAL: Keep all data classes used for JSON parsing
# ============================================================================
# Keep all classes in QuizRepository (including inner data classes)
-keep class com.nishaantech.mathwiz.data.QuizRepository { *; }

# CRITICAL: Keep ALL data classes with their original names
# These are the data classes (SubjectJson, ChapterJson, LevelJson, SetJson, QuestionJson)
# that Gson needs to deserialize JSON. Use -keep (not -keepnames) to prevent renaming.
-keep class com.nishaantech.mathwiz.data.SubjectJson { *; }
-keep class com.nishaantech.mathwiz.data.ChapterJson { *; }
-keep class com.nishaantech.mathwiz.data.LevelJson { *; }
-keep class com.nishaantech.mathwiz.data.SetJson { *; }
-keep class com.nishaantech.mathwiz.data.QuestionJson { *; }

# Also keep all members of these classes
-keepclassmembers class com.nishaantech.mathwiz.data.SubjectJson {
    <fields>;
    <init>(...);
    public <methods>;
}
-keepclassmembers class com.nishaantech.mathwiz.data.ChapterJson {
    <fields>;
    <init>(...);
    public <methods>;
}
-keepclassmembers class com.nishaantech.mathwiz.data.LevelJson {
    <fields>;
    <init>(...);
    public <methods>;
}
-keepclassmembers class com.nishaantech.mathwiz.data.SetJson {
    <fields>;
    <init>(...);
    public <methods>;
}
-keepclassmembers class com.nishaantech.mathwiz.data.QuestionJson {
    <fields>;
    <init>(...);
    public <methods>;
}

# Keep all model classes completely
-keep class com.nishaantech.mathwiz.data.model.** { *; }
-keepclassmembers class com.nishaantech.mathwiz.data.model.** {
    <fields>;
    <init>(...);
    public <methods>;
}

# ============================================================================
# MODEL CLASSES - Keep all model classes completely
# ============================================================================
-keep class com.nishaantech.mathwiz.data.model.** { *; }
-keep class com.nishaantech.mathwiz.data.db.** { *; }

# Keep all fields and methods in model classes
-keepclassmembers class com.nishaantech.mathwiz.data.model.** {
    <fields>;
    <init>(...);
    public <methods>;
}

-keepclassmembers class com.nishaantech.mathwiz.data.db.** {
    <fields>;
    <init>(...);
    public <methods>;
}

# ============================================================================
# OKHTTP & OKIO
# ============================================================================
-keep class okhttp3.** { *; }
-keep interface okhttp3.** { *; }
-keep class okio.** { *; }
-dontwarn okhttp3.**
-dontwarn okio.**

# ============================================================================
# DATASTORE
# ============================================================================
-keep class androidx.datastore.** { *; }

# ============================================================================
# SECURITY: Preserve line numbers for crash reporting
# ============================================================================
-keepattributes SourceFile,LineNumberTable
-renamesourcefileattribute SourceFile

# ============================================================================
# SECURITY: Keep exception handling
# ============================================================================
-keepattributes Exceptions

# ============================================================================
# SECURITY: Keep annotations
# ============================================================================
-keepattributes *Annotation*,InnerClasses

# ============================================================================
# COMPATIBILITY: Keep native methods
# ============================================================================
-keepclasseswithmembernames class * {
    native <methods>;
}

# ============================================================================
# COMPATIBILITY: Keep view constructors for inflation
# ============================================================================
-keepclasseswithmembers class * {
    public <init>(android.content.Context, android.util.AttributeSet);
}

# ============================================================================
# LOGGING: Remove logging in release builds for performance
# ============================================================================
-assumenosideeffects class android.util.Log {
    public static *** d(...);
    public static *** v(...);
    public static *** i(...);
}
