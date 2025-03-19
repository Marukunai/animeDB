package grupo4.anime.dto;

public class AnimeDTO {
    private int id;
    private String name;
    private String description;
    private String type;
    private int year;
    private String image;
    private String originalName;
    private String rating;
    private String demography;
    private String genre;
    private String image2;
    private String image3;
    private boolean active;

    @Override
    public String toString() {
        return "AnimeDTO [id=" + id + ", name=" + name + ", description=" + description + ", type=" + type + ", year="
                + year + ", image=" + image + ", originalName=" + originalName + ", rating=" + rating + ", demography="
                + demography + ", genre=" + genre + ", image2=" + image2 + ", image3=" + image3 + ", active=" + active
                + "]";
    }

    public AnimeDTO() {}

    public AnimeDTO(int id, String name, String description, String type, int year, String image,
                    String originalName, String rating, String demography, String genre, String image2, String image3, boolean active) {
        this.id = id;
        this.name = name;
        this.description = description;
        this.type = type;
        this.year = year;
        this.image = image;
        this.originalName = originalName;
        this.rating = rating;
        this.demography = demography;
        this.genre = genre;
        this.image2 = image2;
        this.image3 = image3;
        this.active = active;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public int getYear() {
        return year;
    }

    public void setYear(int year) {
        this.year = year;
    }

    public String getImage() {
        return image;
    }

    public void setImage(String image) {
        this.image = image;
    }

    public String getOriginalName() {
        return originalName;
    }

    public void setOriginalName(String originalName) {
        this.originalName = originalName;
    }

    public String getRating() {
        return rating;
    }

    public void setRating(String rating) {
        this.rating = rating;
    }

    public String getDemography() {
        return demography;
    }

    public void setDemography(String demography) {
        this.demography = demography;
    }

    public String getGenre() {
        return genre;
    }

    public void setGenre(String genre) {
        this.genre = genre;
    }

    public String getImage2() {
        return image2;
    }

    public void setImage2(String image2) {
        this.image2 = image2;
    }

    public String getImage3() {
        return image3;
    }

    public void setImage3(String image3) {
        this.image3 = image3;
    }

    public boolean isActive() {
        return active;
    }

    public void setActive(boolean active) {
        this.active = active;
    }

}