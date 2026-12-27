package com.ss.android.ugc.aweme.common.adapter;

import X.0NVs;
import X.0hXP;
import X.0kRb;
import X.0mS9;
import Y.AObjectS768S0100000_16;
import androidx.recyclerview.widget.AsyncDifferConfig;
import androidx.recyclerview.widget.AsyncListDiffer;
import androidx.recyclerview.widget.ListUpdateCallback;
import com.bytedance.common.utility.collection.CollectionUtils;
import com.bytedance.covode.number.Covode;
import com.ss.android.ugc.aweme.thread.ThreadPoolHelper;
import com.ss.ugc.android.cachalot.common.container.core.FeedAdapter;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import kotlin.jvm.functions.Function2;

/* loaded from: D:\AndroidDev\work\douyin\dex\classes42.dex */
public abstract class BaseAdapter<T> extends 0kRb {
    public static final /* synthetic */ int x = 0;
    public List<T> mItems;
    public int v;
    public AsyncListDiffer<T> w;

    public List<T> getData() {
        return this.mItems;
    }

    public BaseAdapter() {
        this(false);
    }

    static {
        Covode.recordClassIndex(718293);
    }

    public void clearData() {
        List<T> list = this.mItems;
        if (list != null) {
            list.clear();
            notifyDataSetChanged();
        }
        this.w = null;
    }

    public int getBasicItemCount() {
        List<T> list = this.mItems;
        if (list == null) {
            return 0;
        }
        return list.size();
    }

    public void LLLLLIL(List<T> list) {
        this.mItems = list;
    }

    public void setData(List<T> list) {
        this.mItems = list;
        notifyDataSetChanged();
    }

    public BaseAdapter(boolean z) {
        if (z && !hasObservers()) {
            setHasStableIds(true);
        }
        registerAdapterDataObserver(new 0hXP(this));
    }

    public void LLLLLJIL(List<T> list) {
        this.mItems = list;
        int itemCount = getItemCount() - this.v;
        if (itemCount < 0) {
            notifyDataSetChanged();
        } else {
            notifyItemRangeInserted(0, itemCount);
        }
    }

    public void addData(List<T> list) {
        if (CollectionUtils.isEmpty(list)) {
            return;
        }
        if (this.mItems == null) {
            this.mItems = new ArrayList();
        }
        this.mItems.addAll(list);
        notifyDataSetChanged();
    }

    public final void onShowFooterChanged(boolean z) {
        if (z) {
            notifyItemInserted(getItemCount() - 1);
        } else {
            notifyItemRemoved(getItemCount());
        }
        this.v = getItemCount();
    }

    public void LLLLLJLJLL(List<T> list) {
        this.mItems = list;
        int itemCount = getItemCount() - this.v;
        if (itemCount < 0) {
            notifyDataSetChanged();
        } else if (isShowFooter()) {
            notifyItemRangeInserted(this.v - 1, itemCount);
            notifyItemChanged(getItemCount() - 1);
        } else {
            notifyItemRangeInserted(this.v, itemCount);
        }
    }

    public final void LLLLL(int i, Object obj) {
        if (this.mItems == null) {
            this.mItems = new ArrayList();
        }
        this.mItems.add(i, obj);
        notifyItemInserted(i);
    }

    public void LLLLLILLIL(List<T> list, Function2<T, T, Boolean> function2) {
        if (this.w == null) {
            Objects.requireNonNull(function2);
            AsyncDifferConfig.Builder builder = new AsyncDifferConfig.Builder(new 0NVs(new AObjectS768S0100000_16(function2, 0)));
            builder.setBackgroundThreadExecutor(ThreadPoolHelper.getIOExecutor());
            this.w = new AsyncListDiffer<>((ListUpdateCallback) new 0mS9((FeedAdapter) this), (AsyncDifferConfig) builder.build());
        }
        this.w.submitList(list);
        this.mItems = list;
    }
}
