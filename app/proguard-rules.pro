# Add project specific ProGuard rules here.
# You can control the set of applied configuration files using the
# proguardFiles setting in build.gradle.kts.
#
# For more details, see
#   developer.android.com/studio/build/shrink-code.html

# Keep Hilt
-keep class com.servicelynext.di.* { *; }
-keep @interface dagger.hilt.android.EntryPoint
-keep @interface dagger.hilt.android.internal.entrypoint.*
-keep @interface dagger.hilt.android.qualifier.Qualifier
-keep @interface javax.inject.Qualifier
-keep @interface javax.inject.Scope

# Keep R class
-keep class com.servicelynext.R { *; }
-keep class com.servicelynext.R$* { *; }

# Keep native methods
-keepclasseswithmembers class * {
    native <methods>;
}

# Keep names of classes and their methods that are referenced in AndroidManifest.xml
-keep class * extends android.app.Activity
-keep class * extends android.app.Service
-keep class * extends android.content.BroadcastReceiver
-keep class * extends android.content.ContentProvider

# Keep Compose
-keep class androidx.compose.** { *; }
