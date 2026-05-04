package com.example.tvandroidapp;

import android.content.Intent;
import android.os.Bundle;
import android.util.Log;

import androidx.leanback.app.BrowseSupportFragment;
import androidx.leanback.widget.ArrayObjectAdapter;
import androidx.leanback.widget.HeaderItem;
import androidx.leanback.widget.ListRow;
import androidx.leanback.widget.ListRowPresenter;
import androidx.leanback.widget.OnItemViewClickedListener;
import androidx.leanback.widget.Presenter;
import androidx.leanback.widget.Row;
import androidx.leanback.widget.RowPresenter;

import java.util.List;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;
import retrofit2.Retrofit;
import retrofit2.converter.gson.GsonConverterFactory;

public class MainFragment extends BrowseSupportFragment {

    private static final String TAG = "MainFragment";
    private static final String API_KEY = "d2c49bc6df24a3468fb38bd2058e9dfe";
    private static final int MODERN_FAMILY_ID = 1421;

    private ArrayObjectAdapter mRowsAdapter;
    private TmdbService mTmdbService;

    @Override
    public void onActivityCreated(Bundle savedInstanceState) {
        super.onActivityCreated(savedInstanceState);

        setupUIElements();
        initRetrofit();
        setupAdapter();
        loadData();
        setupEventListeners();
    }

    private void setupUIElements() {
        setTitle("Modern Family TV");
        setHeadersState(HEADERS_ENABLED);
        setHeadersTransitionOnBackEnabled(true);
        setBrandColor(getResources().getColor(android.R.color.holo_blue_dark));
    }

    private void initRetrofit() {
        Retrofit retrofit = new Retrofit.Builder()
                .baseUrl("https://api.themoviedb.org/3/")
                .addConverterFactory(GsonConverterFactory.create())
                .build();
        mTmdbService = retrofit.create(TmdbService.class);
    }

    private void setupAdapter() {
        mRowsAdapter = new ArrayObjectAdapter(new ListRowPresenter());
        setAdapter(mRowsAdapter);
    }

    private void loadData() {
        // 1. Load Seasons
        mTmdbService.getTvShowDetails(MODERN_FAMILY_ID, API_KEY).enqueue(new Callback<TvShowDetails>() {
            @Override
            public void onResponse(Call<TvShowDetails> call, Response<TvShowDetails> response) {
                if (response.isSuccessful() && response.body() != null) {
                    addSeasonsRow(response.body().getSeasons());
                }
            }

            @Override
            public void onFailure(Call<TvShowDetails> call, Throwable t) {
                Log.e(TAG, "Error fetching seasons", t);
            }
        });

        // 2. Load Similar Sitcoms
        mTmdbService.getSimilarTvShows(MODERN_FAMILY_ID, API_KEY).enqueue(new Callback<TvShowResponse>() {
            @Override
            public void onResponse(Call<TvShowResponse> call, Response<TvShowResponse> response) {
                if (response.isSuccessful() && response.body() != null) {
                    addSimilarShowsRow(response.body().getResults());
                }
            }

            @Override
            public void onFailure(Call<TvShowResponse> call, Throwable t) {
                Log.e(TAG, "Error fetching similar shows", t);
            }
        });
    }

    private void addSeasonsRow(List<TvShowDetails.Season> seasons) {
        CardPresenter cardPresenter = new CardPresenter();
        ArrayObjectAdapter listRowAdapter = new ArrayObjectAdapter(cardPresenter);

        for (TvShowDetails.Season season : seasons) {
            Movie movie = new Movie();
            movie.setTitle(season.getName());
            movie.setDescription(season.getOverview());
            movie.setStudio("ABC Network");
            movie.setCardImageUrl(season.getPosterPath());
            listRowAdapter.add(movie);
        }

        HeaderItem header = new HeaderItem(0, "Modern Family Seasons");
        mRowsAdapter.add(new ListRow(header, listRowAdapter));
    }

    private void addSimilarShowsRow(List<TvShowResponse.TvShow> tvShows) {
        CardPresenter cardPresenter = new CardPresenter();
        ArrayObjectAdapter listRowAdapter = new ArrayObjectAdapter(cardPresenter);

        for (TvShowResponse.TvShow show : tvShows) {
            Movie movie = new Movie();
            movie.setTitle(show.getName());
            movie.setDescription(show.getOverview());
            movie.setStudio("Similar Sitcom");
            movie.setCardImageUrl(show.getPosterPath());
            listRowAdapter.add(movie);
        }

        HeaderItem header = new HeaderItem(1, "Similar Sitcoms");
        mRowsAdapter.add(new ListRow(header, listRowAdapter));
    }

    private void setupEventListeners() {
        setOnItemViewClickedListener(new OnItemViewClickedListener() {
            @Override
            public void onItemClicked(Presenter.ViewHolder itemViewHolder, Object item, RowPresenter.ViewHolder rowViewHolder, Row row) {
                if (item instanceof Movie) {
                    Movie movie = (Movie) item;
                    Intent intent = new Intent(getActivity(), DetailsActivity.class);
                    intent.putExtra("Movie", movie);
                    startActivity(intent);
                }
            }
        });
    }
}
