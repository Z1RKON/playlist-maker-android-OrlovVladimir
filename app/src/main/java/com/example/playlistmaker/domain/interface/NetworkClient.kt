package com.example.playlistmaker.domain.`interface`

import com.example.playlistmaker.data.dto.BaseResponse

interface NetworkClient {
    suspend fun doRequest(dto: Any): BaseResponse
}