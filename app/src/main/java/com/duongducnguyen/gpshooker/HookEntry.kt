package com.duongducnguyen.gpshooker

import android.util.Log
import de.robv.android.xposed.IXposedHookLoadPackage
import de.robv.android.xposed.IXposedHookZygoteInit
import de.robv.android.xposed.IXposedHookZygoteInit.StartupParam
import de.robv.android.xposed.callbacks.XC_LoadPackage.LoadPackageParam
import com.duongducnguyen.gpshooker.hooks.LocationHook

class HookEntry : IXposedHookLoadPackage, IXposedHookZygoteInit
{

    override fun handleLoadPackage(loadPkgParam: LoadPackageParam)
    {
        // Bỏ qua system apps để tránh conflict
        if (loadPkgParam.packageName.equals("android"))
            return

        // Khai báo các hooks ở đây
        LocationHook(loadPkgParam)
    }

    override fun initZygote(startupParam: StartupParam?)
    {
        // Module path để load resources nếu cần
    }

}