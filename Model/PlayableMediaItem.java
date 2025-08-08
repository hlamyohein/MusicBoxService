package Model;

public class PlayableMediaItem {
    private int songId;
    private int videoId; //
    private String title;
    private String vocalMp3Path;
    private String vocalMp4Path;
    private String instrumentalMp3Path;
    private String instrumentalMp4Path;

  
    public PlayableMediaItem(int songId, int videoId, String title, String vocalMp3Path, String vocalMp4Path, String instrumentalMp3Path, String instrumentalMp4Path) {
        this.songId = songId;
        this.videoId = videoId; 
        this.title = title;
        this.vocalMp3Path = vocalMp3Path;
        this.vocalMp4Path = vocalMp4Path;
        this.instrumentalMp3Path = instrumentalMp3Path;
        this.instrumentalMp4Path = instrumentalMp4Path;
    }

    // Getters 
    public int getSongId() { return songId; }
    public int getVideoId() { return videoId; }
    public String getTitle() { return title; }
    public String getVocalMp3Path() { return vocalMp3Path; }
    public String getVocalMp4Path() { return vocalMp4Path; }
    public String getInstrumentalMp3Path() { return instrumentalMp3Path; }
    public String getInstrumentalMp4Path() { return instrumentalMp4Path; }

    // Setters
    public void setSongId(int songId) { this.songId = songId; }
    public void setVideoId(int videoId) { this.videoId = videoId; } 
    public void setTitle(String title) { this.title = title; }
    public void setVocalMp3Path(String vocalMp3Path) { this.vocalMp3Path = vocalMp3Path; }
    public void setVocalMp4Path(String vocalMp4Path) { this.vocalMp4Path = vocalMp4Path; }
    public void setInstrumentalMp3Path(String instrumentalMp3Path) { this.instrumentalMp3Path = instrumentalMp3Path; }
    public void setInstrumentalMp4Path(String instrumentalMp4Path) { this.instrumentalMp4Path = instrumentalMp4Path; }
}