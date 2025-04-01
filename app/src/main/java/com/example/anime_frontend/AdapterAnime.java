package com.example.anime_frontend.adapter;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.anime_frontend.R;
import com.example.anime_frontend.model.Anime;
import com.squareup.picasso.Picasso;

import java.util.List;

public class AdapterAnime extends RecyclerView.Adapter<AdapterAnime.ViewHolder> {
    private Context context;
    private List<Anime> animeList;

    public AdapterAnime(Context context, List<Anime> animeList) {
        this.context = context;
        this.animeList = animeList;
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(context).inflate(R.layout.item_anime, parent, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        Anime anime = animeList.get(position);
        holder.textName.setText(anime.getName());
        Picasso.get().load(anime.getImage()).into(holder.imageView);
        holder.imageFavorite.setImageResource(anime.isFavorite() ? R.drawable.ic_heart_filled : R.drawable.ic_heart_outline);

        holder.imageFavorite.setOnClickListener(v -> {
            anime.setFavorite(!anime.isFavorite());
            notifyItemChanged(position);
        });
    }

    @Override
    public int getItemCount() {
        return animeList.size();
    }

    public static class ViewHolder extends RecyclerView.ViewHolder {
        ImageView imageView, imageFavorite;
        TextView textName;

        public ViewHolder(View itemView) {
            super(itemView);
            imageView = itemView.findViewById(R.id.imageViewAnime);
            textName = itemView.findViewById(R.id.textNameAnime);
            imageFavorite = itemView.findViewById(R.id.imageFavorite);
        }
    }
}
