package edu.university.main;

import edu.university.model.Mahasiswa;
import edu.university.staff.*;
import edu.transport.*;
import edu.smartdevice.*;
import edu.ecommerce.*;

import java.text.NumberFormat;
import java.util.Locale;

public class MainApp {
    public static void main(String[] args) {

        NumberFormat nf = NumberFormat.getInstance(new Locale("id", "ID"));

        // Soal 1
        System.out.println("Soal 1");
        Mahasiswa[] mhs = {
            new Mahasiswa("1", "Abid", 3.7),
            new Mahasiswa("2", "Affan", 3.2),
            new Mahasiswa("3", "Michael", 2.4)
        };

        for (Mahasiswa m : mhs) {
            System.out.printf("%-2s | IPK: %.2f | %s\n",
                    m.getNama(), m.getIpk(), m.getKategoriIPK());
        }

        // Soal 2
        System.out.println("\nSoal 2");
        Pegawai[] pegawai = {
            new Dosen("Pak Dosen", 3000000, 10),
            new StafAdministrasi("Admin", 2500000, 20)
        };

        for (Pegawai p : pegawai) {
            System.out.printf("%-15s | Gaji: Rp %s\n",
                    p.getNama(), nf.format(p.hitungGaji()));
        }

        // Soal 3
        System.out.println("\nSoal 3");
        Mobil mobil = new Mobil("Mobil", 100);
        Motor motor = new Motor("Motor", 100);

        System.out.printf("Mobil : %.2f jam\n", mobil.hitungWaktuTempuh(120));
        System.out.printf("Motor : %.2f jam\n", motor.hitungWaktuTempuh(120));

        // Soal 4
        System.out.println("\nSoal 4");
        SmartWatch sw = new SmartWatch();
        sw.chargeBattery(50);
        sw.connectWifi("WiFi Rumah");

        System.out.printf("Battery   : %d%%\n", sw.getBatteryLevel());
        System.out.printf("Connected : %s\n", sw.isConnected());
        System.out.printf("SSID      : %s\n", sw.getSsid());

        // Soal 5
        System.out.println("\nSoal 5");
        Order order = new Order("001", "Abid");

        Order.OrderItem[] items = {
            order.new OrderItem("Laptop", 10000000, 1),
            order.new OrderItem("Mouse", 200000, 2),
            order.new OrderItem("Keyboard", 500000, 1)
        };

        order.hitungTotal(items);

        System.out.println("Order ID : " + order.getOrderId());
        System.out.println("Customer : " + order.getCustomerName());

        for (Order.OrderItem item : items) {
            System.out.printf("%-10s | Rp %s\n",
                    item.getProductName(),
                    nf.format(item.getSubtotal()));
        }

        System.out.printf("Total      | Rp %s\n",
                nf.format(order.hitungTotal(items)));
    }
}