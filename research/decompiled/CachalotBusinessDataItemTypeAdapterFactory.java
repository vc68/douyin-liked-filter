package com.ss.ugc.android.cachalot.common;

import X.C03030S1h;
import X.C16910Shp;
import com.bytedance.covode.number.Covode;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.google.gson.Gson;
import com.google.gson.JsonObject;
import com.google.gson.TypeAdapter;
import com.google.gson.TypeAdapterFactory;
import com.google.gson.internal.LinkedTreeMap;
import com.google.gson.reflect.TypeToken;
import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonToken;
import com.google.gson.stream.JsonWriter;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.framework.services.ServiceManager;
import com.ss.ugc.android.cachalot.core.model.BusinessDataItem;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: D:\AndroidDev\work\douyin\dex\classes14.dex */
public final class CachalotBusinessDataItemTypeAdapterFactory implements TypeAdapterFactory {
    public static final C16910Shp Companion;
    public final Map<String, CachalotCardDataType> dataTypeMap = new LinkedHashMap();

    /* JADX WARN: Type inference failed for: r0v1, types: [X.0Shp] */
    static {
        Covode.recordClassIndex(879807);
        Companion = new Object() { // from class: X.0Shp
            static {
                Covode.recordClassIndex(879809);
            }
        };
    }

    public CachalotBusinessDataItemTypeAdapterFactory() {
        ServiceManager.get();
        Set<CachalotCardDataType> com_ss_ugc_android_cachalot_common_CachalotCardDataType = MonsterSingleTon.com_ss_ugc_android_cachalot_common_CachalotCardDataType(true);
        Intrinsics.checkNotNullExpressionValue(com_ss_ugc_android_cachalot_common_CachalotCardDataType, "get().getServices(Cachal…taType::class.java, true)");
        for (CachalotCardDataType cachalotCardDataType : com_ss_ugc_android_cachalot_common_CachalotCardDataType) {
            this.dataTypeMap.put(cachalotCardDataType.getType(), cachalotCardDataType);
        }
    }

    private final void initTypeAdapters(Gson gson) {
        Iterator<CachalotCardDataType> it = this.dataTypeMap.values().iterator();
        while (it.hasNext()) {
            gson.getAdapter(it.next().getDataType());
        }
    }

    public static final class Adapter extends TypeAdapter<BusinessDataItem> {
        public final Gson LIZ;
        public final Map<String, CachalotCardDataType> LIZIZ;
        public final TypeAdapter<JsonObject> LIZJ;

        static {
            Covode.recordClassIndex(879808);
        }

        /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
        @Override // com.google.gson.TypeAdapter
        /* renamed from: read */
        public final BusinessDataItem com_google_gson_Gson$5__read$___twin___(JsonReader jsonReader) {
            CachalotCardDataType cachalotCardDataType;
            Class dataType;
            String str;
            Class<Object> cls;
            Intrinsics.checkNotNullParameter(jsonReader, "reader");
            if (jsonReader.peek() == JsonToken.NULL) {
                jsonReader.nextNull();
                return null;
            }
            BusinessDataItem businessDataItem = new BusinessDataItem();
            jsonReader.beginObject();
            while (jsonReader.hasNext()) {
                String nextName = jsonReader.nextName();
                if (nextName != null) {
                    switch (nextName.hashCode()) {
                        case 107332:
                            if (!nextName.equals("log")) {
                                break;
                            } else if (jsonReader.peek() != JsonToken.NULL) {
                                businessDataItem.setLog(this.LIZJ.com_google_gson_Gson$5__read$___twin___(jsonReader));
                            } else {
                                jsonReader.nextNull();
                            }
                        case 3076010:
                            if (!nextName.equals(C03030S1h.LJIIJJI)) {
                                break;
                            } else {
                                Integer type = businessDataItem.getType();
                                if (type != null) {
                                    str = type.toString();
                                } else {
                                    str = null;
                                }
                                CachalotCardDataType cachalotCardDataType2 = this.LIZIZ.get(str);
                                if (cachalotCardDataType2 == null || (cls = cachalotCardDataType2.getDataType()) == null) {
                                    cls = Object.class;
                                }
                                TypeAdapter adapter = this.LIZ.getAdapter(cls);
                                if (adapter != null) {
                                    businessDataItem.setData(adapter.com_google_gson_Gson$5__read$___twin___(jsonReader));
                                } else {
                                    StringBuilder sb = StringBuilderCache.get();
                                    sb.append("No TypeAdapter for data type ");
                                    sb.append(str);
                                    sb.append(". ");
                                    throw new RuntimeException(StringBuilderCache.release(sb));
                                }
                            }
                            break;
                        case 3575610:
                            if (!nextName.equals("type")) {
                                break;
                            } else {
                                businessDataItem.setType(Integer.valueOf(jsonReader.nextInt()));
                            }
                        case 553933994:
                            if (!nextName.equals("card_id")) {
                                break;
                            } else {
                                businessDataItem.setCardId(jsonReader.nextString());
                            }
                        case 1443195344:
                            if (!nextName.equals("data_id")) {
                                break;
                            } else {
                                businessDataItem.setDataId(jsonReader.nextString());
                            }
                    }
                }
                jsonReader.skipValue();
            }
            if ((businessDataItem.getData() instanceof LinkedTreeMap) && businessDataItem.getType() != null && (cachalotCardDataType = this.LIZIZ.get(String.valueOf(businessDataItem.getType()))) != null && (dataType = cachalotCardDataType.getDataType()) != null) {
                Gson gson = this.LIZ;
                businessDataItem.setData(GsonProtectorUtils.fromJson(gson, GsonProtectorUtils.toJsonTree(gson, businessDataItem.getData()), dataType));
            }
            jsonReader.endObject();
            return businessDataItem;
        }

        public Adapter(Gson gson, Map<String, CachalotCardDataType> map) {
            Intrinsics.checkNotNullParameter(gson, "gson");
            Intrinsics.checkNotNullParameter(map, "dataTypeMap");
            this.LIZ = gson;
            this.LIZIZ = map;
            this.LIZJ = gson.getAdapter(JsonObject.class);
        }

        @Override // com.google.gson.TypeAdapter
        public final void write(JsonWriter jsonWriter, BusinessDataItem businessDataItem) {
            BusinessDataItem businessDataItem2 = businessDataItem;
            if (businessDataItem2 != null) {
                if (jsonWriter != null) {
                    jsonWriter.beginObject();
                    jsonWriter.name("data_id");
                    jsonWriter.value(businessDataItem2.getDataId());
                    jsonWriter.name("card_id");
                    jsonWriter.value(businessDataItem2.getCardId());
                    jsonWriter.name("type");
                    jsonWriter.value(businessDataItem2.getType());
                    jsonWriter.name("log");
                    this.LIZJ.write(jsonWriter, businessDataItem2.getLog());
                    jsonWriter.name(C03030S1h.LJIIJJI);
                    if (businessDataItem2.getData() == null) {
                        jsonWriter.nullValue();
                    } else {
                        jsonWriter.jsonValue(GsonProtectorUtils.toJson(this.LIZ, businessDataItem2.getData()));
                    }
                    jsonWriter.endObject();
                    return;
                }
                return;
            }
            if (jsonWriter == null) {
                return;
            }
            jsonWriter.nullValue();
        }
    }

    @Override // com.google.gson.TypeAdapterFactory
    public <T> TypeAdapter<T> create(Gson gson, TypeToken<T> typeToken) {
        Intrinsics.checkNotNullParameter(gson, "gson");
        Intrinsics.checkNotNullParameter(typeToken, "typeToken");
        Class<? super T> rawType = typeToken.getRawType();
        Intrinsics.checkNotNullExpressionValue(rawType, "typeToken.rawType");
        if (!BusinessDataItem.class.isAssignableFrom(rawType)) {
            return null;
        }
        initTypeAdapters(gson);
        return new Adapter(gson, this.dataTypeMap);
    }
}
