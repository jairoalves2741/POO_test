/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package ex5.sistema.de.gestão.de.produtos.de.e.commerce;

/**
 *
 * @author Admin
 */
public class main {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        System.out.println("---------- Gestao de Produtos E-Commerce ------------");
        Produtos p1 = new Produtos("Smartphone", 1500.0, 100);
        p1.ViewInfo();
        System.out.println("-----------------------------------------------------");
        Produtos p2 = new Produtos("Televisao Smart 60in", 3000.0, 100);
        p2.ViewInfo();

    }

}
