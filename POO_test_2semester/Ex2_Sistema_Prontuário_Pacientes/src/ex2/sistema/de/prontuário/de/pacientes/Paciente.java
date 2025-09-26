/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ex2.sistema.de.prontuário.de.pacientes;

/**
 *
 * @author Admin
 */

//Problema: 
//Um consultório médico precisa organizar as informações de seus pacientes de
//forma rápida e eficiente, registrando nome, idade e histórico de consultas.
public class Paciente {

    //attributes
    private String nome;
    private int idade;
    private String historico_consultas;

    //construct
    public Paciente(String nome, int idade, String historico_consultas) {
        this.nome = nome;
        this.idade = idade;
        this.historico_consultas = historico_consultas;
    }

    //access methods
    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public int getIdade() {
        return idade;
    }

    public void setIdade(int idade) {
        this.idade = idade;
    }

    public String getHistorico_consultas() {
        return historico_consultas;
    }

    public void setHistorico_consultas(String historico_consultas) {
        this.historico_consultas = historico_consultas;
    }

    //common method
    public void ViewInfo() {
        System.out.println("Nome: " + this.nome);
        System.out.println("Idade: " + this.idade);
        System.out.println("Historico de Consulta: " + this.historico_consultas);
    }
}

