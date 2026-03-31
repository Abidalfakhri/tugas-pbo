package edu.university.model;

public class MainApp {
    public static void main(String[] args) {

        Mahasiswa[] mhs = {
            new Mahasiswa("241401084", "Muhammad Abid Alfakhri", 3.7),
            new Mahasiswa("241401141", "M Affan Afyga", 3.2),
            new Mahasiswa("241401069", "Michael Garcia Ginting", 2.4)
        };

        System.out.println("Data Mahasiswa:");
        for (Mahasiswa m : mhs) {
            System.out.printf("%-2s | IPK: %.2f | %s\n",
                    m.getNama(), m.getIpk(), m.getKategoriIPK());
        }
    }
}