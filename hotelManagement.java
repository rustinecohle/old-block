package com.grandhotel.application;
import com.grandhotel.rooms.Room;
import com.grandhotel.rooms.RoomService;
import com.grandhotel.suites.SuiteRoom;
import java.util.Scanner;
public class hotelManagement {
    public static Scanner sc = new Scanner(System.in);
    public static void main(String[] args) {
        System.out.println("room 1 number:");
        String number1=sc.nextLine();
        System.out.println("room 1 type:");
        String type1=sc.nextLine();
        System.out.println("room 1 rate:");
        double rate1=sc.nextDouble();
        sc.nextLine();
        Room room1=new Room(number1, type1, rate1);
        System.out.println("room 2 number:");
        String number2=sc.nextLine();
        System.out.println("room 2 type:");
        String type2=sc.nextLine();
        System.out.println("room 2 rate:");
        double rate2=sc.nextDouble();
        sc.nextLine();
        Room room2=new Room(number2, type2, rate2);
        
        System.out.println("enter suite number: ");
        String suiteNUmber=sc.nextLine();
        System.out.println("enter suite rate: ");
        double suiteRate=sc.nextDouble();
        sc.nextLine();
        SuiteRoom suite=new SuiteRoom(suiteNUmber, suiteRate);
        
        System.out.println("Guest name for room 1:");
        String name=sc.nextLine();
        room1.checkIn(name, 2,7 );
        room1.checkIn("late guest", 1, 5);
        suite.checkIn("vip guest ", 2, 5);
        suite.showRateCard();
        
        System.out.println("service charge amount");
        double amount=sc.nextDouble();
        room1.addServiceCharge(amount);
        room1.transferGuest(room2);
        room1.transferGuest(room2);
        RoomService service=new RoomService();
        service.performHouseKeeping(room1);
        System.out.println(room1.getSummary());
        System.out.println(room2.getSummary());
        System.out.println(suite.getSummary());

        // Step 11
        System.out.println("Room 2 checkout:");
        room2.checkOut();
        System.out.println("Suite checkout:");
        suite.checkOut();

        // Step 12
        sc.close();

    
    }
}
