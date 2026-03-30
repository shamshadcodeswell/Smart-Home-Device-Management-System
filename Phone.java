public class Phone extends SmartDevice implements Updatable, Connectable {
    Phone(String name, String brand){
        super(name, brand);
    }
    @Override
    public void trunOn(){
        System.out.println("Device Turned on ");
    }
    @Override
    public void updateFirmware(){
        System.out.println(" Device Updated Successfully !");
    }
    @Override
    public void connectToWifi (String network){
        System.out.println(" Device Successfully connected to "+network);
    }

    
}
