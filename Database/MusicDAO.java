package Database;

import Model.PlayableMediaItem;
import Model.Songs;
import Model.Artists;
import Model.Albums;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;


public class MusicDAO {

    private PreparedStatement pstmt;
    private ResultSet rs;
    private Connection con;
    

    public MusicDAO() throws ClassNotFoundException, SQLException {
        this.con = new DbConnection().getConnection();
    }

    public Map<Integer, Set<String>> getAllArtistSongCategories() {
        Map<Integer, Set<String>> artistSongCategories = new HashMap<>();
        // Select artist_id and category from the songs table
        String sql = "SELECT artist_id, category FROM songs WHERE artist_id IS NOT NULL AND category IS NOT NULL";
        try {
            pstmt = con.prepareStatement(sql);
            rs = pstmt.executeQuery();

            while (rs.next()) {
                int artistId = rs.getInt("artist_id");
                String category = rs.getString("category");

                // Add the category to the set for the corresponding artist
                artistSongCategories
                    .computeIfAbsent(artistId, k -> new HashSet<>()) // Get existing set or create a new one
                    .add(category);
            }
        } catch (SQLException e) {
            System.err.println("Error fetching all artist song categories: " + e.getMessage());
        } finally {
            closeResources(rs, pstmt);
        }
        return artistSongCategories;
    }
    
    public Map<Integer, Set<String>> getAllAlbumSongCategories() {
        Map<Integer, Set<String>> albumSongCategories = new HashMap<>();
        // Join songs and albums to get categories for each album
        String sql = "SELECT s.album_id, s.category FROM songs s JOIN albums a ON s.album_id = a.album_id WHERE s.album_id IS NOT NULL AND s.category IS NOT NULL";
        try {
            pstmt = con.prepareStatement(sql);
            rs = pstmt.executeQuery();

            while (rs.next()) {
                int albumId = rs.getInt("album_id");
                String category = rs.getString("category");

                // Add the category to the set for the corresponding album
                albumSongCategories
                    .computeIfAbsent(albumId, k -> new HashSet<>()) // Get existing set or create a new one
                    .add(category);
            }
        } catch (SQLException e) {
            System.err.println("Error fetching all album song categories: " + e.getMessage());
        } finally {
            closeResources(rs, pstmt);
        }
        return albumSongCategories;
    }
    public void deleteOldSongsFromQueue() {
        String sql = "DELETE FROM song_queue WHERE queue_id NOT IN (SELECT queue_id FROM trend)";
        PreparedStatement pstmt = null;
        try {
            pstmt = con.prepareStatement(sql);
            int rowsAffected = pstmt.executeUpdate();
            System.out.println(rowsAffected + " old songs deleted from song_queue.");
        } catch (SQLException e) {
            System.err.println("Error deleting old songs from queue: " + e.getMessage());
        } finally {
            closeResources(null, pstmt); 
        }
    }
    
    public List<Songs> getPopularSongs() { 
    List<Songs> songsList = new ArrayList<>();
    String sql = "SELECT s.song_id, s.song_name, s.category, s.song_img, s.file_path, s.instrumental_file_path, " +
                 "a.artist_id, a.artist_name, " +
                 "al.album_id, al.album_name " +
                 "FROM songs s " +
                 "JOIN song_queue sq ON s.song_id = sq.song_id " +
                 "LEFT JOIN artists a ON s.artist_id = a.artist_id " +
                 "LEFT JOIN albums al ON s.album_id = al.album_id " +
                 "GROUP BY s.song_id, s.song_name, s.category, s.song_img, s.file_path, s.instrumental_file_path, " +
                 "a.artist_id, a.artist_name, al.album_id, al.album_name " + // Include all selected columns in GROUP BY for SQL standard compliance
                 "ORDER BY count(sq.song_id) DESC LIMIT 12";
    try {
        pstmt = con.prepareStatement(sql);
        rs = pstmt.executeQuery();

        while (rs.next()) {
            Artists artist = new Artists(
                rs.getInt("artist_id"),
                rs.getString("artist_name"),
                null, null, null // Assuming these fields might not be needed for just popular songs list
            );
            Albums album = new Albums(
                rs.getInt("album_id"),
                rs.getString("album_name"),
                null // Assuming album_img is not needed here
            );
            songsList.add(new Songs(
                rs.getInt("song_id"),
                rs.getString("song_name"),
                artist,
                album,
                rs.getString("category"),
                rs.getString("song_img"),
                rs.getString("file_path"),
                rs.getString("instrumental_file_path")
            ));
        }
    } catch (SQLException e) {
        System.err.println("Error fetching popular songs: " + e.getMessage());
    } finally {
        closeResources(rs, pstmt);
    }
    return songsList; // Return the list of popular songs
    

}

public List<Artists> getPopularArtists() {
        List<Artists> artistsList = new ArrayList<>();
        String sql = "SELECT a.artist_id, a.artist_name, a.gender, a.country, a.artist_img, " +
                     "COUNT(sq.song_id) AS song_count " + // Count songs in queue for each artist
                     "FROM artists a " +
                     "JOIN songs s ON a.artist_id = s.artist_id " +
                     "JOIN song_queue sq ON s.song_id = sq.song_id " +
                     "GROUP BY a.artist_id, a.artist_name, a.gender, a.country, a.artist_img " + // Group by artist details
                     "ORDER BY song_count DESC LIMIT 8"; // Limit to top 8 popular artists
        try {
            pstmt = con.prepareStatement(sql);
            rs = pstmt.executeQuery();

            while (rs.next()) {
                artistsList.add(new Artists(
                    rs.getInt("artist_id"),
                    rs.getString("artist_name"),
                    rs.getString("gender"),
                    rs.getString("country"),
                    rs.getString("artist_img")
                ));
            }
        } catch (SQLException e) {
            System.err.println("Error fetching popular artists: " + e.getMessage());
        } finally {
            closeResources(rs, pstmt);
        }
        return artistsList;
    }

    public Artists getArtistById(int artistId) {
        String sql = "SELECT artist_id, artist_name, gender, country, artist_img FROM artists WHERE artist_id = ?";
        try {
            pstmt = con.prepareStatement(sql);
            pstmt.setInt(1, artistId);
            rs = pstmt.executeQuery();

            if (rs.next()) {
                return new Artists(
                    rs.getInt("artist_id"),
                    rs.getString("artist_name"),
                    rs.getString("gender"),
                    rs.getString("country"),
                    rs.getString("artist_img")
                );
            }
        } catch (SQLException e) {
            System.err.println("Error fetching artist by ID: " + artistId + " - " + e.getMessage());
        } finally {
            closeResources(rs, pstmt);
        }
        return null;
    }
    public Albums getAlbumById(int albumId) {
    String sql = "SELECT album_id, album_name,  album_img FROM albums WHERE album_id = ?";
    try {
        
        java.sql.PreparedStatement pstmt = con.prepareStatement(sql);
        pstmt.setInt(1, albumId);
        java.sql.ResultSet rs = pstmt.executeQuery();

        if (rs.next()) {
            return new Albums(
                rs.getInt("album_id"),
                rs.getString("album_name"),
               
                rs.getString("album_img")
            );
        }
    } catch (java.sql.SQLException e) {
        System.err.println("Error fetching album by ID: " + albumId + " - " + e.getMessage());
    } finally {
        // Assuming you have a closeResources method to close ResultSet and PreparedStatement
        closeResources(rs, pstmt);
    }
    return null; // Return null if no album is found or an error occurs
}

    public List<Artists> getAllArtists() {
        List<Artists> artistsList = new ArrayList<>();
        String sql = "SELECT artist_id, artist_name, gender, country, artist_img FROM artists";
        try {
            pstmt = con.prepareStatement(sql);
            rs = pstmt.executeQuery();

            while (rs.next()) {
                artistsList.add(new Artists(
                    rs.getInt("artist_id"),
                    rs.getString("artist_name"),
                    rs.getString("gender"),
                    rs.getString("country"),
                    rs.getString("artist_img")
                ));
            }
        } catch (SQLException e) {
            System.err.println("Error fetching all artists: " + e.getMessage());
        } finally {
            closeResources(rs, pstmt);
        }
        return artistsList;
    }

 public List<Albums> getAllAlbums() {
        List<Albums> albumsList = new ArrayList<>();
        String sql = "SELECT album_id, album_name, album_img FROM albums";
        try {
            pstmt = con.prepareStatement(sql);
            rs = pstmt.executeQuery();

            while (rs.next()) {
                albumsList.add(new Albums(
                    rs.getInt("album_id"),
                    rs.getString("album_name"),
                    rs.getString("album_img")
                ));
            }
        } catch (SQLException e) {
            System.err.println("Error fetching all albums: " + e.getMessage());
        } finally {
            closeResources(rs, pstmt);
        }
        return albumsList;
    }


    public List<Songs> getAllSongs() throws SQLException {
        List<Songs> songsList = new ArrayList<>();
        // Corrected SQL: changed s.id to s.song_id
        String sql = "SELECT s.song_id, s.song_name, s.category, s.song_img, s.file_path, s.instrumental_file_path, " +
                     "a.artist_id, a.artist_name, a.artist_img, " +
                     "alb.album_id, alb.album_name, alb.album_img " +
                     "FROM songs s " +
                     "LEFT JOIN artists a ON s.artist_id = a.artist_id " +
                     "LEFT JOIN albums alb ON s.album_id = alb.album_id";

        try {
            pstmt = con.prepareStatement(sql);
            rs = pstmt.executeQuery();

            while (rs.next()) {
                // Retrieve Artist details
                int artistId = rs.getInt("artist_id");
                String artistName = rs.getString("artist_name");
                String artistImg = rs.getString("artist_img");
                Artists artist = null;
                if (!rs.wasNull()) {
                    artist = new Artists(artistId, artistName, artistImg);
                }

                // Retrieve Album details
                int albumId = rs.getInt("album_id");
                String albumName = rs.getString("album_name");
                String albumImg = rs.getString("album_img");
                Albums album = null;
                if (!rs.wasNull()) {
                    album = new Albums(albumId, albumName, albumImg);
                }

                songsList.add(new Songs(
                    rs.getInt("song_id"), // Use "song_id" to retrieve from ResultSet
                    rs.getString("song_name"),
                    artist,
                    album,
                    rs.getString("category"),
                    rs.getString("song_img"),
                    rs.getString("file_path"),
                    rs.getString("instrumental_file_path")
                ));
            }
        } finally {
            closeResources(rs, pstmt);
        }
        return songsList;
    }


 public Set<String> getDistinctSongCategories() throws SQLException {
        Set<String> categories = new HashSet<>();
        String sql = "SELECT DISTINCT category FROM songs WHERE category IS NOT NULL ORDER BY category";
        try {
            pstmt = con.prepareStatement(sql);
            rs = pstmt.executeQuery();
            while (rs.next()) {
                categories.add(rs.getString("category"));
            }
        } finally {
            closeResources(rs, pstmt);
        }
        return categories;
    }


    public List<PlayableMediaItem> getAllPlayableMediaItems() {
        List<PlayableMediaItem> playableMediaList = new ArrayList<>();
        String sql = "SELECT song_id, song_name, file_path, instrumental_file_path FROM songs";
        try {
            pstmt = con.prepareStatement(sql);
            rs = pstmt.executeQuery();

            while (rs.next()) {
                int songId = rs.getInt("song_id");
                String title = rs.getString("song_name");
                String vocalMp3Path = null;
                String vocalMp4Path = null;
                String instrumentalMp3Path = null;
                String instrumentalMp4Path = null;

                String filePath = rs.getString("file_path");
                String instrumentalFilePath = rs.getString("instrumental_file_path");

                if (filePath != null) {
                    if (filePath.toLowerCase().endsWith(".mp3")) {
                        vocalMp3Path = filePath;
                    } else if (filePath.toLowerCase().endsWith(".mp4")) {
                        vocalMp4Path = filePath;
                    }
                }

                if (instrumentalFilePath != null) {
                    if (instrumentalFilePath.toLowerCase().endsWith(".mp3")) {
                        instrumentalMp3Path = instrumentalFilePath;
                    } else if (instrumentalFilePath.toLowerCase().endsWith(".mp4")) {
                        instrumentalMp4Path = instrumentalFilePath;
                    }
                }

                // Construct PlayableMediaItem with songId and videoId (using songId as proxy)
                playableMediaList.add(new PlayableMediaItem(
                    songId,         // songId
                    songId,         // videoId (using songId as proxy for video identification)
                    title,
                    vocalMp3Path,
                    vocalMp4Path,
                    instrumentalMp3Path,
                    instrumentalMp4Path
                ));
            }
        } catch (SQLException e) {
            e.printStackTrace();
            System.err.println("Error fetching all playable media items: " + e.getMessage());
        } finally {
            closeResources(rs, pstmt);
        }
        return playableMediaList;
    }

   private void closeResources(ResultSet rs, PreparedStatement pst) {
        try {
            if (rs != null) {
                rs.close();
            }
            if (pst != null) {
                pst.close();
            }
        } catch (SQLException e) {
            System.err.println("Error closing JDBC resources: " + e.getMessage());
        }
    }

    public void closeConnection() {
        try {
            if (con != null && !con.isClosed()) {
                con.close();
                System.out.println("Database connection closed.");
            }
        } catch (SQLException e) {
            System.err.println("Error closing database connection: " + e.getMessage());
        }
    }
   
    
}
