package com.example.anime_frontend;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.ProgressBar;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.anime_frontend.adapter.AdapterAnime;
import com.example.anime_frontend.model.Anime;

import java.util.ArrayList;
import java.util.List;

public class AnimesActivity extends AppCompatActivity {
    private RecyclerView recyclerView;
    private AdapterAnime adapterAnime;
    private List<Anime> animeList;
    private ProgressBar progressBar;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_animes);

        recyclerView = findViewById(R.id.recyclerViewAnimes);
        progressBar = findViewById(R.id.progressBar);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));
        animeList = new ArrayList<>();
        adapterAnime = new AdapterAnime(this, animeList);
        recyclerView.setAdapter(adapterAnime);

        loadAnimes();
    }

    private void loadAnimes() {
        progressBar.setVisibility(View.VISIBLE);
        // Llamada a la API para obtener animes
        progressBar.setVisibility(View.GONE);
    }
}