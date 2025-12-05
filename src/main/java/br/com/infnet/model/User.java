package br.com.infnet.model;

public class User {
    private final String nome;
    private final String email;
    private final String cargo;

    public User(String nome, String email, String cargo) {
        this.nome = nome;
        this.email = email;
        this.cargo = cargo;
    }

    public User atualizarEmail(String email) {
        return new User(this.nome, email, this.cargo);
    }

    public User definirCargo(String cargo) {
        return new User(this.nome, this.email, cargo);
    }

    @Override
    public String toString() {
        return String.format("%s - %s, E-mail: %s", nome, cargo, email);
    }
}
