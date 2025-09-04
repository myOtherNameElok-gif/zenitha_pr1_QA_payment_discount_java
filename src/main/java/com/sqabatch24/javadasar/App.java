package com.sqabatch24.javadasar;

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
        
        int[] nilaiHasilCopy = new int[5];
        nilaiHasilCopy[0] = nilai[0];
        

        System.out.println(nilai[3]);
        //System.out.println(nilai[12])); ERROR
        //System.out.println(nilai[-1]); ERROR
        System.out.println(nilai.length);

        System.out.println(nilaiHasilCopy[4]);


// P04/B
    }



}
