
package com.glass.telegram;

import android.graphics.Color;
import android.os.Bundle;
import android.view.Window;

import de.robv.android.xposed.IXposedHookLoadPackage;
import de.robv.android.xposed.XC_MethodHook;
import de.robv.android.xposed.XposedHelpers;
import de.robv.android.xposed.callbacks.XC_LoadPackage;

public class GlassModule implements IXposedHookLoadPackage {

    @Override
    public void handleLoadPackage(XC_LoadPackage.LoadPackageParam lpparam)
            throws Throwable {

        if (!lpparam.packageName.equals("org.telegram.messenger")) {
            return;
        }

        XposedHelpers.findAndHookMethod(
            "org.telegram.ui.LaunchActivity",
            lpparam.classLoader,
            "onCreate",
            Bundle.class,
            new XC_MethodHook() {
                @Override
                protected void afterHookedMethod(MethodHookParam param) {
                    Window window = ((android.app.Activity) param.thisObject).getWindow();

                    window.setStatusBarColor(Color.rgb(25, 35, 55));
                    window.setNavigationBarColor(Color.rgb(25, 35, 55));
                }
            }
        );
    }
}
