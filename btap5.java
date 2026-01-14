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
public class btap5 {

    public static void main(String[] args) {
        Random rd = new Random();
        Scanner sc = new Scanner(System.in);
        int random = rd.nextInt(10) + 1;
        int nhapso;
        int dem = 0;
        do {
            System.out.println("nhap mot so 1-10: ");
            nhapso = sc.nextInt();
            dem++;
            if (nhapso != random) {
                System.out.println("nhap lai");
            }
        } while (nhapso != random);
        System.out.println("da nhap dung");
        System.out.println("so ngau nhien la: " + random);
        System.out.println("ban da nhap " + dem + " lan");
    }
}
