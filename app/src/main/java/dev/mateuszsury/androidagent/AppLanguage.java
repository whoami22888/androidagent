package dev.mateuszsury.androidagent;

import android.content.Context;
import android.content.res.Configuration;
import java.util.Locale;

/** An explicit UI language independent of the phone's system locale. */
final class AppLanguage {
    private static final String FILE = "app_language";
    private static final String KEY = "language";
    static final String ENGLISH = "en";
    static final String POLISH = "pl";
    private AppLanguage() {}

    static String normalize(String value) {
        return POLISH.equals(value) ? POLISH : ENGLISH;
    }

    static String get(Context context) {
        return normalize(context.getSharedPreferences(FILE, Context.MODE_PRIVATE).getString(KEY, ENGLISH));
    }

    static boolean set(Context context, String language) {
        String next = normalize(language);
        if (get(context).equals(next)) return false;
        return context.getSharedPreferences(FILE, Context.MODE_PRIVATE).edit().putString(KEY, next).commit();
    }

    static Context wrap(Context base) {
        Configuration configuration = new Configuration(base.getResources().getConfiguration());
        configuration.setLocale(Locale.forLanguageTag(get(base)));
        return base.createConfigurationContext(configuration);
    }

    static String text(Context context, int id) {
        return wrap(context).getString(id);
    }
}
