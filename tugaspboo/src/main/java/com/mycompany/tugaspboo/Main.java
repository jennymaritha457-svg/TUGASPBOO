package com.mycompany.tugaspboo;

import akademis.MataKuliah;

public class Main {
    public static void main (String [] args) {
        Mahasiswa.npm = "2410010161";
        Mahasiswa.nama = "Jenny Maritha";
        Mahasiswa.ipk = 3.90;
        Mahasiswa.semester = 4;
        
        System.out.println("==Data Mahasiswa==");
        System.out.println("NPM     :   "   +   Mahasiswa.npm);
        System.out.println("Nama    :   "   +   Mahasiswa.nama);
        System.out.println("IPK     :   "   +   Mahasiswa.ipk);
        System.out.println("Semester:   "   +   Mahasiswa.semester);
        
        MataKuliah.kodeMK = "abc101";
        MataKuliah.namaMK = "Pemograman Berorientasi Objek";

        System.out.println("\n=== Data Mata Kuliah ===");
        System.out.println("Kode MK : " + MataKuliah.kodeMK);
        System.out.println("Nama MK : " + MataKuliah.namaMK);
        
        
    }
}
