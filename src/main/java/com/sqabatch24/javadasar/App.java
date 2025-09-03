package com.sqabatch24.javadasar;

/**
 * Hello world!
 *
 */
public class App 
{


    public static boolean condition(int i) {
        int totalLoop = 5;
        return i <= totalLoop;
    }
    public static void main(String[] args) {

        for (int i = 0; condition(i); i++) { //HATI-HATI i++ ilang, INFINITE LOOP
                System.out.println("Jumlah i- "+i); 
                for (int j=0; condition(j);j++){
                        System.out.println("\tJumlah j- "+j);
                }
        }
                
// P04/B
    }



}
