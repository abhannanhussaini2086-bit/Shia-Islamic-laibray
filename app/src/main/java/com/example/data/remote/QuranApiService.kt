package com.example.data.remote

import com.squareup.moshi.JsonClass
import com.squareup.moshi.Moshi
import com.squareup.moshi.kotlin.reflect.KotlinJsonAdapterFactory
import okhttp3.OkHttpClient
import okhttp3.ResponseBody
import retrofit2.Retrofit
import retrofit2.converter.moshi.MoshiConverterFactory
import retrofit2.http.GET
import retrofit2.http.Path
import retrofit2.http.Url
import java.util.concurrent.TimeUnit

@JsonClass(generateAdapter = true)
data class AlQuranMultiEditionResponse(
    val code: Int,
    val status: String,
    val data: List<AlQuranSurahEditionDto>
)

@JsonClass(generateAdapter = true)
data class AlQuranSurahEditionDto(
    val number: Int,
    val name: String,
    val englishName: String,
    val ayahs: List<AlQuranAyahDto>,
    val edition: AlQuranEditionMetaDto
)

@JsonClass(generateAdapter = true)
data class AlQuranEditionMetaDto(
    val identifier: String,
    val language: String,
    val name: String
)

@JsonClass(generateAdapter = true)
data class AlQuranAyahDto(
    val number: Int,
    val text: String,
    val numberInSurah: Int,
    val juz: Int
)

interface QuranApiService {
    @GET("v1/surah/{surahNumber}/editions/{editions}")
    suspend fun getSurahEditions(
        @Path("surahNumber") surahNumber: Int,
        @Path("editions") editions: String = "quran-uthmani,bn.bengali,en.sahih"
    ): AlQuranMultiEditionResponse

    @GET
    suspend fun fetchRemoteContentPack(@Url url: String): ResponseBody
}

object NetworkModule {
    val moshi: Moshi by lazy {
        Moshi.Builder()
            .addLast(KotlinJsonAdapterFactory())
            .build()
    }

    private val okHttpClient: OkHttpClient by lazy {
        OkHttpClient.Builder()
            .connectTimeout(20, TimeUnit.SECONDS)
            .readTimeout(30, TimeUnit.SECONDS)
            .build()
    }

    val quranApiService: QuranApiService by lazy {
        Retrofit.Builder()
            .baseUrl("https://api.alquran.cloud/")
            .client(okHttpClient)
            .addConverterFactory(MoshiConverterFactory.create(moshi))
            .build()
            .create(QuranApiService::class.java)
    }
}
