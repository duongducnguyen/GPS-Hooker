package com.duongducnguyen.gpshooker.hooks

import android.location.Location
import android.util.Log
import de.robv.android.xposed.XC_MethodHook
import de.robv.android.xposed.XposedBridge
import de.robv.android.xposed.XposedHelpers
import de.robv.android.xposed.callbacks.XC_LoadPackage
import java.lang.reflect.InvocationHandler


class LocationHook(private val lpparam: XC_LoadPackage.LoadPackageParam)
{
    companion object
    {
        private const val TAG = "research"

        // Tọa độ Hà Nội
        private const val FAKE_LATITUDE = 21.028532
        private const val FAKE_LONGITUDE = 105.854222
        private const val FAKE_ACCURACY = 10f
    }

    init
    {
        hookGetAccounts()
    }

    private fun hookGetAccounts()
    {
        try
        {

            val locationClass = XposedHelpers.findClass(
                "android.location.Location",
                lpparam.classLoader
            )

            // Hook getLatitude() - Trả về vĩ độ giả
            XposedHelpers.findAndHookMethod(
                locationClass,
                "getLatitude",
                object : XC_MethodHook() {
                    override fun afterHookedMethod(param: MethodHookParam) {
                        param.result = FAKE_LATITUDE
                        Log.d(TAG, "[LocationHook] getLatitude() -> $FAKE_LATITUDE")
                    }
                }
            )

            // Hook getLongitude() - Trả về kinh độ giả
            XposedHelpers.findAndHookMethod(
                locationClass,
                "getLongitude",
                object : XC_MethodHook() {
                    override fun afterHookedMethod(param: MethodHookParam) {
                        param.result = FAKE_LONGITUDE
                        Log.d(TAG, "[LocationHook] getLongitude() -> $FAKE_LONGITUDE")
                    }
                }
            )

            // Hook getAccuracy() - Trả về sai số giả
            XposedHelpers.findAndHookMethod(
                locationClass,
                "getAccuracy",
                object : XC_MethodHook() {
                    override fun afterHookedMethod(param: MethodHookParam) {
                        param.result = FAKE_ACCURACY
                        Log.d(TAG, "[LocationHook] getAccuracy() -> $FAKE_ACCURACY")
                    }
                }
            )

        } catch (t: Throwable) {
           Log.d("research","[ERROR] [hookGetAccounts] Error: " + t.message)
        }
    }


}
