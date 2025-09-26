/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package ex9.supermercado.online;

/**
 *
 * @author Admin
 */
public class main {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        System.out.println("---------- SUPERMERCADO ONLINE ----------");
        Produto p1 = new Produto("Agua", 2, 3);
        p1.ViewInfo();
        System.out.println("-----------------------------------------");
        Produto p2 = new Produto("Molho de tomate", 2.50, 5);
        p2.ViewInfo();
        System.out.println("-----------------------------------------");
        Produto p3 = new Produto("Leite integral", 4, 10);
        p3.ViewInfo();

    }

}
