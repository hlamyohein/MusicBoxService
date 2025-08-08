package Model;

import java.util.HashSet;
import java.util.Objects;
import java.util.Set;

public class Artists {
    private int artistId;
    private String artistName;
    private String gender;
    private String country;
    private String artistImg;
   private Set<String> songCategories;
   
     public Artists() {
    }

    public Artists(int artistId, String artistName, String artistImg) {
        this.artistId = artistId;
        this.artistName = artistName;
        this.artistImg = artistImg;
    }

//    public Artists(int artistId, String artistName, String gender, String country, String artistImg) {
//        this.artistId = artistId;
//        this.artistName = artistName;
//        this.gender = gender;
//        this.country = country;
//        this.artistImg = artistImg;
//    }

   public Artists(int artistId, String artistName, String gender, String country, String artistImg) {
        this.artistId = artistId;
        this.artistName = artistName;
        this.gender = gender;
        this.country = country;
        this.artistImg = artistImg;
        this.songCategories = new HashSet<>(); // Initialize the set
    }
   
    public Set<String> getCategory() {
        return songCategories;
    }

    // New setter to populate the song categories from MusicDAO
    public void setSongCategories(Set<String> songCategories) {
        this.songCategories = songCategories;
    }

    
    // Getters and Setters
    public int getArtistId() {
        return artistId;
    }

    public void setArtistId(int artistId) {
        this.artistId = artistId;
    }

    public String getArtistName() {
        return artistName;
    }

    public void setArtistName(String artistName) {
        this.artistName = artistName;
    }

    public String getGender() {
        return gender;
    }

    public void setGender(String gender) {
        this.gender = gender;
    }

    public String getCountry() {
        return country;
    }

    public void setCountry(String country) {
        this.country = country;
    }

    public String getArtistImg() {
        return artistImg;
    }

    public void setArtistImg(String artistImg) {
        this.artistImg = artistImg;
    }

//    @Override
//    public String toString() {
//        return "Artists{" +
//                "artistId=" + artistId +
//                ", artistName='" + artistName + '\'' +
//                '}';
//    }
    
    public String toString(){
        return this.artistName;
    }

     @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Artists artists = (Artists) o;
        return artistId == artists.artistId; // Compare based on unique ID
    }

    // --- Add/Update this hashCode method ---
    @Override
    public int hashCode() {
        return Objects.hash(artistId); // Generate hash based on unique ID
    }
    
    public Artists(int artistId, String artistName) {
        this.artistId = artistId;
        this.artistName = artistName;
    }
    
    public String toStrng(){
        this.gender = gender;
        return gender;
    }
    
}
