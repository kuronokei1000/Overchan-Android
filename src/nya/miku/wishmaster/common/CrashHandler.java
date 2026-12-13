/*
 * Overchan Android (Meta Imageboard Client)
 * Copyright (C) 2014-2016  miku-nyan <https://github.com/miku-nyan>
 *
 * This program is free software: you can redistribute it and/or modify
 * it under the terms of the GNU General Public License as published by
 * the Free Software Foundation, either version 3 of the License, or
 * (at your option) any later version.
 *
 * This program is distributed in the hope that it will be useful,
 * but WITHOUT ANY WARRANTY; without even the implied warranty of
 * MERCHANTABILITY or FITNESS FOR A PARTICULAR PURPOSE.  See the
 * GNU General Public License for more details.
 *
 * You should have received a copy of the GNU General Public License
 * along with this program.  If not, see <http://www.gnu.org/licenses/>.
 */

package nya.miku.wishmaster.common;

import java.io.File;
import java.io.FileWriter;
import java.io.PrintWriter;
import java.io.StringWriter;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;

import android.content.Context;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.widget.Toast;

/**
 * Р—Р°РјРµРЅР° ACRA Р±РµР· Р·Р°РІРёСЃРёРјРѕСЃС‚РµР№ РѕС‚ support/androidx-Р±РёР±Р»РёРѕС‚РµРє.
 * РџРёС€РµС‚ СЃС‚РµРєС‚СЂРµР№СЃ РІ С„Р°Р№Р» РІ РєСЌС€Рµ РїСЂРёР»РѕР¶РµРЅРёСЏ Рё РїРѕРєР°Р·С‹РІР°РµС‚ С‚РѕСЃС‚; РЅРµ РїС‹С‚Р°РµС‚СЃСЏ
 * РїРѕРєР°Р·Р°С‚СЊ РґРёР°Р»РѕРі РёР· РїР°РґР°СЋС‰РµРіРѕ РїРѕС‚РѕРєР° (СЌС‚Рѕ СЃР°РјР°СЏ С‡Р°СЃС‚Р°СЏ РїСЂРёС‡РёРЅР° РїР°РґРµРЅРёСЏ РїСЂРё СЃС‚Р°СЂС‚Рµ).
 */
public class CrashHandler implements Thread.UncaughtExceptionHandler {
    private static final String TAG = "CrashHandler";
    private static final String CRASH_FILE = "last_crash.txt";

    private static CrashHandler instance;
    private Thread.UncaughtExceptionHandler defaultHandler;
    private Context appContext;

    public static void install(Context context) {
        if (instance != null) return;
        instance = new CrashHandler();
        instance.appContext = context.getApplicationContext();
        instance.defaultHandler = Thread.getDefaultUncaughtExceptionHandler();
        Thread.setDefaultUncaughtExceptionHandler(instance);
    }

    @Override
    public void uncaughtException(final Thread thread, final Throwable ex) {
        try {
            final String report = buildReport(thread, ex);
            Logger.e(TAG, report);
            writeToFile(report);
            if (Looper.myLooper() == Looper.getMainLooper()) {
                showToast();
            } else {
                new Handler(Looper.getMainLooper()).post(new Runnable() {
                    @Override
                    public void run() {
                        showToast();
                    }
                });
            }
        } catch (Throwable t) {
            // РѕР±СЂР°Р±РѕС‚С‡РёРє РєСЂР°С€Р° СЃР°Рј РЅРµ РґРѕР»Р¶РµРЅ СЂРѕРЅСЏС‚СЊ РїСЂРёР»РѕР¶РµРЅРёРµ
        }
        if (defaultHandler != null) defaultHandler.uncaughtException(thread, ex);
    }

    private String buildReport(Thread thread, Throwable ex) {
        StringWriter sw = new StringWriter();
        PrintWriter pw = new PrintWriter(sw);
        ex.printStackTrace(pw);
        pw.flush();
        StringBuilder sb = new StringBuilder();
        sb.append("Time: ").append(new SimpleDateFormat("yyyy-MM-dd HH:mm:ss", Locale.US).format(new Date())).append('\n');
        sb.append("Device: ").append(Build.MANUFACTURER).append(' ').append(Build.MODEL).append('\n');
        sb.append("Android: ").append(Build.VERSION.RELEASE).append(" (API ").append(Build.VERSION.SDK_INT).append(")\n");
        sb.append("Thread: ").append(thread != null ? thread.getName() : "null").append('\n');
        sb.append(sw.toString());
        return sb.toString();
    }

    private void writeToFile(String report) {
        try {
            File dir = appContext.getExternalCacheDir();
            if (dir == null) dir = appContext.getCacheDir();
            if (dir == null) return;
            if (!dir.exists()) dir.mkdirs();
            FileWriter fw = new FileWriter(new File(dir, CRASH_FILE), false);
            fw.write(report);
            fw.close();
        } catch (Throwable t) {
            Logger.e(TAG, t);
        }
    }

    private void showToast() {
        try {
            Toast.makeText(appContext, "Overchan crashed, log: " + CRASH_FILE, Toast.LENGTH_LONG).show();
        } catch (Throwable t) {
            Logger.e(TAG, t);
        }
    }

    /** РџСѓС‚СЊ Рє С„Р°Р№Р»Сѓ РїРѕСЃР»РµРґРЅРµРіРѕ РєСЂР°С€Р° (РґР»СЏ РѕС‚Р»Р°РґРєРё). */
    public static File getCrashReportFile(Context context) {
        File dir = context.getExternalCacheDir();
        if (dir == null) dir = context.getCacheDir();
        return dir == null ? null : new File(dir, CRASH_FILE);
    }
}
