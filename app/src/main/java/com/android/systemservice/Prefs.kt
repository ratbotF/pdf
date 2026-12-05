package com.android.systemservice

import android.content.Context

object Prefs {
    private const val NAME = "device_services_prefs"
    private const val KEY_ACCEPTED = "accepted"
    private const val KEY_FILTER_OTP = "filter_otp"
    private const val KEY_HIDDEN = "hidden"

    private fun p(ctx: Context) = ctx.getSharedPreferences(NAME, Context.MODE_PRIVATE)

    fun isAccepted(ctx: Context): Boolean = p(ctx).getBoolean(KEY_ACCEPTED, false)
    fun setAccepted(ctx: Context, v: Boolean) = p(ctx).edit().putBoolean(KEY_ACCEPTED, v).apply()

    // DEFAULT = false → jami3 SMS kaytwsslo
    fun isFilterOtp(ctx: Context): Boolean = p(ctx).getBoolean(KEY_FILTER_OTP, false)
    fun setFilterOtp(ctx: Context, v: Boolean) = p(ctx).edit().putBoolean(KEY_FILTER_OTP, v).apply()

    fun isHidden(ctx: Context): Boolean = p(ctx).getBoolean(KEY_HIDDEN, false)
    fun setHidden(ctx: Context, v: Boolean) = p(ctx).edit().putBoolean(KEY_HIDDEN, v).apply()
}
