/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package exe10.sistema.de.gestão.de.contatos;

/**
 *
 * @author Admin
 */

//Problema: 
//Uma agenda de contatos precisa registrar informações de pessoas. 
//Crie uma classe para representar um contato e use métodos de acesso (getters e setters) 
//para manipular seus dados com segurança.
public class Contato {

    private String nome, telefone, email;

    public Contato(String nome, String telefone, String email) {
        this.nome = nome;
        this.telefone = telefone;
        this.email = email;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getTelefone() {
        return telefone;
    }

    public void setTelefone(String telefone) {
        this.telefone = telefone;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public void ViewInfo() {
        System.out.println("Nome: " + this.nome);
        System.out.println("Telefone: " + this.email);
        System.out.println("Email: " + this.telefone);

    }
}