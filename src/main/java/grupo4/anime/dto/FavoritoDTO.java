package grupo4.anime.dto;

public class FavoritoDTO {
    private int id;
    private int userId;
    private int animeId;

    public FavoritoDTO() {}

    public FavoritoDTO(int id, int userId, int animeId) {
        this.id = id;
        this.userId = userId;
        this.animeId = animeId;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public int getUserId() {
        return userId;
    }

    public void setUserId(int userId) {
        this.userId = userId;
    }

    public int getAnimeId() {
        return animeId;
    }

    public void setAnimeId(int animeId) {
        this.animeId = animeId;
    }

    @Override
    public String toString() {
        return "FavoritoDTO [id=" + id + ", userId=" + userId + ", animeId=" + animeId + "]";
    }

}