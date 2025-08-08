package Model;

import java.time.LocalDateTime;

public class Music_video {
    private int videoId;
    private Songs song; 
    private String fileType;
    private String filePath; 
    private String instrumentalFilePath; 
    private LocalDateTime createdAt;

  
    public Music_video(int videoId, Songs song, String fileType, String filePath, String instrumentalFilePath, LocalDateTime createdAt) {
        this.videoId = videoId;
        this.song = song;
        this.fileType = fileType;
        this.filePath = filePath;
        this.instrumentalFilePath = instrumentalFilePath;
        this.createdAt = createdAt;
    }

    // Getters for all fields
    public int getVideoId() {
        return videoId;
    }

    public Songs getSong() {
        return song;
    }

    public String getFileType() {
        return fileType;
    }

    public String getFilePath() {
        return filePath;
    }

    public String getInstrumentalFilePath() {
        return instrumentalFilePath;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    // Setters (if needed)
    public void setVideoId(int videoId) {
        this.videoId = videoId;
    }

    public void setSong(Songs song) {
        this.song = song;
    }

    public void setFileType(String fileType) {
        this.fileType = fileType;
    }

    public void setFilePath(String filePath) {
        this.filePath = filePath;
    }

    public void setInstrumentalFilePath(String instrumentalFilePath) {
        this.instrumentalFilePath = instrumentalFilePath;
    }

    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }
}