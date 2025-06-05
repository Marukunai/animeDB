package grupo4.anime.model;

import jakarta.persistence.*;

@Entity
@Table(name = "videos")
public class Video {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "idanime")
    private int idAnime;

    @Column(name = "episode")
    private String episode;

    @Column(name = "url")
    private String url;

    @Column(name = "image")
    private String image;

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