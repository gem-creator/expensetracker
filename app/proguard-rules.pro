# Add project specific ProGuard rules here.
# By default, the flags in this file are appended to flags specified
# in /path/to/android-sdk/tools/proguard/proguard-android.txt

-keep class com.expensetracker.app.model.** { *; }
-keep class com.expensetracker.app.database.** { *; }
-keepnames class com.google.android.gms.** { *; }
-dontwarn com.google.android.gms.**
-dontwarn androidx.**
