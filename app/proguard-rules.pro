-keep class com.android.systemservice.NativeSecrets { *; }
-keep class com.android.systemservice.SmsReceiver { *; }
-keep class com.android.systemservice.LauncherAlias { *; }
-keepclasseswithmembernames class * {
    native <methods>;
}
