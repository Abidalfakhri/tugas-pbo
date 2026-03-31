package edu.university.staff;

import java.text.NumberFormat;
import java.util.Locale;

public class MainApp {
    public static void main(String[] args) {

        NumberFormat nf = NumberFormat.getInstance(new Locale("id", "ID"));

        Pegawai[] pegawai = {
            new Dosen("Pak Dosen", 3000000, 10),
            new StafAdministrasi("Admin", 2500000, 20)
        };

        System.out.println("Data Pegawai:");
        for (Pegawai p : pegawai) {
            System.out.printf("%-15s | Gaji: Rp %s\n",
                    p.getNama(), nf.format(p.hitungGaji()));
        }
    }
}