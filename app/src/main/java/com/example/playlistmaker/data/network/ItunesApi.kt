package com.example.playlistmaker.data.network

import com.example.playlistmaker.data.dto.TracksSearchResponse
import retrofit2.http.GET
import retrofit2.http.Query

interface ItunesApi {
    @GET("search")
    suspend fun search(
        @Query("term") term: String,
        @Query("entity") entity: String = "song"
    ): TracksSearchResponse

    @GET("lookup")
    suspend fun lookup(
        @Query("id") id: Long
    ): TracksSearchResponse
}
