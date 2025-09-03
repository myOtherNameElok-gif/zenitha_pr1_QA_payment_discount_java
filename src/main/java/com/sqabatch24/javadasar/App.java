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

        int x = 0; //control variabel initializer

        while (x<=5) {
                System.out.println(x);
                x++;
        }

        int y = 0;


        while (condition(y)) {
                System.out.println("Y >= "+y);
                int n = 0;
                while (condition(n)) {
                        System.out.println("\tn => "+n);
                        n++;
                }
                y++;
        }
                
// P04/B
    }



}
