package com.classes.Main;

import com.classes.DTO.Veiculo;
import com.classes.DTO.Equipe;
import com.classes.BO.VeiculoBO;

public class MainTesteCadastroVeiculo {

    public static void main(String[] args) {

        VeiculoBO veiculoBO = new VeiculoBO();

        System.out.println("      --TESTE DE CADASTRO--");
        System.out.println("  ");

        Equipe equipe = new Equipe(4);

        Veiculo veiculo = new Veiculo(
                "Veiculo Teste POO", equipe);

        if (veiculoBO.inserir(veiculo)) {

            System.out.println("Veiculo inserido com sucesso.");

        } else {

            System.out.println("Erro ao inserir veiculo.");
            return;
        }

        veiculo = veiculoBO.procurarPorIdentificacao(veiculo);

        if (veiculo == null) {

            System.out.println("Veiculo nao encontrado.");
            return;
        }

        System.out.println(veiculo.toString());

        System.out.println("  ");
        System.out.println("      --TESTE DE DUPLICIDADE--");
        System.out.println("  ");

        Veiculo duplicado = new Veiculo(
                "Veiculo Teste POO", new Equipe(4));

        if (veiculoBO.inserir(duplicado)) {

            System.out.println("Falha no teste de duplicidade.");

        } else {

            System.out.println("Cadastro duplicado recusado.");
        }

        System.out.println("  ");
        System.out.println("      --TESTE DE ALTERACAO--");
        System.out.println("  ");

        veiculo.setIdentificacao("Veiculo Teste Alterado");

        if (veiculoBO.alterar(veiculo)) {

            System.out.println("Veiculo alterado com sucesso.");

            Veiculo alterado =
                    veiculoBO.procurarPorCodigo(veiculo);

            if (alterado != null) {

                System.out.println(alterado.toString());
            }

        } else {

            System.out.println("Erro ao alterar veiculo.");
        }

        System.out.println("  ");
        System.out.println("      --TESTE DE VINCULO--");
        System.out.println("  ");

        veiculo.setEquipe(new Equipe(2));

        if (veiculoBO.alterar(veiculo)) {

            System.out.println("Falha no teste de vinculo.");

        } else {

            System.out.println("Mudanca de equipe recusada.");
        }

        veiculo.setEquipe(new Equipe(4));

        System.out.println("  ");
        System.out.println("      --TESTE DE EXCLUSAO--");
        System.out.println("  ");

        if (veiculoBO.excluir(veiculo)) {

            System.out.println("Veiculo excluido com sucesso.");

        } else {

            System.out.println("Erro ao excluir veiculo.");
        }

    }
}