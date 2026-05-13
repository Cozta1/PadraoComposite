package main.java;

public class Empresa {

    private Membro estrutura;

    public void setEstrutura(Membro estrutura) {
        this.estrutura = estrutura;
    }

    public String getEstrutura() {
        if (this.estrutura == null) {
            throw new NullPointerException("Empresa sem estrutura organizacional");
        }
        return this.estrutura.getInfo();
    }
}
