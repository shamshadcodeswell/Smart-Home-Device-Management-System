//import javax.swing.plaf.basic.BasicInternalFrameTitlePane.PropertyChangeHandler;

public class Main {
    public static void main(String[] args) {
        Phone phone = new Phone("Iphone 15 plus", "Apple");
        phone.trunOn();
        phone.connectToWifi("Free Wifi");
        phone.connectToBluetooth(" Airpods pro");
        phone.showDetails();
        System.out.println("Total Devices = "+SmartDevice.deviceCount);
        phone.updateFirmware();
        Updatable.showUpdatePolicy();

        SmartTv tv = new SmartTv("Odessy", "Samsung");
        tv.trunOn();
        tv.connectToWifi("home Wifi");
        tv.connectToBluetooth("room threatre");
        tv.showDetails();
        System.out.println("Total Devices = "+SmartDevice.deviceCount);

        Speaker speaker = new Speaker("headset 7.1", "JBL");
        speaker.trunOn();
        speaker.connectToBluetooth("Iphone 15 plus");
        speaker.connectToWifi("Home Wifi");
        speaker.showDetails();
        System.out.println("Total devices = "+SmartDevice.deviceCount);
        speaker.updateFirmware();
        Updatable.showUpdatePolicy();

    }
}
