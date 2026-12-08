package com.grandhotel.rooms;
public class RoomService {
    public void performHouseKeeping(Room room){
        if(room==null){
            System.out.println("room is empty");
            return;
        }
        room.housekeepingCheck();
        // return ;
    }
}
//default access check