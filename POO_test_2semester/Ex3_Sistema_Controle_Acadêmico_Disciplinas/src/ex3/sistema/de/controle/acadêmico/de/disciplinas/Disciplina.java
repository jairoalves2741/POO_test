/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ex3.sistema.de.controle.acadêmico.de.disciplinas;

/**
 *
 * @author Admin
 */
//Problema:
//Uma escola precisa registrar e controlar as disciplinas oferecidas, 
//incluindo o nome, a carga horária e o professor responsável por cada uma
public class Disciplina {

    //attributes
    private String nome;
    private int CargaHoraria;
    private String ProfessorResponsavel;

    //construct
    public Disciplina(String nome, int CargaHoraria, String ProfessorResponsavel) {
        this.nome = nome;
        this.CargaHoraria = CargaHoraria;
        this.ProfessorResponsavel = ProfessorResponsavel;
    }

    //access methods
    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public int getCargaHoraria() {
        return CargaHoraria;
    }

    public void setCargaHoraria(int CargaHoraria) {
        this.CargaHoraria = CargaHoraria;
    }

    public String getProfessorResponsavel() {
        return ProfessorResponsavel;
    }

    public void setProfessorResponsavel(String ProfessorResponsavel) {
        this.ProfessorResponsavel = ProfessorResponsavel;
    }

    //common method
    public void ViewInfo() {
        System.out.println("Nome da Disciplina: " + this.nome);
        System.out.println("Carga Horaria: " + this.CargaHoraria + "hrs");
        System.out.println("Professor(a): " + this.ProfessorResponsavel);
    }

}
