public class StandartRoom extends ProRoom{
    public StandartRoom(int roomNumber){
        super(roomNumber, (int)(Math.random() * 4) + 1, 4000);
    }
}
