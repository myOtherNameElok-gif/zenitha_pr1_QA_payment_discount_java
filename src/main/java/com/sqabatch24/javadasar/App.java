package com.sqabatch24.javadasar;

import java.util.Scanner;

/**
 * Hello world!
 *
 */
public class App 
{


    public static void main(String[] args) {
        int[] nilai ={
                1, //index-0
                2, //index-1
                3, //index-3
                4, //index-4
                5, //index-5
                6,
                7,
                8,
                9,
                10,
                11,
                12,
        };
        
        for (int i = 0; i <nilai.length; i++){ //jangan <=
                System.out.println("Nilai ke-"+i+ " adalah = " +nilai[i]);
        }

                /* enak diliat mata manusia
                for (int i = 0; i <nilai.length; i++){ //jangan <=
                System.out.println("Nilai ke-"+(i+1)+ " adalah = " +nilai[i]);
        }*/

        String[] daftarBelanja = {
                "Pepsodent",
                "Lifbuoy",
                "Lada bubuk",
                "bawang putih",
                "kenzo",
        };

        for (String barang : daftarBelanja) //for (String namaVarBaru : var_ygAda)
        {
                System.out.println(barang);
        }

        /*
         buatlah sebuah program untuk input kasir sederhana
         */

        Scanner sn = new Scanner(System.in);
        System.out.print("Masukkan Angka ");
        int tampungan = sn.nextInt();
        System.out.println(tampungan);



// P04/B
    }



}
