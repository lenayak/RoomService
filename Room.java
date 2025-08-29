public abstract class Room {
    private int roomNumber;
    private int maxPeoples;
    private int price;
    private boolean isReserved;

    public Room(int roomNumber, int maxPeoples, int price){
        this.roomNumber = roomNumber;
        this.maxPeoples = maxPeoples;
        this.price = price;
        this.isReserved = false;
    }

    public void SetReserved(boolean reserved){
        isReserved = reserved;
    }

    public int GetRoomNumber(){
        return roomNumber;
    }
    public int GetMaxPeoples(){
        return maxPeoples;
    }
    public int GetPrice(){
        return price;
    }
    public boolean GetReserved(){
        return isReserved;
    }
}
