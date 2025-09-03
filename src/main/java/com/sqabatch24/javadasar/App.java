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
        int todo = 0;
        int tasks = 10;
        while (todo <tasks) {
                System.out.println(todo);
                todo++;
                if (todo == 6){
                        break;
                }

        }
        System.out.println("==============================");

        int myTodo =0;
        int allTask = 20;

        while (myTodo < allTask){
                myTodo++;
                if (myTodo %4 ==0) {
                        continue;
                }
                System.out.println(myTodo);
        }
                
// P04/B
    }



}
