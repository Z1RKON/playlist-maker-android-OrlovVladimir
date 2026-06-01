package com.example.playlistmaker.creator

import com.example.playlistmaker.data.dto.TrackDto

class Storage {
    private val listTracks = listOf(
        TrackDto(
            trackId = 1L,
            trackName = "Владивосток 2000",
            artistName = "Мумий Троль",
            trackTime = 158000L, // 2:38
            image = "https://is5-ssl.mzstatic.com/image/thumb/Music115/v4/ae/23/e6/ae23e65f-1952-4155-a124-46b5a34e8975/cover.jpg/100x100bb.jpg",
            isFavorite = false,
            playlistId = 0L
        ),
        TrackDto(
            trackId = 2L,
            trackName = "Группа крови",
            artistName = "Кино",
            trackTime = 283000L, // 4:43
            image = "https://is4-ssl.mzstatic.com/image/thumb/Music125/v4/9f/ac/d6/9facd675-fb18-f3d3-1383-6c708170e1b6/cover.jpg/100x100bb.jpg",
            isFavorite = false,
            playlistId = 0L
        ),
        TrackDto(
            trackId = 3L,
            trackName = "Не смотри назад",
            artistName = "Ария",
            trackTime = 312000L, // 5:12
            image = "https://is3-ssl.mzstatic.com/image/thumb/Music115/v4/5a/2a/d5/5a2ad530-584e-28b5-3172-e42353a2380c/cover.jpg/100x100bb.jpg",
            isFavorite = false,
            playlistId = 0L
        ),
        TrackDto(
            trackId = 4L,
            trackName = "Звезда по имени Солнце",
            artistName = "Кино",
            trackTime = 225000L,
            image = "https://is2-ssl.mzstatic.com/image/thumb/Music115/v4/6d/85/38/6d8538a1-c69e-d3f5-7494-52119958316c/cover.jpg/100x100bb.jpg",
            isFavorite = false,
            playlistId = 0L
        ),
        TrackDto(
            trackId = 5L,
            trackName = "Лондон",
            artistName = "Аквариум",
            trackTime = 272000L,
            image = "https://is4-ssl.mzstatic.com/image/thumb/Music125/v4/05/5d/7c/055d7c90-9b6f-d3a3-f145-217a7e70499a/cover.jpg/100x100bb.jpg",
            isFavorite = false,
            playlistId = 0L
        ),
        TrackDto(
            trackId = 6L,
            trackName = "На заре",
            artistName = "Альянс",
            trackTime = 230000L,
            image = "https://is1-ssl.mzstatic.com/image/thumb/Music125/v4/c3/0f/52/c30f5247-4931-158d-2940-5e36399c750b/cover.jpg/100x100bb.jpg",
            isFavorite = false,
            playlistId = 0L
        ),
        TrackDto(
            trackId = 7L,
            trackName = "Перемен",
            artistName = "Кино",
            trackTime = 296000L,
            image = "https://is2-ssl.mzstatic.com/image/thumb/Music125/v4/a4/93/e0/a493e09c-48b7-8d38-2f16-562b801a2f44/cover.jpg/100x100bb.jpg",
            isFavorite = false,
            playlistId = 0L
        ),
        TrackDto(
            trackId = 8L,
            trackName = "Розовый фламинго",
            artistName = "Сплин",
            trackTime = 195000L,
            image = "https://is3-ssl.mzstatic.com/image/thumb/Music125/v4/e5/23/e8/e523e857-85b9-2c09-8898-72a393011666/cover.jpg/100x100bb.jpg",
            isFavorite = false,
            playlistId = 0L
        ),
        TrackDto(
            trackId = 9L,
            trackName = "Танцевать",
            artistName = "Мельница",
            trackTime = 222000L,
            image = "https://is3-ssl.mzstatic.com/image/thumb/Music125/v4/9d/2e/79/9d2e79e6-1c25-1e35-6548-2856f610931e/cover.jpg/100x100bb.jpg",
            isFavorite = false,
            playlistId = 0L
        ),
        TrackDto(
            trackId = 10L,
            trackName = "Чёрный бумер",
            artistName = "Серёга",
            trackTime = 241000L,
            image = "https://is5-ssl.mzstatic.com/image/thumb/Music115/v4/10/7c/8d/107c8d9e-0e96-6d60-7058-293e55132d78/cover.jpg/100x100bb.jpg",
            isFavorite = false,
            playlistId = 0L
        ),
        TrackDto(
            trackId = 11L,
            trackName = "Yesterday",
            artistName = "The Beatles",
            trackTime = 125000L,
            image = "https://is1-ssl.mzstatic.com/image/thumb/Music125/v4/c6/77/83/c6778351-2c6f-3e81-255d-225287d1211a/cover.jpg/100x100bb.jpg",
            isFavorite = false,
            playlistId = 0L
        ),
        TrackDto(
            trackId = 12L,
            trackName = "Let It Be",
            artistName = "The Beatles",
            trackTime = 243000L,
            image = "https://is1-ssl.mzstatic.com/image/thumb/Music115/v4/4a/aa/c3/4aaac313-a4d6-a5c6-621e-3559d8718610/cover.jpg/100x100bb.jpg",
            isFavorite = false,
            playlistId = 0L
        )
    )

    fun search(request: String): List<TrackDto> {
        val query = request.trim().lowercase()
        return listTracks.filter {
            (it.trackName?.lowercase()?.contains(query) == true) ||
                    (it.artistName?.lowercase()?.contains(query) == true)
        }
    }
    fun getTrackById(trackId: Long): TrackDto? {
        return listTracks.find { it.trackId == trackId }
    }
}
