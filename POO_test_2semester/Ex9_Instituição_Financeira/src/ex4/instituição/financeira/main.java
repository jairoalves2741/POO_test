/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package ex4.instituição.financeira;

/**
 *
 * @author Admin
 */
public class main {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        System.out.println("---------- INSTITUICAO FINANCEIRA ----------");
        ContaBancaria b1 = new ContaBancaria(1000, 1500, 2000);
        b1.ViewInfo();
        b1.verificarSaque();
        System.out.println("--------------------------------------------");
        ContaBancaria b2 = new ContaBancaria(1000, 1500, 3000);
        b2.ViewInfo();
        b2.verificarSaque();
    }

}
