package br.com.lanche;

public class Usuario {

    private String nome;
    private int idade;
    private String email;

    public Usuario() {
    }

    public Usuario(String nome, int idade, String email) {
        this.nome = nome;
        this.idade = idade;
        this.email = email;
    }

    public String cadastrarUsuario() {

        if (nome == null) {
            return "Nome inválido";
        }

        if (nome.trim().isEmpty()) {
            return "Nome inválido";
        }

        if (idade <= 18) {
            return "Idade deve ser maior que 18";
        }

        if (email == null) {
            return "E-mail inválido";
        }

        if (!email.matches("^[\\w\\.-]+@[\\w\\.-]+\\.\\w+$")) {
            return "E-mail inválido";
        }

        return "Usuário cadastrado com sucesso";
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public void setIdade(int idade) {
        this.idade = idade;
    }

    public void setEmail(String email) {
        this.email = email;
    }
}
