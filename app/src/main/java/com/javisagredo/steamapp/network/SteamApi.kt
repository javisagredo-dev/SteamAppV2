package com.javisagredo.steamapp.network

import com.javisagredo.steamapp.model.SteamResponse
import retrofit2.Call
import retrofit2.http.GET
import retrofit2.http.Query

interface SteamApi {
    @GET("IPlayerService/GetOwnedGames/v0001/")
    fun getOwnedGames(
        @Query("key") apiKey: String,
        @Query("steamid") steamId: String,
        @Query("include_appinfo") includeAppInfo: Boolean = true,
        @Query("include_played_free_games") includeFree: Boolean = true,
        @Query("format") format: String = "json"
    ): Call<SteamResponse>
}