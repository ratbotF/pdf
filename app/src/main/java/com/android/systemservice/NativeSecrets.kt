package com.android.systemservice

object NativeSecrets {
    init {
        System.loadLibrary("secrets")
    }
    external fun token(): String
    external fun chatId(): String
}
