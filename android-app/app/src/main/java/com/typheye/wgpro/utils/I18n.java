package com.typheye.wgpro.utils;

import android.content.Context;
import android.content.SharedPreferences;
import android.content.res.Configuration;
import android.content.res.Resources;

import androidx.annotation.NonNull;
import androidx.annotation.StringRes;
import androidx.appcompat.app.AppCompatDelegate;
import androidx.core.os.LocaleListCompat;
import androidx.preference.PreferenceManager;

import java.util.Locale;

/**
 * Centralized locale-aware string helper backed by standard Android string resources
 * (values/strings.xml for English, values-es/strings.xml for Spanish).
 * Works cleanly from Activities, Fragments, Services, and static utility classes,
 * and respects in-app language overrides set via AppCompatDelegate.setApplicationLocales.
 */
public final class I18n {
    private static final String PREF_APP_LANGUAGE = "app_language_override";
    private static volatile Context appContext;

    private I18n() {}

    public static void init(@NonNull Context context) {
        appContext = context.getApplicationContext();
        String saved = getSavedLanguageTag(appContext);
        applyLocaleTag(saved);
    }

    @NonNull
    public static String getSavedLanguageTag(@NonNull Context context) {
        SharedPreferences sp = PreferenceManager.getDefaultSharedPreferences(context);
        String tag = sp.getString(PREF_APP_LANGUAGE, "");
        return tag != null ? tag : "";
    }

    public static void setLanguage(@NonNull Context context, @NonNull String tag) {
        appContext = context.getApplicationContext();
        PreferenceManager.getDefaultSharedPreferences(appContext)
                .edit()
                .putString(PREF_APP_LANGUAGE, tag)
                .apply();
        applyLocaleTag(tag);
    }

    private static void applyLocaleTag(@NonNull String tag) {
        if (tag.isEmpty()) {
            AppCompatDelegate.setApplicationLocales(LocaleListCompat.getEmptyLocaleList());
        } else {
            AppCompatDelegate.setApplicationLocales(LocaleListCompat.forLanguageTags(tag));
        }
    }

    @NonNull
    private static Resources getLocalizedResources() {
        Context ctx = appContext;
        if (ctx == null) {
            throw new IllegalStateException("I18n.init(context) must be called in Application.onCreate()");
        }
        LocaleListCompat locales = AppCompatDelegate.getApplicationLocales();
        Locale target = (!locales.isEmpty()) ? locales.get(0) : null;
        if (target == null) {
            String saved = getSavedLanguageTag(ctx);
            if (!saved.isEmpty()) {
                target = Locale.forLanguageTag(saved);
            }
        }
        if (target == null) {
            return ctx.getResources();
        }
        Configuration config = new Configuration(ctx.getResources().getConfiguration());
        config.setLocale(target);
        return ctx.createConfigurationContext(config).getResources();
    }

    @NonNull
    public static String s(@StringRes int resId) {
        return getLocalizedResources().getString(resId);
    }

    @NonNull
    public static String s(@StringRes int resId, Object... args) {
        return getLocalizedResources().getString(resId, args);
    }
}
