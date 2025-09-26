/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package ex3.sistema.de.controle.acadêmico.de.disciplinas;

/**
 *
 * @author Admin
 */
public class main {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {

        //criando objetos
        System.out.println("---------- PRIMEIRA MATERIA ------=-----");
        Disciplina d1 = new Disciplina("Matematica", 1024, "Arnaldo Reis");
        d1.ViewInfo();

        System.out.println("---------- SEGUNDA MATERIA ---------- ");
        Disciplina d2 = new Disciplina("Portugues", 1024, "Rebeca Furlan");
        d2.ViewInfo();

        System.out.println("---------- TERCEIRA MATERIA ---------- ");
        Disciplina d3 = new Disciplina("Historia", 1024, "Palloma Sousa");
        d3.ViewInfo();

    }

}
