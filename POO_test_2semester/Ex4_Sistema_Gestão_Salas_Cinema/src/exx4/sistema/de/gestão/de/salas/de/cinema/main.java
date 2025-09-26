/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package exx4.sistema.de.gestão.de.salas.de.cinema;

/**
 *
 * @author Admin
 */
public class main {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {

        System.out.println("----------- Sistema de Gestao para Salas do Cinema ------------");
        SalaDeCinema s1 = new SalaDeCinema(10, 30, "2D");
        s1.ViewInfo();

    }

}
