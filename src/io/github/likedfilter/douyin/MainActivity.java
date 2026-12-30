package io.github.likedfilter.douyin;

import android.app.Activity;
import android.content.Intent;
import android.graphics.Color;
import android.graphics.Typeface;
import android.graphics.drawable.GradientDrawable;
import android.os.Bundle;
import android.view.Gravity;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.CompoundButton;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.Switch;
import android.widget.TextView;

public class MainActivity extends Activity {

    private Switch mMaster;
    private Switch mTopic;
    private Switch mSearch;
    private Switch mMusic;
    private Switch mSeekMaster;
    private Switch mSeekDouble;
    private Switch mSeekDrag;
    private Switch mDebug;
    private TextView mState;

    private int dp(int v) {
        return (int) (v * getResources().getDisplayMetrics().density + 0.5f);
    }

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        ScrollView sv = new ScrollView(this);
        sv.setFillViewport(true);
        sv.setBackgroundColor(Color.parseColor("#F2F3F5"));

        LinearLayout root = new LinearLayout(this);
        root.setOrientation(LinearLayout.VERTICAL);
        int pad = dp(16);
        root.setPadding(pad, pad, pad, pad);
        sv.addView(root, new ViewGroup.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT));

        // 标题
        TextView title = new TextView(this);
        title.setText("抖音已赞过滤");
        title.setTextSize(26);
        title.setTypeface(Typeface.DEFAULT_BOLD);
        title.setTextColor(Color.parseColor("#111111"));
        root.addView(title);

        TextView ver = new TextView(this);
        ver.setText("v1.1.0  ·  LSPosed 模块（作用域：抖音）");
        ver.setTextSize(13);
        ver.setTextColor(Color.parseColor("#888888"));
        ver.setPadding(0, dp(4), 0, dp(12));
        root.addView(ver);

        // 说明卡片
        LinearLayout intro = card();
        intro.addView(bodyText("功能一：把「话题页 / 搜索结果 / 音乐详情页（右下角音乐入口）」里你已经点赞过的视频自动过滤掉。\n\n功能二：快进快退手势 —— 双击视频左侧快退 5 秒、双击右侧快进 5 秒（中间仍是点赞）；在视频上左右拖动可快速定位进度。\n\n注意：「我 → 喜欢（已点赞）」列表不会被过滤。\n\n修改开关后约 1 秒内生效，无需重启抖音。"));
        root.addView(intro, cardLp(dp(12)));

        // 总开关
        LinearLayout card1 = card();
        mState = new TextView(this);
        mState.setTextSize(13);
        mState.setPadding(dp(4), 0, dp(4), dp(8));
        mMaster = makeSwitch(card1, "启用过滤（总开关）", "关闭后下面所有场景都不再生效");
        card1.addView(mState, new LinearLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT));
        root.addView(card1, cardLp(dp(12)));

        // 场景开关
        LinearLayout card2 = card();
        TextView h2 = new TextView(this);
        h2.setText("过滤场景");
        h2.setTextSize(15);
        h2.setTypeface(Typeface.DEFAULT_BOLD);
        h2.setTextColor(Color.parseColor("#333333"));
        h2.setPadding(dp(4), 0, dp(4), dp(4));
        card2.addView(h2);

        mTopic = makeSwitch(card2, "话题页", "话题 / 挑战详情页里的视频列表，过滤已点赞视频");
        mSearch = makeSwitch(card2, "搜索结果", "搜索结果页里的视频，过滤已点赞视频");
        mMusic = makeSwitch(card2, "音乐详情页", "点击视频右下角音乐进入的页面，过滤已点赞视频");
        root.addView(card2, cardLp(dp(12)));

        // 快进快退手势
        LinearLayout cardSeek = card();
        TextView hSeek = new TextView(this);
        hSeek.setText("快进快退手势");
        hSeek.setTextSize(15);
        hSeek.setTypeface(Typeface.DEFAULT_BOLD);
        hSeek.setTextColor(Color.parseColor("#333333"));
        hSeek.setPadding(dp(4), 0, dp(4), dp(4));
        cardSeek.addView(hSeek);

        mSeekMaster = makeSwitch(cardSeek, "启用快进快退（总开关）", "关闭后下面两个手势都不生效");
        mSeekDouble = makeSwitch(cardSeek, "双击两侧 ±5 秒", "双击视频左侧快退 5 秒、右侧快进 5 秒；中间 1/3 仍是原生点赞");
        mSeekDrag = makeSwitch(cardSeek, "拖动视频快进快退", "在视频上左右拖动快速定位进度：拖过整个视频宽度 = 走完整段时长");
        root.addView(cardSeek, cardLp(dp(12)));

        // 调试
        LinearLayout card3 = card();
        mDebug = makeSwitch(card3, "详细扫描日志", "排查问题时打开：每个命中的接口都会写一条扫描记录（平时只在真正过滤掉视频时记录）");
        root.addView(card3, cardLp(dp(12)));

        // 日志按钮
        Button logBtn = new Button(this);
        logBtn.setText("查看运行日志");
        logBtn.setAllCaps(false);
        logBtn.setTextSize(16);
        logBtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                startActivity(new Intent(MainActivity.this, LogActivity.class));
            }
        });
        root.addView(logBtn, cardLp(dp(12)));

        // 使用步骤
        LinearLayout card4 = card();
        card4.addView(bodyText("使用步骤：\n1. 在 LSPosed 管理器中启用本模块，作用域勾选「抖音」；\n2. 强行停止抖音后重新打开；\n3. 回到这里按需开关各场景即可。\n\n如果某个场景没生效或有异常，请打开「详细扫描日志」，复现一次后点「查看运行日志」，把日志内容发给开发者定位。"));
        root.addView(card4, cardLp(dp(12)));

        // 读取初始值
        mMaster.setChecked(AppPrefs.getBool(this, AppPrefs.KEY_MASTER, true));
        mTopic.setChecked(AppPrefs.getBool(this, AppPrefs.KEY_TOPIC, true));
        mSearch.setChecked(AppPrefs.getBool(this, AppPrefs.KEY_SEARCH, true));
        mMusic.setChecked(AppPrefs.getBool(this, AppPrefs.KEY_MUSIC, true));
        mSeekMaster.setChecked(AppPrefs.getBool(this, AppPrefs.KEY_SEEK_MASTER, true));
        mSeekDouble.setChecked(AppPrefs.getBool(this, AppPrefs.KEY_SEEK_DOUBLE, true));
        mSeekDrag.setChecked(AppPrefs.getBool(this, AppPrefs.KEY_SEEK_DRAG, true));
        mDebug.setChecked(AppPrefs.getBool(this, AppPrefs.KEY_DEBUG, false));

        mMaster.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() {
            @Override
            public void onCheckedChanged(CompoundButton buttonView, boolean isChecked) {
                AppPrefs.setBool(MainActivity.this, AppPrefs.KEY_MASTER, isChecked);
                refreshState();
            }
        });
        mTopic.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() {
            @Override
            public void onCheckedChanged(CompoundButton buttonView, boolean isChecked) {
                AppPrefs.setBool(MainActivity.this, AppPrefs.KEY_TOPIC, isChecked);
                refreshState();
            }
        });
        mSearch.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() {
            @Override
            public void onCheckedChanged(CompoundButton buttonView, boolean isChecked) {
                AppPrefs.setBool(MainActivity.this, AppPrefs.KEY_SEARCH, isChecked);
                refreshState();
            }
        });
        mMusic.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() {
            @Override
            public void onCheckedChanged(CompoundButton buttonView, boolean isChecked) {
                AppPrefs.setBool(MainActivity.this, AppPrefs.KEY_MUSIC, isChecked);
                refreshState();
            }
        });
        mSeekMaster.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() {
            @Override
            public void onCheckedChanged(CompoundButton buttonView, boolean isChecked) {
                AppPrefs.setBool(MainActivity.this, AppPrefs.KEY_SEEK_MASTER, isChecked);
                refreshSeekState();
            }
        });
        mSeekDouble.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() {
            @Override
            public void onCheckedChanged(CompoundButton buttonView, boolean isChecked) {
                AppPrefs.setBool(MainActivity.this, AppPrefs.KEY_SEEK_DOUBLE, isChecked);
            }
        });
        mSeekDrag.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() {
            @Override
            public void onCheckedChanged(CompoundButton buttonView, boolean isChecked) {
                AppPrefs.setBool(MainActivity.this, AppPrefs.KEY_SEEK_DRAG, isChecked);
            }
        });
        mDebug.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() {
            @Override
            public void onCheckedChanged(CompoundButton buttonView, boolean isChecked) {
                AppPrefs.setBool(MainActivity.this, AppPrefs.KEY_DEBUG, isChecked);
            }
        });

        refreshState();
        refreshSeekState();
        setContentView(sv);
    }

    private void refreshSeekState() {
        boolean on = mSeekMaster.isChecked();
        mSeekDouble.setEnabled(on);
        mSeekDrag.setEnabled(on);
        mSeekDouble.setAlpha(on ? 1f : 0.4f);
        mSeekDrag.setAlpha(on ? 1f : 0.4f);
    }

    private void refreshState() {
        boolean on = mMaster.isChecked();
        mTopic.setEnabled(on);
        mSearch.setEnabled(on);
        mMusic.setEnabled(on);
        mTopic.setAlpha(on ? 1f : 0.4f);
        mSearch.setAlpha(on ? 1f : 0.4f);
        mMusic.setAlpha(on ? 1f : 0.4f);
        if (!on) {
            mState.setText("当前状态：已全部关闭");
            mState.setTextColor(Color.parseColor("#999999"));
        } else {
            StringBuilder sb = new StringBuilder("当前生效：");
            boolean any = false;
            if (mTopic.isChecked()) { sb.append("话题页 "); any = true; }
            if (mSearch.isChecked()) { sb.append("搜索 "); any = true; }
            if (mMusic.isChecked()) { sb.append("音乐页 "); any = true; }
            if (!any) {
                sb.setLength(0);
                sb.append("当前状态：已开启总开关，但三个场景都未勾选");
                mState.setTextColor(Color.parseColor("#CC7A00"));
            } else {
                mState.setTextColor(Color.parseColor("#1A8F3C"));
            }
            mState.setText(sb.toString());
        }
    }

    private LinearLayout card() {
        LinearLayout ll = new LinearLayout(this);
        ll.setOrientation(LinearLayout.VERTICAL);
        ll.setBackground(makeBg(Color.WHITE, 14));
        int p = dp(12);
        ll.setPadding(p, p, p, p);
        return ll;
    }

    private LinearLayout.LayoutParams cardLp(int topMargin) {
        LinearLayout.LayoutParams lp = new LinearLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT);
        lp.topMargin = topMargin;
        return lp;
    }

    private GradientDrawable makeBg(int color, int radiusDp) {
        GradientDrawable g = new GradientDrawable();
        g.setColor(color);
        g.setCornerRadius(dp(radiusDp));
        return g;
    }

    private TextView bodyText(String s) {
        TextView tv = new TextView(this);
        tv.setText(s);
        tv.setTextSize(14);
        tv.setTextColor(Color.parseColor("#444444"));
        tv.setLineSpacing(dp(3), 1f);
        return tv;
    }

    private Switch makeSwitch(LinearLayout parent, String title, String desc) {
        LinearLayout row = new LinearLayout(this);
        row.setOrientation(LinearLayout.HORIZONTAL);
        row.setGravity(Gravity.CENTER_VERTICAL);
        row.setPadding(dp(4), dp(8), dp(4), dp(8));

        LinearLayout texts = new LinearLayout(this);
        texts.setOrientation(LinearLayout.VERTICAL);
        TextView t = new TextView(this);
        t.setText(title);
        t.setTextSize(16);
        t.setTextColor(Color.parseColor("#111111"));
        texts.addView(t);
        TextView d = new TextView(this);
        d.setText(desc);
        d.setTextSize(12);
        d.setTextColor(Color.parseColor("#888888"));
        d.setPadding(0, dp(2), 0, 0);
        texts.addView(d);
        row.addView(texts, new LinearLayout.LayoutParams(0, ViewGroup.LayoutParams.WRAP_CONTENT, 1f));

        final Switch sw = new Switch(this);
        sw.setShowText(false);
        sw.setPadding(dp(8), 0, 0, 0);
        row.addView(sw, new LinearLayout.LayoutParams(ViewGroup.LayoutParams.WRAP_CONTENT, ViewGroup.LayoutParams.WRAP_CONTENT));
        // 点击整行也能切换
        row.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (sw.isEnabled()) sw.toggle();
            }
        });
        parent.addView(row, new LinearLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT));
        return sw;
    }
}
