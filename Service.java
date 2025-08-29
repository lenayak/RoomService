public class Service implements RoomService<Room>{
     @Override
    public void clean(Room room){
        System.out.println("Room " + room.GetRoomNumber() + " is clean.");
    }

     @Override
     public void reserve(Room room) throws AlreadyReserved{
        if(room.GetReserved()){
            throw new AlreadyReserved("Error. Room" + room.GetRoomNumber() + " already reserved!");
        }
        room.SetReserved(true);
        System.out.println("Room: " + room.GetRoomNumber() + "\nMaximum peoples: " + room.GetMaxPeoples()
                            + "\nPrice: " + room.GetPrice() + "\nRESERVED!");
     }

     @Override
     public void free(Room room) {
        room.SetReserved(false);
        System.out.println("Room" + room.GetRoomNumber() + " is free.");
     }
    
}