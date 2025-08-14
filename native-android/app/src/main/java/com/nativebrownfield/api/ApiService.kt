package com.nativebrownfield.api

import retrofit2.http.GET

interface ApiService {
    @GET("posts/1")
    suspend fun getDummyData(): DummyResponse
}

data class DummyResponse(
    val userId: Int,
    val id: Int,
    val title: String,
    val body: String
) 