package com.jzhk.myfirstapplication.Utils;

import static android.content.Context.MODE_PRIVATE;

import android.content.Context;

public class SPUtils {
    private static final String SP_NAME = "login_data";

    // 存字符串
    public static void putString(Context context, String key, String value) {
        context.getSharedPreferences(SP_NAME, MODE_PRIVATE)
                .edit()
                .putString(key, value)
                .apply();
    }

    // 取字符串
    public static String getString(Context context, String key) {
        return context.getSharedPreferences(SP_NAME, MODE_PRIVATE)
                .getString(key, "");
    }

    // 存布尔
    public static void putBoolean(Context context, String key, boolean value) {
        context.getSharedPreferences(SP_NAME, MODE_PRIVATE)
                .edit()
                .putBoolean(key, value)
                .apply();
    }

    // 取布尔
    public static boolean getBoolean(Context context, String key) {
        return context.getSharedPreferences(SP_NAME, MODE_PRIVATE)
                .getBoolean(key, false);
    }
}