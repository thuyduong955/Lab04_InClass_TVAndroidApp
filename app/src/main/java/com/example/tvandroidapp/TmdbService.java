package com.example.tvandroidapp;

import retrofit2.Call;
import retrofit2.http.GET;
import retrofit2.http.Path;
import retrofit2.http.Query;

public interface TmdbService {
    @GET("tv/{tv_id}")
    Call<TvShowDetails> getTvShowDetails(
            @Path("tv_id") int tvId,
            @Query("api_key") String apiKey
    );

    @GET("tv/{tv_id}/similar")
    Call<TvShowResponse> getSimilarTvShows(
            @Path("tv_id") int tvId,
            @Query("api_key") String apiKey
    );

    @GET("tv/{tv_id}/season/{season_number}")
    Call<SeasonDetails> getSeasonDetails(
            @Path("tv_id") int tvId,
            @Path("season_number") int seasonNumber,
            @Query("api_key") String apiKey
    );
}
