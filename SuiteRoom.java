package com.grandhotel.suites;
import com.grandhotel.rooms.Room;

public class SuiteRoom extends Room {
    
    public SuiteRoom(String roomNumber, double nightlyRate){
        super(roomNumber, "Deluxe", nightlyRate);
    }
    @Override
    protected double calculateCharge(int nights){
        return super.calculateCharge(nights)+500.0;
    }
    public void showRateCard(){
        System.out.println("Room number :"+getRoomNumber());
        System.out.println("Base rate : "+ nightlyRate);
        System.out.println("Luxury fee : 500.0");
        System.out.println("Total per night: " + (nightlyRate + 500.0));
        
    }
}
