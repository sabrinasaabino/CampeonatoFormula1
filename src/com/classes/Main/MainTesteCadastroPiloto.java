package com.classes.Main;

import com.classes.DTO.Piloto;
import com.classes.DTO.Equipe;
import com.classes.BO.PilotoBO;

public class MainTesteCadastroPiloto {

    public static void main(String[] args) {

        PilotoBO pilotoBO = new PilotoBO();

        System.out.println("       --TESTE DE CADASTRO--");
        System.out.println("  ");

        Equipe equipe = new Equipe(4);

        Piloto piloto = new Piloto(
                "Piloto Teste POO", 99, equipe);

        if (pilotoBO.inserir(piloto)) {

            System.out.println("Piloto inserido com sucesso.");

        } else {

            System.out.println("Erro ao inserir piloto.");
            return;
        }

        piloto = pilotoBO.procurarPorNumero(piloto);

        if (piloto == null) {

            System.out.println("Piloto nao encontrado.");
            return;
        }

        System.out.println(piloto.toString());

        System.out.println("  ");
        System.out.println("       --TESTE DE DUPLICIDADE--");
        System.out.println("  ");

        Piloto duplicado = new Piloto(
                "Piloto Duplicado", 99, new Equipe(4));

        if (pilotoBO.inserir(duplicado)) {

            System.out.println("Falha no teste de duplicidade.");

        } else {

            System.out.println("Numero duplicado recusado.");
        }

        System.out.println("  ");
        System.out.println("       --TESTE DE ALTERACAO--");
        System.out.println("  ");

        piloto.setNome("Piloto Teste Alterado");

        piloto.setEquipe(new Equipe(2));

        if (pilotoBO.alterar(piloto)) {

            System.out.println("Piloto alterado com sucesso.");

            Piloto alterado =
                    pilotoBO.procurarPorCodigo(piloto);

            if (alterado != null) {

                System.out.println(alterado.toString());
            }

        } else {

            System.out.println("Erro ao alterar piloto.");
        }

        System.out.println("  ");
        System.out.println("       --TESTE DE EXCLUSAO--");
        System.out.println("  ");

        if (pilotoBO.excluir(piloto)) {

            System.out.println("Piloto excluido com sucesso.");

        } else {

            System.out.println("Erro ao excluir piloto.");
        }

    }
}
