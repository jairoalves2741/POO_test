/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package ex12.registro.de.funcionários.de.uma.empresa;

/**
 *
 * @author Admin
 */
public class main {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        System.out.println("----------- Registro de Funcionarios ----------");
        Funcionario f1 = new Funcionario("Jailson Pereira", "Operador de Caixa", 2000);
        f1.ViewInfo();
    }

}
