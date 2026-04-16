package com.deepseek.myapp.network

import com.deepseek.myapp.models.CloudinaryResponse
import retrofit2.http.Multipart
import retrofit2.http.POST
import retrofit2.http.Part
import okhttp3.MultipartBody
import okhttp3.RequestBody
import retrofit2.Response


interface Cloudinary{
    @Multipart
    @POST("v1_1/dzie9rtow/image/upload")
    suspend fun uploadImage(
        @Part file: MultipartBody.Part,
        @Part("upload_preset") uploadPreset: RequestBody
    ): Response<CloudinaryResponse>

}
