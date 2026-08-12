package grupo4.anime.dto;

public class VideoDTO {
    private Long id;
    private int idAnime;
    private String episode;
    private String url;
    private String image;

    public VideoDTO(Long id, int idAnime, String episode, String url, String image) {
        this.id = id;
        this.idAnime = idAnime;
        this.episode = episode;
        this.url = url;
        this.image = image;
    }

    // Getters y Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public int getIdAnime() { return idAnime; }
    public void setIdAnime(int idAnime) { this.idAnime = idAnime; }

    public String getEpisode() { return episode; }
    public void setEpisode(String episode) { this.episode = episode; }

    public String getUrl() { return url; }
    public void setUrl(String url) { this.url = url; }

    public String getImage() { return image; }
    public void setImage(String image) { this.image = image; }
}