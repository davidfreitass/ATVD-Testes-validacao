package br.com.lanche;

public class Main {
    public static void main(String[] args) {

        Usuario usuario = new Usuario();

        usuario.setNome("David");
        usuario.setIdade(25);
        usuario.setEmail("david@teste.com");

        String resultado = usuario.cadastrarUsuario();

        System.out.println(resultado);
    }
}
