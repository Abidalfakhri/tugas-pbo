package edu.smartdevice;

public class MainApp {
    public static void main(String[] args) {

        SmartWatch sw = new SmartWatch();
        sw.chargeBattery(50);
        sw.connectWifi("WiFi Rumah");

        System.out.println("SmartWatch:");
        System.out.printf("Battery   : %d%%\n", sw.getBatteryLevel());
        System.out.printf("Connected : %s\n", sw.isConnected());
        System.out.printf("SSID      : %s\n", sw.getSsid());
    }
}