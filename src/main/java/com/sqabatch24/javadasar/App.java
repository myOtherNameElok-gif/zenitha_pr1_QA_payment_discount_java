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
        * masukkan price: 99
         * ketik 99 untuk exit
         */

        int[] prices = new int[10];
        int index =0;
        int total = 0;

        while (index<prices.length){
                Scanner scanner = new Scanner(System.in);
                System.out.println("Harga barang ke-" + (index+1)+ "= ");

                int temp = scanner.nextInt();

                if(temp ==99){
                        break;
                }
                prices[index] = temp;
                index++;
        }

        for (int price: prices){
                total = total + price;
        }

        System.out.println("Total: "+total);


        






// P04/B
    }



}
