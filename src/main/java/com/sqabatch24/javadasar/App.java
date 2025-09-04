package com.sqabatch24.javadasar;

import java.util.Scanner;

/**
 * Hello world!
 *
 */
public class App 
{


    public static void main(String[] args) {
        

        /*
         buatlah sebuah program untuk input kasir sederhana
         */

        Scanner sn = new Scanner(System.in);
        //req jumlah barang
        System.out.println("Masukkan jumlah barang: ");
        int jumlahBarang = sn.nextInt();

        //buat array kosongan
        int[] harga = new int[jumlahBarang];

        for (int i = 0; i <jumlahBarang; i++) {
                System.out.println("Harga barang ke-" + (i+1)+"");
                harga[i] = sn.nextInt();
        }

        //rumus total
        int total = 0; //batas awal
        for (int i=0;i <jumlahBarang; i++){
                total += harga[i];
        }

        //struk
        System.out.println("\nStruk Belanja");
        for (int i=0; i<jumlahBarang; i++){
                System.out.println("Barang ke- "+(i+1)+"= Rp"+harga[i]);
        }
        System.out.println("Total harga: Rp"+total);






// P04/B
    }



}
