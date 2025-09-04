package com.sqabatch24.javadasar;

import java.util.Scanner;

/**
 * Hello world!
 *
 */
public class App 
{


    public static void main(String[] args) { //berikut adalah contoh array multidimensi, maka kurung sikunya x2 yang artinya, array 2D
        int[][] x = { //[baris][kolom]
                {1,2,3,4},
                {5,6,7,8},
                {9,10,11,12},
                {13,14,15,16}
        };

        System.out.println(x[1][2]); //7, pakai visualisasi tabel excel

        System.out.println(x[3][2]); //15


        //kalo langsung dilooping, dia muncul barisnya dulu
 
        /*for (int[] baris: x) {
                for (int value:baris) {
                        System.out.println(value);
                }
        }*/

        for (int baris = 0; baris <x.length;baris++){
                for (int kolom = 0; kolom< x[baris].length; kolom++){
                        int cell = x[baris][kolom];
                        System.out.println("baris ke-"+baris+" kolom ke- "+kolom+ " nilainya adalah= "+cell);
                }
        }

                // Challenge

        // berikut adalah map untuk game
        // map yang sisa bagi 3 = 0 adalah
        // tempat enemy berada, hindari map itu
        // spawn -> nyatet letak koordinat musuh (x % 3 = 0).

    }



}
