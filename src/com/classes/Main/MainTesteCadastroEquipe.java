package com.classes.Main;

import com.classes.BO.EquipeBO;
import com.classes.DTO.Equipe;

public class MainTesteCadastroEquipe {

    public static void main(String[] args) {

        EquipeBO equipeBO = new EquipeBO();

        System.out.println("     --TESTE DE CADASTRO--");
        System.out.println("  ");

        Equipe equipe = new Equipe("Equipe Teste POO");

        if (equipeBO.inserir(equipe)) {

            System.out.println("Equipe inserida com sucesso.");

        } else {

            System.out.println("Erro ao inserir equipe.");
            return;
        }

        equipe = equipeBO.procurarPorDescricao(equipe);

        if (equipe == null) {

            System.out.println("Equipe nao encontrada.");
            return;
        }

        System.out.println(equipe.toString());

        System.out.println("  ");
        System.out.println("     --TESTE DE DUPLICIDADE--");
        System.out.println("  ");

        Equipe duplicada = new Equipe("Equipe Teste POO");

        if (equipeBO.inserir(duplicada)) {

            System.out.println("Falha no teste de duplicidade.");

        } else {

            System.out.println("Cadastro duplicado recusado.");
        }

        System.out.println("  ");
        System.out.println("     --TESTE DE ALTERACAO--");
        System.out.println("  ");

        equipe.setDescricao("Equipe Teste POO Alterada");

        if (equipeBO.alterar(equipe)) {

            System.out.println("Equipe alterada com sucesso.");

            Equipe alterada = equipeBO.procurarPorCodigo(equipe);

            if (alterada != null) {

                System.out.println(alterada.toString());
            }

        } else {

            System.out.println("Erro ao alterar equipe.");
        }

        System.out.println("  ");
        System.out.println("     --TESTE DE EXCLUSAO--");
        System.out.println("  ");

        if (equipeBO.excluir(equipe)) {

            System.out.println("Equipe excluida com sucesso.");

        } else {

            System.out.println("Erro ao excluir equipe.");
        }

    }
}
