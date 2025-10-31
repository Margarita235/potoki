/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package ru.compactcode.pr4_galockina.Taks1;

/**
 *
 * @author student
 */
class Thread extends java.lang.Thread {
    private final String name;

    Thread(String name) {
        this.name = name;
    }

    @Override
    public void run() {
        for (int i = 1; i <= 3; i++) {
            System.out.println(name + " -> " + i);
            try {
                java.lang.Thread.sleep(300);
            } catch (InterruptedException e) {
                java.lang.Thread.currentThread().interrupt();
            }
        }
    }

    public static void main(String[] args) {
        new Thread("Поток-1").start();
        new Thread("Поток-2").start();
        new Thread("Поток-3").start();
    }
} 
    

