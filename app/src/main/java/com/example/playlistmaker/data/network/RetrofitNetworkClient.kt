package com.example.playlistmaker.data.network

import com.example.playlistmaker.data.dto.BaseResponse
import com.example.playlistmaker.data.dto.TrackDetailsRequest
import com.example.playlistmaker.data.dto.TracksSearchRequest
import com.example.playlistmaker.domain.`interface`.NetworkClient
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory

class RetrofitNetworkClient : NetworkClient {

    private val retrofit: Retrofit = Retrofit.Builder()
        .baseUrl("https://itunes.apple.com/")
        .addConverterFactory(GsonConverterFactory.create())
        .build()

    private val api: ItunesApi = retrofit.create(ItunesApi::class.java)

    override suspend fun doRequest(dto: Any): BaseResponse {
        return withContext(Dispatchers.IO) {
            try {
                when (dto) {
                    is TracksSearchRequest -> {
                        val response = api.search(term = dto.expression)
                        response.apply { resultCode = 200 }
                    }
                    is TrackDetailsRequest -> {
                        val response = api.lookup(id = dto.trackId)
                        response.apply { resultCode = 200 }
                    }
                    else -> {
                        BaseResponse().apply { resultCode = 400 }
                    }
                }
            } catch (e: Exception) {
                BaseResponse().apply { resultCode = 500 }
            }
        }
    }
}
