public class Main {
    public static void main(String[] args){
        RoomService<Room> service = new Service();
        Room economy = new EconomyRoom(125);
        Room standart = new StandartRoom(225);
        Room lux = new LuxRoom(325);
        Room ultralux = new UltraLuxRoom(425);

        try {
            service.reserve(economy);
            service.reserve(standart);
            service.reserve(lux);
            service.reserve(ultralux);
        }
        catch(AlreadyReserved err) {
            System.err.println("\n" + err.getMessage());
        }

        service.clean(economy);
        service.clean(standart);
        service.clean(lux);
        service.clean(ultralux);
        System.out.println("\n");
        service.free(economy);
        service.free(standart);
        service.free(lux);
        service.free(ultralux);
    }
}
