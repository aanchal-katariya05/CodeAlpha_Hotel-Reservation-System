public class Room{

    int roomId;
    String roomType;
    double price;
    boolean isAvailable;

     Room(int roomId , String roomType , double price , boolean  isAvailable  ){
        this.roomId = roomId;
        this.roomType = roomType;
        this.price = price;
        this.isAvailable = isAvailable;
    }

    void displayRoomDetails() {
        System.out.println(" Room Id " + " " + roomId);
        System.out.println(" Room Type" +  " " + roomType);
        System.out.println(" Price" +  " " + price);
        System.out.println(" Available" +  " " + isAvailable);
    }

}