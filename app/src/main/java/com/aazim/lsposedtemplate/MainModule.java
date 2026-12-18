package com.aazim.lsposedtemplate;

import android.app.Application;
import android.util.Log;

import java.lang.reflect.Method;

import io.github.libxposed.api.XposedModule;
import io.github.libxposed.api.XposedModuleInterface;

/**
 * Clean libxposed API 101 entry point.
 *
 * The framework instantiates this class through
 * META-INF/xposed/java_init.list. Do not do initialization work in the
 * constructor; wait for onModuleLoaded().
 */
public class MainModule extends XposedModule {

    private static final String TAG = "LSPosedTemplate";

    @Override
    public void onModuleLoaded(XposedModuleInterface.ModuleLoadedParam param) {
        Log.i(TAG, "Module loaded in process: " + param.getProcessName()
                + " (systemServer=" + param.isSystemServer() + ")");
    }

    @Override
    public void onPackageReady(XposedModuleInterface.PackageReadyParam param) {
        if (!param.isFirstPackage()) {
            return;
        }

        String packageName = param.getPackageName();
        Log.i(TAG, "Package ready: " + packageName);

        // TODO: Restrict this to the package you own or are authorized
        // to test, for example:
        // if (!"com.example.yourapp".equals(packageName)) return;

        installSmokeTestHook(packageName);
    }

    /**
     * Smoke test only: logs Application.onCreate() in the scoped app and
     * then runs the original method unchanged. Replace this with your
     * own hook logic.
     */
    private void installSmokeTestHook(String packageName) {
        try {
            Method onCreate = Application.class.getDeclaredMethod("onCreate");
            hook(onCreate).intercept(chain -> {
                Log.i(TAG, "Application.onCreate() in " + packageName);
                return chain.proceed();
            });
        } catch (Throwable t) {
            Log.e(TAG, "Failed to install smoke-test hook", t);
        }
    }
}
