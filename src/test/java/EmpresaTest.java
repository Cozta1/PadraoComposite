package test.java;

import main.java.*;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class EmpresaTest {

    @Test
    void deveRetornarEstruturaEmpresa() {
        Departamento depto1 = new Departamento("Financeiro");

        Departamento depto2 = new Departamento("Tecnologia");
        Funcionario func21 = new Funcionario("Ana Silva", "Desenvolvedora");
        depto2.addMembro(func21);

        Departamento depto3 = new Departamento("Comercial");
        Funcionario func31 = new Funcionario("Carlos Rocha", "Vendedor");
        Funcionario func32 = new Funcionario("Beatriz Nunes", "Gerente Comercial");
        depto3.addMembro(func31);
        depto3.addMembro(func32);

        Departamento raiz = new Departamento("Empresa ABC");
        raiz.addMembro(depto1);
        raiz.addMembro(depto2);
        raiz.addMembro(depto3);

        Empresa empresa = new Empresa();
        empresa.setEstrutura(raiz);

        assertEquals("Departamento: Empresa ABC\n" +
                "Departamento: Financeiro\n" +
                "Departamento: Tecnologia\n" +
                "Funcionário: Ana Silva - cargo: Desenvolvedora\n" +
                "Departamento: Comercial\n" +
                "Funcionário: Carlos Rocha - cargo: Vendedor\n" +
                "Funcionário: Beatriz Nunes - cargo: Gerente Comercial\n", empresa.getEstrutura());
    }

    @Test
    void deveRetornarExcecaoEmpresaSemEstrutura() {
        try {
            Empresa empresa = new Empresa();
            empresa.getEstrutura();
            fail();
        }
        catch (NullPointerException e) {
            assertEquals("Empresa sem estrutura organizacional", e.getMessage());
        }
    }
}
