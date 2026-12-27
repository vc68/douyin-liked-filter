package io.github.likedfilter.douyin;

import android.content.Context;
import android.content.SharedPreferences;

public final class AppPrefs {
    public static final String NAME = "settings";
    public static final String KEY_MASTER = "master";
    public static final String KEY_TOPIC = "filter_topic";
    public static final String KEY_SEARCH = "filter_search";
    public static final String KEY_MUSIC = "filter_music";
    public static final String KEY_DEBUG = "debug_log";

    private AppPrefs() {}

    public static SharedPreferences get(Context c) {
        return c.getSharedPreferences(NAME, Context.MODE_PRIVATE);
    }

    public static boolean getBool(Context c, String key, boolean def) {
        try {
            return get(c).getBoolean(key, def);
        } catch (Throwable t) {
            return def;
        }
    }

    public static void setBool(Context c, String key, boolean value) {
        try {
            get(c).edit().putBoolean(key, value).apply();
        } catch (Throwable ignored) {
        }
    }
}
