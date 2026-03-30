public class Speaker extends SmartDevice implements Updatable, Connectable {
    Speaker(String name, String brand){
        super(name, brand);
    }
    @Override
    public void trunOn(){
        System.out.println(" Speaker Successfully turned on !");
    }
    @Override
    public void connectToWifi(String network){
        System.out.println("Successfully connected to network - "+network);
    }
    @Override
    public void updateFirmware(){
        System.out.println("Firmware of the speaker updated Successfully");
    }
    
}
