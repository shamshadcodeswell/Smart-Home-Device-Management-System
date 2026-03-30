public interface Updatable {
    void updateFirmware();
    static void showUpdatePolicy(){
        System.out.println(" Device Should Update Monthly");
    }
} 
