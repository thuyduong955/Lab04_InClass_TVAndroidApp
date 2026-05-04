package com.example.tvandroidapp;

import com.google.gson.annotations.SerializedName;
import java.util.List;

public class SeasonDetails {
    @SerializedName("episodes")
    private List<Episode> episodes;

    public List<Episode> getEpisodes() { return episodes; }

    public static class Episode {
        @SerializedName("id")
        private int id;
        @SerializedName("name")
        private String name;
        @SerializedName("overview")
        private String overview;
        @SerializedName("still_path")
        private String stillPath;
        @SerializedName("episode_number")
        private int episodeNumber;

        public String getName() { return name; }
        public String getOverview() { return overview; }
        public String getStillPath() { 
            return "https://image.tmdb.org/t/p/w500" + stillPath; 
        }
    }
}
