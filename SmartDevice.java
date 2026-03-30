abstract class SmartDevice{
    private String name;
    private String brand;
    static int deviceCount = 0;
    SmartDevice(String name, String brand){
        this.name = name;
        this.brand = brand;
        deviceCount ++;
    }
    abstract void trunOn();
    void showDetails(){
        System.out.println(" Name - "+name+" | brand = "+brand);
    }
}