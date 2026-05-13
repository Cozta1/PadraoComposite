package main.java;

public class Funcionario extends Membro {

    private String cargo;

    public Funcionario(String nome, String cargo) {
        super(nome);
        this.cargo = cargo;
    }

    public String getCargo() {
        return cargo;
    }

    public void setCargo(String cargo) {
        this.cargo = cargo;
    }

    public String getInfo() {
        return "Funcionário: " + this.getNome() + " - cargo: " + this.cargo + "\n";
    }
}
