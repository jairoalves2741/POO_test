/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ex1.sistema.de.gestão.de.biblioteca;

/**
 *
 * @author Admin
 */
//Problema: 
//Uma biblioteca precisa de um método para calcular o prazo de devolução de livros. 
//Esse prazo muda dependendo do tipo de usuário: um professor tem um tempo maior que um aluno ou um visitante.
public class Usuario {

    private String nome, tipoUsuario;

    public Usuario(String nome, String tipoUsuario) {
        this.nome = nome;
        this.tipoUsuario = tipoUsuario;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getTipoUsuario() {
        return tipoUsuario;
    }

    public void setTipoUsuario(String tipoUsuario) {
        this.tipoUsuario = tipoUsuario;
    }

    public void ViewInfo() {
        System.out.println("Nome: " + this.nome);
        System.out.println("Usuario: " + this.tipoUsuario);
    }

    public void PrazoDevolução() {
        if (tipoUsuario.equalsIgnoreCase("professor")) {
            System.out.println("Voce tem 30 dias para devolucao");
        } else if (tipoUsuario.equalsIgnoreCase("aluno")) {
            System.out.println("Voce tem 15 dias para devolucao");
        } else if (tipoUsuario.equalsIgnoreCase("visitante")) {
            System.out.println("Voce tem 7 dias para devolucao");
        } else {
            System.out.println("Usuario invalido");
        }
    }

}
