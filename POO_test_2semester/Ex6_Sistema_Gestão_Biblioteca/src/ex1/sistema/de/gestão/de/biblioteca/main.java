/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package ex1.sistema.de.gestão.de.biblioteca;

/**
 *
 * @author Admin
 */
public class main {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        System.out.println("---------- GESTAO DE BIBLIOTECA -----------");
        Professor p1 = new Professor("Marco Tulio", "Professor");
        p1.ViewInfo();
        p1.PrazoDevolução();
        System.out.println("-------------------------------------------");
        Aluno a1 = new Aluno("Judas Tadeu", "Aluno");
        a1.ViewInfo();
        a1.PrazoDevolução();
        System.out.println("-------------------------------------------");
        Visitante v1 = new Visitante("Maria Fonseca", "Visitante");
        v1.ViewInfo();
        v1.PrazoDevolução();
    }
}
