package com.classes.Main;

import com.classes.DTO.Campeonato;
import com.classes.BO.CampeonatoBO;

public class MainTesteCadastroCampeonato {

    public static void main(String[] args) {

        CampeonatoBO campeonatoBO = new CampeonatoBO();

        System.out.println("       --TESTE DE CADASTRO--");
        System.out.println("  ");

        Campeonato campeonato =
                new Campeonato("Campeonato Teste POO", 2026);

        if (campeonatoBO.inserir(campeonato)) {

            System.out.println("Campeonato inserido com sucesso.");

        } else {

            System.out.println("Erro ao inserir campeonato.");
            return;
        }

        campeonato =
                campeonatoBO.procurarPorDescricaoTemporada(
                        campeonato);

        if (campeonato == null) {

            System.out.println("Campeonato nao encontrado.");
            return;
        }

        System.out.println(campeonato.toString());

        System.out.println("  ");
        System.out.println("       --TESTE DE DUPLICIDADE--");
        System.out.println("  ");

        Campeonato duplicado =
                new Campeonato("Campeonato Teste POO", 2026);

        if (campeonatoBO.inserir(duplicado)) {

            System.out.println("Falha no teste de duplicidade.");

        } else {

            System.out.println("Cadastro duplicado recusado.");
        }

        System.out.println("  ");
        System.out.println("       --TESTE DE ALTERACAO--");
        System.out.println("  ");

        campeonato.setDescricao("Campeonato Teste Alterado");

        campeonato.setTemporada(2027);

        if (campeonatoBO.alterar(campeonato)) {

            System.out.println("Campeonato alterado com sucesso.");

            Campeonato alterado =
                    campeonatoBO.procurarPorCodigo(campeonato);

            if (alterado != null) {

                System.out.println(alterado.toString());
            }

        } else {

            System.out.println("Erro ao alterar campeonato.");
        }

        System.out.println("  ");
        System.out.println("       --TESTE DE EXCLUSAO--");
        System.out.println("  ");

        if (campeonatoBO.excluir(campeonato)) {

            System.out.println("Campeonato excluido com sucesso.");

        } else {

            System.out.println("Erro ao excluir campeonato.");
        }

    }
}
