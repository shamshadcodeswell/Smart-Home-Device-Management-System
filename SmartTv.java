public class SmartTv extends SmartDevice implements Connectable{
    SmartTv(String name, String brand){
        super(name, brand);
    }
    @Override
    public void trunOn(){
        System.out.println("SmartTV turned on");
    }
    @Override
    public void connectToWifi(String network){
        System.out.println(" Successfully Connected to network ="+network);
    }

}
