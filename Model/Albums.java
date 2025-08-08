package Model;

import java.util.HashSet;
import java.util.Objects;
import java.util.Set;


public class Albums {
    private int albumId;
    private String albumName;
    private String albumImg;
    private Set<String> songCategories;

    public Albums(int albumId, String albumName, String albumImg) {
        this.albumId = albumId;
        this.albumName = albumName;
        this.albumImg = albumImg;
        this.songCategories = new HashSet<>(); // Initialize the set
    }
    
     public Albums(int albumId, String albumName) {
        this.albumId = albumId;
        this.albumName = albumName;
        this.songCategories = new HashSet<>(); // Initialize for this constructor too
    }

      
    public Albums(){
        this.songCategories = new HashSet<>(); // Initialize for default constructor too
    };
    
//    public Albums(){};
    
    // Getters and Setters
    public int getAlbumId() {
        return albumId;
    }

    public void setAlbumId(int albumId) {
        this.albumId = albumId;
    }

    public String getAlbumName() {
        return albumName;
    }

    public void setAlbumName(String albumName) {
        this.albumName = albumName;
    }

    public String getAlbumImg() {
        return albumImg;
    }

    public void setAlbumImg(String albumImg) {
        this.albumImg = albumImg;
    }


    public Set<String> getCategory() {
        return songCategories;
    }

    // New setter to populate the song categories from MusicDAO
    public void setSongCategories(Set<String> songCategories) {
        this.songCategories = songCategories;
    }
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Albums albums = (Albums) o;
        return albumId == albums.albumId; // Compare based on unique ID
    }

    // --- Add/Update this hashCode method ---
    @Override
    public int hashCode() {
        return Objects.hash(albumId); // Generate hash based on unique ID
    }
     public String toString(){
        return this.albumName;
    }

//    public Albums(int albumId, String albumName) {
//        this.albumId = albumId;
//        this.albumName = albumName;
//    }
}
