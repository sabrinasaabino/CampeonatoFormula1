package com.classes.Main;

import com.classes.DTO.Circuito;
import com.classes.BO.CircuitoBO;

public class MainTesteCadastroCircuito {

    public static void main(String[] args) {

        CircuitoBO circuitoBO = new CircuitoBO();

        System.out.println("       --TESTE DE CADASTRO--");
        System.out.println("  ");

        Circuito circuito =
                new Circuito("Circuito Teste POO", "Brasil");

        if (circuitoBO.inserir(circuito)) {

            System.out.println("Circuito inserido com sucesso.");

        } else {

            System.out.println("Erro ao inserir circuito.");
            return;
        }

        circuito =
                circuitoBO.procurarPorNomePais(circuito);

        if (circuito == null) {

            System.out.println("Circuito nao encontrado.");
            return;
        }

        System.out.println(circuito.toString());

        System.out.println("  ");
        System.out.println("       --TESTE DE DUPLICIDADE--");
        System.out.println("  ");

        Circuito duplicado =
                new Circuito("Circuito Teste POO", "Brasil");

        if (circuitoBO.inserir(duplicado)) {

            System.out.println("Falha no teste de duplicidade.");

        } else {

            System.out.println("Cadastro duplicado recusado.");
        }

        System.out.println("  ");
        System.out.println("       --TESTE DE VALIDACAO--");
        System.out.println("  ");

        Circuito invalido =
                new Circuito("", "Brasil");

        if (circuitoBO.inserir(invalido)) {

            System.out.println("Falha no teste de validacao.");

        } else {

            System.out.println("Circuito sem nome recusado.");
        }

        System.out.println("  ");
        System.out.println("       --TESTE DE ALTERACAO--");
        System.out.println("  ");

        circuito.setNome("Circuito Teste Alterado");

        circuito.setPais("Italia");

        if (circuitoBO.alterar(circuito)) {

            System.out.println("Circuito alterado com sucesso.");

            Circuito alterado =
                    circuitoBO.procurarPorCodigo(circuito);

            if (alterado != null) {

                System.out.println(alterado.toString());
            }

        } else {

            System.out.println("Erro ao alterar circuito.");
        }

        System.out.println("  ");
        System.out.println("       --TESTE DE EXCLUSAO--");
        System.out.println("  ");

        if (circuitoBO.excluir(circuito)) {

            System.out.println("Circuito excluido com sucesso.");

        } else {

            System.out.println("Erro ao excluir circuito.");
        }

    }
}
