/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package ex2.sistema.de.prontuário.de.pacientes;

/**
 *
 * @author Admin
 */
public class main {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        System.out.println("----------- Sistema de Prontuario dos pacientes ----------");
        //intanciação
        Paciente p1 = new Paciente("Marluce Dias", 30, "A paciente em sua ultima consulta relatou dores fortes de cabeca, e o estomago doendo.");
        p1.ViewInfo();

    }

}
