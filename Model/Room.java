package Model;

import java.time.LocalTime;

public class Room {
    private int roomId;
   private String roomType;
    private Integer price; // Added to match room_sessions table

    // Constructor

    public Room(int roomId, String roomType, Integer price) {
        this.roomId = roomId;
        this.roomType = roomType;
        this.price = price;
    }
    
    
    //Getter

    public int getRoomId() {
        return roomId;
    }

    public String getRoomType() {
        return roomType;
    }

    public Integer getPrice() {
        return price;
    }
    //Setter

    public void setRoomId(int roomId) {
        this.roomId = roomId;
    }

    public void setRoomType(String roomType) {
        this.roomType = roomType;
    }

    public void setPrice(Integer price) {
        this.price = price;
    }
    

}