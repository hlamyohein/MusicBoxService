/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Model;

/**
 *
 * @author User
 */
public class Room_Details {
     private int detailId;
    private Room room;
    private String status;
    private String date;
    private String startTime;
    private String endTime;
    private String customerName;
    private String customerPhonenumber;
    private int total;
    private  User user;
    private int userId;

    public Room_Details(int detailId, Room room, String status, String date, String startTime, String endTime, String customerName, String customerPhonenumber, int total) {
        this.detailId = detailId;
        this.room = room;
        this.status = status;
        this.date = date;
        this.startTime = startTime;
        this.endTime = endTime;
        this.customerName = customerName;
        this.customerPhonenumber = customerPhonenumber;
        this.total = total;
        
    }

    public Room_Details(int detailId, Room room, User user, String status, String date, String startTime, String endTime, String customerName, String customerPhonenumber, int total) {
        this.detailId = detailId;
        this.room = room;
        this.status = status;
        this.date = date;
        this.startTime = startTime;
        this.endTime = endTime;
        this.customerName = customerName;
        this.customerPhonenumber = customerPhonenumber;
        this.total = total;
        this.user = user;
    }
    
    public Room_Details(String roomType,String status,String date,String customerName, String customerPhonenumber,int userId,String startTime,String endTime,int total){
        this.status = status;
        this.date = date;
        this.startTime = startTime;
        this.endTime = endTime;
        this.customerName = customerName;
        this.customerPhonenumber = customerPhonenumber;
        this.total = total; 
        this.userId=userId;
    }
    
    




    //Getter

    public int getDetailId() {
        return detailId;
    }

    public Room getRoom() {
        return room;
    }

    public Room_Details() {
    }

    public String getStatus() {
        return status;
    }

    public String getDate() {
        return date;
    }

    public String getStartTime() {
        return startTime;
    }

    public String getEndTime() {
        return endTime;
    }

    public String getCustomerName() {
        return customerName;
    }

    public String getCustomerPhonenumber() {
        return customerPhonenumber;
    }

    public int getTotal() {
        return total;
    }
    //Setter

    public void setDetailId(int detailId) {
        this.detailId = detailId;
    }

    public void setRoom(Room room) {
        this.room = room;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public void setDate(String date) {
        this.date = date;
    }

    public void setStartTime(String startTime) {
        this.startTime = startTime;
    }

    public void setEndTime(String endTime) {
        this.endTime = endTime;
    }

    public User getUser() {
        return user;
    }

    public void setUser(User user) {
        this.user = user;
    }

    public void setCustomerName(String customerName) {
        this.customerName = customerName;
    }

    public void setCustomerPhonenumber(String customerPhonenumber) {
        this.customerPhonenumber = customerPhonenumber;
    }

    public void setTotal(int total) {
        this.total = total;
    }
     public String getRoomType() {
        return (room != null) ? room.getRoomType() : null;
    }
  public Integer getRoomPrice() {
        return (room != null) ? room.getPrice() : null;
    }
//   public Integer getUserId() {
//        return (user != null) ? user.getUserId() : null;
//    }

    public int getUserId() {
        return userId;
    }

    public void setUserId(int userId) {
        this.userId = userId;
    }
}
