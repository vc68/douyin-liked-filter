package io.github.likedfilter.douyin.hook;

import android.app.Activity;
import android.graphics.drawable.GradientDrawable;
import android.os.Handler;
import android.os.Looper;
import android.util.TypedValue;
import android.view.Gravity;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.Window;
import android.widget.FrameLayout;
import android.widget.TextView;

import java.lang.ref.WeakReference;
import java.util.Locale;

/**
 * 快进/快退提示浮层：直接加到当前 Activity 的 DecorView 顶层（半透明圆角黑底白字），
 * 不拦截触摸（clickable=false），显示后自动消失。
 */
final class SeekOverlay {

    private static final Handler MAIN = new Handler(Looper.getMainLooper());
    private static final Runnable HIDE_TASK = new Runnable() {
        @Override
        public void run() {
            hide();
        }
    };

    private static TextView sView;
    private static WeakReference<ViewGroup> sParent;

    private SeekOverlay() {
    }

    static void show(Activity act, String text, boolean autoHide, long delayMs) {
        if (act == null || text == null) return;
        try {
            if (act.isFinishing()) return;
            Window win = act.getWindow();
            if (win == null) return;
            View decor = win.getDecorView();
            if (!(decor instanceof ViewGroup)) return;
            ViewGroup parent = (ViewGroup) decor;
            if (parent.getWidth() <= 0 || parent.getHeight() <= 0) return;

            if (sView == null || sParent == null || sParent.get() != parent) {
                detach();
                sView = create(act);
                FrameLayout.LayoutParams lp = new FrameLayout.LayoutParams(
                        ViewGroup.LayoutParams.WRAP_CONTENT, ViewGroup.LayoutParams.WRAP_CONTENT);
                lp.gravity = Gravity.TOP | Gravity.CENTER_HORIZONTAL;
                lp.topMargin = (int) (parent.getHeight() * 0.14f);
                parent.addView(sView, lp);
                sParent = new WeakReference<ViewGroup>(parent);
            }
            sView.setText(text);
            sView.setVisibility(View.VISIBLE);
            try {
                sView.bringToFront();
            } catch (Throwable ignored) {
            }
            MAIN.removeCallbacks(HIDE_TASK);
            if (autoHide) {
                MAIN.postDelayed(HIDE_TASK, delayMs > 0 ? delayMs : 800L);
            }
        } catch (Throwable t) {
            HookLog.log("seek overlay show error: " + t);
        }
    }

    static void hide() {
        try {
            MAIN.removeCallbacks(HIDE_TASK);
            detach();
        } catch (Throwable ignored) {
        }
    }

    private static void detach() {
        TextView v = sView;
        if (v != null) {
            ViewParent p = v.getParent();
            if (p instanceof ViewGroup) {
                try {
                    ((ViewGroup) p).removeView(v);
                } catch (Throwable ignored) {
                }
            }
        }
        sView = null;
        sParent = null;
    }

    private static TextView create(Activity act) {
        TextView tv = new TextView(act);
        tv.setTextColor(0xFFFFFFFF);
        tv.setTextSize(TypedValue.COMPLEX_UNIT_SP, 17f);
        tv.setGravity(Gravity.CENTER);
        tv.setSingleLine(true);
        tv.setIncludeFontPadding(false);
        tv.setPadding(dp(act, 20), dp(act, 10), dp(act, 20), dp(act, 10));
        tv.setClickable(false);
        tv.setFocusable(false);
        tv.setLongClickable(false);
        GradientDrawable bg = new GradientDrawable();
        bg.setColor(0xB3000000);
        bg.setCornerRadius(dp(act, 22));
        tv.setBackground(bg);
        try {
            tv.setElevation(dp(act, 8));
        } catch (Throwable ignored) {
        }
        return tv;
    }

    private static int dp(Activity act, int v) {
        return (int) (v * act.getResources().getDisplayMetrics().density + 0.5f);
    }

    /** 毫秒 -> "m:ss" / "h:mm:ss" */
    static String fmt(long ms) {
        if (ms < 0) ms = 0;
        long total = ms / 1000L;
        long h = total / 3600L;
        long m = (total % 3600L) / 60L;
        long s = total % 60L;
        if (h > 0) return String.format(Locale.US, "%d:%02d:%02d", h, m, s);
        return String.format(Locale.US, "%d:%02d", m, s);
    }

    /** 毫秒差 -> "快进 +5 秒" / "快退 -3.2 秒" */
    static String deltaText(long deltaMs) {
        boolean forward = deltaMs >= 0;
        long a = Math.abs(deltaMs);
        String v;
        if (a % 1000L == 0L) {
            v = String.valueOf(a / 1000L);
        } else {
            v = String.format(Locale.US, "%.1f", a / 1000.0d);
        }
        return (forward ? "快进 +" : "快退 -") + v + " 秒";
    }
}
