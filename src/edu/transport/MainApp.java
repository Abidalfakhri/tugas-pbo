package edu.transport;

public class MainApp {
    public static void main(String[] args) {

        Mobil mobil = new Mobil("Mobil", 100);
        Motor motor = new Motor("Motor", 100);

        double jarak = 120;

        System.out.println("Waktu Tempuh (120 km):");
        System.out.printf("Mobil : %.2f jam\n", mobil.hitungWaktuTempuh(jarak));
        System.out.printf("Motor : %.2f jam\n", motor.hitungWaktuTempuh(jarak));
    }
}