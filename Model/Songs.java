package Model;

import Model.Artists;
import Model.Albums; 
import javafx.beans.property.BooleanProperty;
import javafx.beans.property.SimpleBooleanProperty;

public class Songs {
    private int id;
    private String songName;
    private Artists artist; 
    private Albums album;   
    private String category;
    private String songImg;
    private String filePath;
    private String instrumentalFilePath;
     private final BooleanProperty selected = new SimpleBooleanProperty(false);
public Songs(int id, String songName, int artistId, int albumId, String category, String songImg, String filePath,String instrumentalFilePath){
 this.id = id;
        this.songName = songName;
        this.category = category;
        this.songImg = songImg;
        this.filePath = filePath;
        this.instrumentalFilePath = instrumentalFilePath;

}
  
    public Songs(int id, String songName, Artists artist, Albums album, String category, String songImg, String filePath, String instrumentalFilePath) {
        this.id = id;
        this.songName = songName;
        this.artist = artist;
        this.album = album;
        this.category = category;
        this.songImg = songImg;
        this.filePath = filePath;
        this.instrumentalFilePath = instrumentalFilePath;
    }

  
    public Songs(int id, String songName, int artistId, int albumId, String category, String songImg, String filePath) {
        this.id = id;
        this.songName = songName;
        this.category = category;
        this.songImg = songImg;
        this.filePath = filePath;
        this.instrumentalFilePath = null; 
    }

    public Songs(String category) {
        this.category = category;
    }

   


    // Getters
    public int getId() {
        return id;
    }

    public String getSongName() {
        return songName;
    }

    public Artists getArtist() {
        return artist;
    }

    public Albums getAlbum() {
        return album;
    }

    public String getCategory() {
        return category;
    }

    public String getSongImg() {
        return songImg;
    }

    public String getFilePath() {
        return filePath;
    }

    public String getInstrumentalFilePath() {
        return instrumentalFilePath;
    }
     public final BooleanProperty selectedProperty() {
        return selected;
    }
     public final boolean isSelected() {
        return selectedProperty().get();
    }

   

    // Setters
      public final void setSelected(boolean selected) {
        selectedProperty().set(selected);
    }
    public void setId(int id) {
        this.id = id;
    }

    public void setSongName(String songName) {
        this.songName = songName;
    }

    public void setArtist(Artists artist) {
        this.artist = artist;
    }

    public void setAlbum(Albums album) {
        this.album = album;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    public void setSongImg(String songImg) {
        this.songImg = songImg;
    }

    public void setFilePath(String filePath) {
        this.filePath = filePath;
    }

    public void setInstrumentalFilePath(String instrumentalFilePath) {
        this.instrumentalFilePath = instrumentalFilePath;
    }
    public String toString(){
        return category;
    }
     public int getArtistId() {
        if (this.artist != null) {
            return this.artist.getArtistId(); // Assuming Artists class has getArtistId() returning int
        }
        return -1; // Or some other appropriate sentinel value indicating no artist
    }
     public int getAlbumId() {
        if (this.album != null) {
            return this.album.getAlbumId(); // Assuming Artists class has getArtistId() returning int
        }
        return -1; // Or some other appropriate sentinel value indicating no artist
    }
  
}