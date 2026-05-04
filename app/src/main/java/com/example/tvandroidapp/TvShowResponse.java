package com.example.tvandroidapp;

import com.google.gson.annotations.SerializedName;
import java.util.List;

public class TvShowResponse {
    @SerializedName("results")
    private List<TvShow> results;

    public List<TvShow> getResults() { return results; }

    public static class TvShow {
        @SerializedName("id")
        private int id;
        @SerializedName("name")
        private String name;
        @SerializedName("overview")
        private String overview;
        @SerializedName("poster_path")
        private String posterPath;
        @SerializedName("backdrop_path")
        private String backdropPath;

        public int getId() { return id; }
        public String getName() { return name; }
        public String getOverview() { return overview; }
        public String getPosterPath() { return "https://image.tmdb.org/t/p/w500" + posterPath; }
    }
}
