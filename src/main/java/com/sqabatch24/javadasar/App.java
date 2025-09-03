package com.sqabatch24.javadasar;

/**
 * Hello world!
 *
 */
public class App 
{

   //public static void main( String[] args )
    //{
        /*
        String variabel;
        variabel = "hello world2";
        System.out.println( variabel );


        int varibelKe2;
        variabelKe2 = 12;
        System.out.println( variabelKe2 );

        //membuat var dg tipe data bil.bulat(int)
        int umur;

        //mengisi nilai ke dlm var
        umur = 33;

        //membuat var lalu memberikan nilainya di awal 
        String nama = "Andika Hore";


        System.out.println("nama: "+ nama + " umur: "+ umur);

        int x = 10;
        int y = 2;

        System.out.println(x); 

        x = x+y; //ketimpa

        System.out.println(x);
*/

/*
        byte umur = 24;
        short data1 = 32000; //misal data2 receh kasir harga murah segini
        int dataInterger = 2_000_000; //
        long dataLong = 1_000_000_000;
        float dataFloat = 3.14f; //f itu prasyarat dari javanya
        double dataDouble = 3.14;

        char a = 65;
        System.out.println(a);
        
        a = 'A';
        System.out.println(a);
        
        boolean value1 = true;
        System.out.println(value1);

        String message = "A\"y\"amdu\'l\'u,\ttelur\r \bdu\blu?";
*/
/*
        Mobile mobil = new Mobile();
        mobil.harga = 1000000;
        ERROR
*/
        //(menaikkan tingkat presisi) konversi tipe data dari yang isi bola 2 dengan kapasitas 10
        

/*
        //HATI HATI konversi tipe data dari yang isi bola 10 dengan kapasitasnya hanya 2 HATI HATI DATA HILANG
        long l = 9223372036854775000l;
        int b = (int) l;
        //JANGAN COBA COBA CASTING SECARA MANUAL KALAU TIDAK URGENT.
        //kalau udah rawan, langsung ubah ke range kapasitas yang pasti aja
        System.out.println(b);

        float f = 3.324243532f;
        double d = 3.23442323445242;

        System.out.println("Default value f = "+f);
        System.out.println("Default value d = " + d);
        //buat apa presisi? misal game, presisi harus akurat. makin gede akurat, makin gede memorinya.
        //mata uang kita tidak pakai cent, tidak masalah. kecuali desimal, dollar.
        */

        /*
        int num = 5;
        //int y = 10*num++; //
        //System.out.println(y);

        int m= 10;
        m /= num; //m=m/num++
        System.out.println(m);

        boolean data1 = m == num*2;
        System.out.println(data1);
*/
/*
        System.out.print("Tessy");

        System.out.print("Wahyuni");

        System.out.print("Riwayati");

        System.out.print("Hartati");
*/

   // } 
   /* 
    public static void ifTanpaElse() {
        int umur = 30;

        if (umur >= 25) {
                System.out.println("Anda Keterima");

        }
        System.out.println("Terima Kasih");
    }

    public static void ifDenganElse() {
        int umur = 24;

        if (umur >=25) {
                System.out.println("Anda Keterima");

        } else {
                System.out.println("Coba Kembali");
        }
    }

    public static void elseIf() {
        int nilai = 70;

        if (nilai >=85){
                System.out.println("A");
        
        } else if(nilai >=70){
                System.out.println("B");
        } else if(nilai>=55){
                System.out.println("C");
        } else {
                System.out.println("UPS!!");
        }
    }

    public static void nestedIf(){
        String usernameFromUser = "andikabudi";
        String passwordFromUser = "passwordbudi";
        String roleFromUser = "staff";

        String usernameFromDB = "andikabudi";
        String passwordFromDB = "passwordbudi";
        String roleFromDB = "admin";

        if (usernameFromDB.equals(usernameFromUser)) {
            if (passwordFromDB.equals(passwordFromUser)) {
                if (roleFromDB.equals(roleFromUser)) {
                    System.out.println("Anda berhasil login");
                } else {
                    System.out.println("Permission denied! please try again!");
                }
            } else {
                System.out.println("Password anda salah");
            }
        } else {
            System.out.println("Username anda salah");
        }

    }

    public static void swither() {
        int nilai =1;
        
        switch (nilai){
                case 1:
                        System.out.println("1");
                        break;
                case 2:
                        System.out.println("2");
                        break;
                case 3:
                        System.out.println("3");
                        break;
                default:
                        System.out.println("ups");
                        break;

        }

    }*/

    public static boolean condition(int i) {
        int totalLoop = 5;
        return i <= totalLoop;
    }
    public static void main(String[] args) {
        // ifTanpaElse();
        //ifDenganElse();
        //elseIf();
        //nestedIf();
        //swither();
/* 
        int y= 40;
        int x = (y<=20) ? 1 : 0; //kalo bener 1 (kiri), kalo salah dikasih nilai 0 (kanan)
        System.out.println(x); */

        /*
        for  (int i = 0; i <=5; i++){
                System.out.println(i);
    } */
        for (int i = 0; condition(i); i++) { //HATI-HATI i++ ilang INFINITE LOOP
        }
                System.out.println(i); 

    }



}
