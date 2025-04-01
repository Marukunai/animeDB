package com.example.anime_frontend.model;

public class Anime {
    private int id;
    private String name;
    private String image;
    private boolean isFavorite;

    public Anime(int id, String name, String image, boolean isFavorite) {
        this.id = id;
        this.name = name;
        this.image = image;
        this.isFavorite = isFavorite;
    }

    public int getId() { return id; }
    public String getName() { return name; }
    public String getImage() { return image; }
    public boolean isFavorite() { return isFavorite; }
    public void setFavorite(boolean favorite) { isFavorite = favorite; }
}
