package com.example.pressureulcerapp03.api;
import android.util.Log;

import com.example.pressureulcerapp03.model.request.ArkRequest;
import com.example.pressureulcerapp03.model.request.Content;
import com.example.pressureulcerapp03.model.request.ImageUrlContent;
import com.example.pressureulcerapp03.model.request.TextContent;
import com.example.pressureulcerapp03.model.response.ArkResponse;
import com.google.gson.Gson;

import java.io.IOException;
import java.util.List;
import java.util.Map;
import java.util.concurrent.TimeUnit;

import okhttp3.OkHttpClient;
import okhttp3.logging.HttpLoggingInterceptor;
import retrofit2.Response;
import retrofit2.Retrofit;
import retrofit2.converter.gson.GsonConverterFactory;
import retrofit2.http.Body;
import retrofit2.http.POST;

public class DoubaoApiService {
    private final String apiKey;
    private final String baseUrl;
    private final DoubaoApiServiceInterface apiService;

    private DoubaoApiService(String apiKey, String baseUrl) {
        this.apiKey = apiKey;
        this.baseUrl = baseUrl;

        // 1. 日志拦截器（打印完整请求/响应）
        HttpLoggingInterceptor logging = new HttpLoggingInterceptor();
        logging.setLevel(HttpLoggingInterceptor.Level.BODY); // 必须设为 BODY 才能看到 JSON

        // 2. 构建 OkHttp 客户端
        OkHttpClient client = new OkHttpClient.Builder()
                .addInterceptor(logging) // 加日志
                .connectTimeout(60, TimeUnit.SECONDS)
                .readTimeout(60, TimeUnit.SECONDS)
                .writeTimeout(60, TimeUnit.SECONDS)
                .build();

        // 3. 构建 Retrofit
        Retrofit retrofit = new Retrofit.Builder()
                .baseUrl(baseUrl)
                .client(client) // 绑定带日志的 OkHttp
                .addConverterFactory(GsonConverterFactory.create())
                .build();
        apiService = retrofit.create(DoubaoApiServiceInterface.class);
    }



    // 核心方法：完全对齐官方 cURL 结构
    public ArkResponse analyzePressureSore(String imageUrl, String question) throws IOException {
        // 1. 图片内容：type=input_image，image_url=字符串
        Content imageContent = new Content("input_image", imageUrl);
        // 2. 文本内容：type=input_text，text=字符串
        Content textContent = new Content("input_text", question);
        // 3. content 数组
        List<Content> contentList = List.of(imageContent, textContent);
        // 4. input 数组里的单条 user 消息
        ArkRequest.InputItem inputItem = new ArkRequest.InputItem(DoubaoApiClient.ROLE_USER, contentList);
        // 5. 最终请求：model + input 数组
        ArkRequest request = new ArkRequest(DoubaoApiClient.MODEL_ID, List.of(inputItem));

        // 6. 发起请求
        String authHeader = "Bearer " + apiKey;
        retrofit2.Call<ArkResponse> call = apiService.createResponse(authHeader, request);
        Response<ArkResponse> response = call.execute();

        if (response.errorBody() != null) {
            Log.e("API_ERROR", "错误码: " + response.code() + " | 错误内容: " + response.errorBody().string());
        }
        if (response.body() != null) {
            Log.d("API_SUCCESS", "成功响应: " + new Gson().toJson(response.body()));
        }
        if (response.isSuccessful() && response.body() != null) {
            return response.body();
        } else {
            String errorBody = response.errorBody() != null ? response.errorBody().string() : "无";
            throw new IOException("请求失败: " + response.code() + " - " + errorBody);
        }
    }


    // --- Builder 模式 ---
    public static Builder builder() {
        return new Builder();
    }

    public static class Builder {
        private String apiKey;
        private String baseUrl = DoubaoApiClient.BASE_URL;

        public Builder apiKey(String apiKey) {
            this.apiKey = apiKey;
            return this;
        }

        public Builder baseUrl(String baseUrl) {
            this.baseUrl = baseUrl;
            return this;
        }

        public DoubaoApiService build() {
            return new DoubaoApiService(apiKey, baseUrl);
        }
    }
}
