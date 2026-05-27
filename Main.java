
import java.util.ArrayList;
import java.util.Scanner;


public class Main {
    public static void main(String[] args) {
// Arraylist because it is dynamic and we can update the array 
        ArrayList<Room> rooms = new ArrayList<>();
rooms.add(new Room(101 , "Standard" , 2000 , true));
rooms.add(new Room(102 , "Standard" , 2200 , true));
rooms.add(new Room(103 , "Standard" , 2500 , true));
rooms.add(new Room(104 , "Standard" , 2300 , true));
rooms.add(new Room(105 , "Standard" , 2600 , true));

rooms.add(new Room(201 , "Deluxe" , 4000 , true));
rooms.add(new Room(202 , "Deluxe" , 4200 , true));
rooms.add(new Room(203 , "Deluxe" , 4500 , true));
rooms.add(new Room(204 , "Deluxe" , 4800 , true));
rooms.add(new Room(205 , "Deluxe" , 5000 , true));

rooms.add(new Room(301 , "Suite" , 7000 , true));
rooms.add(new Room(302 , "Suite" , 7500 , true));
rooms.add(new Room(303 , "Suite" , 8000 , true));
rooms.add(new Room(304 , "Suite" , 8500 , true));
rooms.add(new Room(305 , "Suite" , 9000 , true));

rooms.add(new Room(401 , "Luxury" , 12000 , true));
rooms.add(new Room(402 , "Luxury" , 12500 , true));
rooms.add(new Room(403 , "Luxury" , 13000 , true));
rooms.add(new Room(404 , "Luxury" , 14000 , true));
rooms.add(new Room(405 , "Luxury" , 15000 , true));
 
// this line is for we add rooms in a list
           Scanner sc = new Scanner(System.in);

           while(true){
             // Menu of choices
           System.out.println("1. Search Room"); 
           System.out.println("2. Book room");
           System.out.println("3. Cancel Booking");
           System.out.println("4. Exit ");

           int choices = sc.nextInt();
           boolean found = false;

            if( choices == 1 ){
      // this loop-1 is for searching room type
            sc.nextLine();
            System.out.println("Enter room type :");
          
           String roomType = sc.nextLine();
      for (int i = 0; i < rooms.size(); i++) {
        if( rooms.get(i).roomType.equalsIgnoreCase(roomType) && rooms.get(i).isAvailable == true){
           rooms.get(i).displayRoomDetails();
           found = true ;
        }
       }
       if(found == false){
        System.out.println("RoomType not Available");
       }
     }


       // this loop-2 is for booking id number
       if ( choices == 2){
      System.out.println("Enter room Number :");
       int roomNumber = sc.nextInt();
       for (int i = 0; i < rooms.size(); i++) {
           if(rooms.get(i).roomId == roomNumber && rooms.get(i).isAvailable == true){
            System.out.println("Room booked Successfully");
            rooms.get(i).isAvailable = false;
            found = true;
           }
       }
       if(found == false){
        System.out.println("Room not Available");
       }
       }

       // this loop is for Cancel the booking room
       if( choices == 3 ){
        System.out.println("Enter the RoomId for cancellation");
       int cancelBooking = sc.nextInt();

      for (int i = 0; i < rooms.size() ; i++) {
          if( rooms.get(i).roomId == cancelBooking && rooms.get(i).isAvailable == false){
            System.out.println("Room cancelled successfully");
             rooms.get(i).isAvailable = true;
             found = true;
          }
        }
        if(found == false){
        System.out.println("Cancellation failed");
       }
      }

      if( choices == 4){
        break;
      }
      
      System.out.println("Please enter the valid choice");
     }
  }
 }
