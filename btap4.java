/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package LEC_5;

import java.util.*;
import java.util.Scanner;

/**
 *
 * @author LENOVO
 */
public class btap4 {

    public static void main(String[] args) {
        Random rd = new Random();
        Double n = rd.nextDouble() * (100.0 - 1.0) + 1.0;
        System.out.println("So ngau nhien: " + n);
        Scanner sc = new Scanner(System.in);
        System.out.println("nhap vao so thuc: ");
        Double x = sc.nextDouble();
        if (x == n) {
            System.out.println(x + " = " + n);
        } else if (x < n) {
            System.out.println(x + " < " + n);
        } else {
            System.out.println(x + " > " + n);
        }
    }

}
