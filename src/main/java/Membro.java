package main.java;

public abstract class Membro {

    private String nome;

    public Membro(String nome) {
        this.nome = nome;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public abstract String getInfo();
}
