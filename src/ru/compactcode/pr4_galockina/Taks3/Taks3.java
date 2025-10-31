/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package ru.compactcode.pr4_galockina.Taks3;

import java.util.Scanner;

/**
 *
 * @author student
 */
class Taks3 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Задержка для потока 1 (мс): ");
        long d1 = scanner.nextLong();
        System.out.print("Задержка для потока 2 (мс): ");
        long d2 = scanner.nextLong();
        System.out.print("Задержка для потока 3 (мс): ");
        long d3 = scanner.nextLong();

        scanner.close();

        java.lang.Thread t1 = new java.lang.Thread(() -> {
            try {
                java.lang.Thread.sleep(d1);
                System.out.println("Поток 1 завершён");
            } catch (InterruptedException e) {
                java.lang.Thread.currentThread().interrupt();
            }
        });

        java.lang.Thread t2 = new java.lang.Thread(() -> {
            try {
                java.lang.Thread.sleep(d2);
                System.out.println("Поток 2 завершён");
            } catch (InterruptedException e) {
                java.lang.Thread.currentThread().interrupt();
            }
        });

        java.lang.Thread t3 = new java.lang.Thread(() -> {
            try {
                java.lang.Thread.sleep(d3);
                System.out.println("Поток 3 завершён");
            } catch (InterruptedException e) {
                java.lang.Thread.currentThread().interrupt();
            }
        });

        t1.start();
        t2.start();
        t3.start();

        try {
            t1.join();
            t2.join();
            t3.join();
            System.out.println("Все потоки завершены.");
        } catch (InterruptedException e) {
            java.lang.Thread.currentThread().interrupt();
        }
    }
}
    

