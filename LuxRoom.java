public class LuxRoom extends ProRoom{
    public LuxRoom(int roomNumber){
        super(roomNumber, (int)(Math.random() * 2) + 1, 6000);
    }
    public LuxRoom(int roomNumber, int price){
        super(roomNumber, (int)(Math.random() * 2) + 1, price);
    }
}
