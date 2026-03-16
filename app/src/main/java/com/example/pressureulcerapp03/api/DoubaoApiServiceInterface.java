package com.example.pressureulcerapp03.api;
import com.example.pressureulcerapp03.model.request.ArkRequest;
import com.example.pressureulcerapp03.model.response.ArkResponse;

import retrofit2.Call;
import retrofit2.http.Body;
import retrofit2.http.Header;
import retrofit2.http.POST;

// 定义豆包大模型的API接口
public interface DoubaoApiServiceInterface {

    @POST("responses")
    Call<ArkResponse> createResponse(
            @Header("Authorization") String authorization,
            @Body ArkRequest request
    );
}