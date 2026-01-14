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
public class btap6 {

    public static void main(String[] args) {
        Random rd = new Random();
        Scanner sc = new Scanner(System.in);
        int n = rd.nextInt(100) + 1;
        int a;
        do {
            System.out.println("nhap so doan: ");
            a = sc.nextInt();
            if (a > n) {
                System.out.println("nho hon");
            } else if (a < n) {
                System.out.println("lon hon");
            } else {
                System.out.println("da dung");
            }
        } while (a != n);
    }
}
