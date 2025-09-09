package com.sqabatch24.javadasar;

import java.nio.charset.Charset;
import java.util.Scanner;

/**
 * Hello world!
 *
 */
public class App 
{
    /*
    public static void main(String[] args) {
        /*
        Kendaraan motor = new Kendaraan();
        // new artinya buatkan objek dari kelas Kendaraan
        // nama objeknya itu motor
        //motor itu jenis/objeknya adalah kendaraan
        //ibaratnya, motor tipe datanya adalah KendaraanAir
        //oleh sebab itu sebelah krinya hars sama karena merupakan tipe data
        motor.setMerek("Hando");
        motor.setNopol("B 12345 ABC");
        motor.setHarga(8_000_000);

        String merek = motor.getMerek(); //nopol disini variabel
        String nopol = motor.getNopol(); //merk disini variabel
        int harga = motor.getHarga();

        System.out.println("Merek : " + merek);
        System.out.println("Nopol : " + nopol);
        System.out.println("Harga : " + harga);
*/

/*
        Product produk01 = new Product();
        produk01.setId("P001");
        produk01.setName("Produk 1");
        produk01.setPrice(2500);
        */
/*
        Product produk02 = new Product();
        produk02.setId("P002");
        produk02.setName("Produk 2");
        produk02.setPrice(10500);

        Product produk03 = new Product();
        produk03.setId("P003");
        produk03.setName("Produk 3");
        produk03.setPrice(94500);
*/

/* 
        Cart cart1 = new Cart();
        cart1.setProduct(produk01);
        cart1.setQuantity((byte) 2);
        cart1.setSubtotal();

 

        Cart cart2 = new Cart();
        cart2.setProduct(produk02);
        cart2.setQuantity((byte) 1);
        cart2.setSubtotal();

        Cart cart3 = new Cart();
        cart3.setProduct(produk03);
        cart3.setQuantity((byte) 5);
        cart3.setSubtotal();
*/
/*
        System.out.println(cart1.getProduct().getName());
        System.out.println("Harga: " + cart1.getProduct().getPrice());
        System.out.println("Quantity: " + cart1.getQuantity());
        System.out.println("Subtotal: " + cart1.getSubtotal());

        System.out.println(cart2.getProduct().getName());
        System.out.println("Harga: " + cart2.getProduct().getPrice());
        System.out.println("Quantity: " + cart2.getQuantity());
        System.out.println("Subtotal: " + cart2.getSubtotal());

        System.out.println(cart3.getProduct().getName());
        System.out.println("Harga: " + cart3.getProduct().getPrice());
        System.out.println("Quantity: " + cart3.getQuantity());
        System.out.println("Subtotal: " + cart3.getSubtotal());

        // quantity => keranjang belanja => object Cart
        // stock => punya produk

    }

*/



    public static void main(String[] args) {
        Product produk01 = new Product();
        produk01.setId("P001");
        produk01.setName("Produk 1");
        produk01.setPrice(25000);

        Product produk02 = new Product();
        produk02.setId("P002");
        produk02.setName("Produk 2");
        produk02.setPrice(10500);

        Product produk03 = new Product();
        produk03.setId("P003");
        produk03.setName("Produk 3");
        produk03.setPrice(94500);

        Cart[] carts = {
                new Cart(produk01, (byte) 2), // object cart 0
                new Cart(produk02, (byte) 1), // object cart 1
                new Cart(produk03, (byte) 5), // object cart 2
        };

        Payment paymentSummary = new Payment(carts);

        paymentSummary.summary();
    }



}
