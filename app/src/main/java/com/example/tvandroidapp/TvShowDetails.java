package com.example.tvandroidapp;

import com.google.gson.annotations.SerializedName;
import java.util.List;

public class TvShowDetails {
    @SerializedName("id")
    private int id;
    @SerializedName("name")
    private String name;
    @SerializedName("overview")
    private String overview;
    @SerializedName("seasons")
    private List<Season> seasons;

    public String getName() { return name; }
    public String getOverview() { return overview; }
    public List<Season> getSeasons() { return seasons; }

    public static class Season {
        @SerializedName("id")
        private int id;
        @SerializedName("name")
        private String name;
        @SerializedName("overview")
        private String overview;
        @SerializedName("poster_path")
        private String posterPath;
        @SerializedName("season_number")
        private int seasonNumber;

        public String getName() { return name; }
        public String getOverview() { return overview; }
        public String getPosterPath() { 
            return "https://image.tmdb.org/t/p/w500" + posterPath; 
        }
    }
}
