package com.grandhotel.rooms;
public class Room {
    private String roomNumber;
    private String roomType;
    private int capacity;
    private String guestName;
    private int guests;
    private int nights;
    private boolean occupied;
    private double outsandingBill;
    protected double nightlyRate;
    public Room(String roomNumber, String roomType, double nightlyRate){
        this.roomNumber=roomNumber;
        this.roomType=roomType;
        if(roomType.equalsIgnoreCase("standard")){
            this.capacity=2;
        }else if(roomType.equalsIgnoreCase("deluxe")){
            this.capacity=4;
        }
        else {this.capacity=1;}
        this.occupied=false;
        this.guestName=null;
        this.outsandingBill=0.0;
        this.nightlyRate=nightlyRate;//nightly rate er condition dei nai
    }
    public void checkIn(String guestName, int guests, int nights){
        if(occupied){
            System.out.println("Room is already occupied.");
            return;
        }
        if(guestName==null || guestName.isEmpty()){
            System.out.println("Guest name cannot be empty.");
            return;
        }else this.guestName=guestName;
        if(guests<=0){
            System.out.println("invalid number of guests");
            return ;
        }
        else if(guests>capacity){
            System.out.println("exceeds room capacity "+capacity);
        }
        else this.guests=guests;
        if(nights<1|| nights>30){
            System.out.print("nights must be 1 to 30");
            return ;
        }else 
        this.nights=nights;
        this.occupied=true;
        this.outsandingBill=calculateCharge(nights);
        System.out.println("guest added successfull , estimated bill :"+outsandingBill);



    }
    protected  double calculateCharge(int nights){
        return nights*nightlyRate;
    }
    public String getRoomNumber(){
        return roomNumber;
    }
    public void addServiceCharge(double amount){
        if(!occupied){
            System.out.println("no guests in the room");
            return;
        }
        else if(amount<=0){
            System.out.println("invalid amount ");
            return;}
        // }
        // else {

        // }
        outsandingBill+=amount;
        System.out.println("new bill : "+outsandingBill);

    }
    public void checkOut(){
        if(!occupied){
            System.out.println("room is empty"); return ;
        }
        if(nights>=7){
            double discount=.1*outsandingBill;
            System.out.println("guest name "+guestName+"with discount 10% total: "+(outsandingBill-discount));

        }
        else 
            System.out.println("guest name: "+guestName+"bill :"+outsandingBill);
        guestName=null;
        occupied=false;
        guests=0;
        nights=0;
        outsandingBill=0.0;
        return ;
    }
    public void transferGuest(Room newRoom){
        if(newRoom==null){
            System.out.println("invalid room");
            return;
        }
        else if(newRoom==this){
            System.out.println("guest cannot be transferred to the same room");
            return;
        }
        else if(newRoom.occupied){
            System.out.println("destinatiomn occupied");
            return ;
        }
        else if(guests==0){
            System.out.println("no guests to move");
            return ;
        }
        else if(guests>newRoom.capacity){
            System.out.println("destination too smalll");
            return;
        }
        
        newRoom.guests=guests;
        newRoom.guestName=guestName;
        newRoom.outsandingBill=outsandingBill;
        newRoom.nights=nights;
        newRoom.occupied=true;
        guests=0;
        guestName=null;
        nights=0;
        outsandingBill=0.0;
        occupied=false;
        System.out.println("transfer successfull");
        return;
    }
    public String getSummary(){
        if(occupied){
            return "Room number: "+roomNumber+"Type : "+roomType+"Capacity :"+capacity+"Rate/Night: "+nightlyRate+"Satuts: occupiew by "+guestName+", "+guests+"guests"+nights+"nights"+"Bill :"+calculateCharge(nights);
        }
        else return "Room number: "+roomNumber+"Type : "+roomType+"Capacity :"+capacity+"Rate/Night: "+nightlyRate+"Satuts: vacant"+"Bill : 0.0";
    }
    void housekeepingCheck(){
         System.out.println("house keeping done for room number "+roomNumber+":"+ occupied);
        return;
    }

}
