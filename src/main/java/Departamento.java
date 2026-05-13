package main.java;

import java.util.ArrayList;
import java.util.List;

public class Departamento extends Membro {

    private List<Membro> membros;

    public Departamento(String nome) {
        super(nome);
        this.membros = new ArrayList<Membro>();
    }

    public void addMembro(Membro membro) {
        this.membros.add(membro);
    }

    public String getInfo() {
        String saida = "";
        saida = "Departamento: " + this.getNome() + "\n";
        for (Membro membro : membros) {
            saida += membro.getInfo();
        }
        return saida;
    }
}
