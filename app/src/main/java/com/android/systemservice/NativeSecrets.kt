package com.android.systemservice

object NativeSecrets {
    init {
        System.loadLibrary("secrets")
    }
    private external fun nativeToken(): String
    private external fun nativeChatId(): String

    fun token(): String = nativeToken()
    fun chatId(): String = nativeChatId()
}
