public interface Connectable {
    void connectToWifi (String network);
    default void connectToBluetooth(String device){
        System.out.println(" Device Successfully connected to device - "+device);
    }
}