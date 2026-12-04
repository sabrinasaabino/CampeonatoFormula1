package com.classes.Main;

import java.util.List;

import com.classes.BO.EquipeBO;
import com.classes.DTO.Equipe;

public class MainPesquisarEquipes {

    public static void main(String[] args) {

        EquipeBO equipeBO = new EquipeBO();

        System.out.println("       --EQUIPES CADASTRADAS--");
        System.out.println("  ");

        List<Equipe> lista = equipeBO.pesquisarTodos();

        if (lista == null) {

            System.out.println("Erro ao consultar equipes.");
            return;
        }

        for (Equipe equipe : lista) {

            System.out.println(equipe.toString());
        }

        System.out.println("Total de equipes: " + lista.size());

        System.out.println("  ");
        System.out.println("      --PESQUISA POR CODIGO--");
        System.out.println("  ");

        Equipe equipe = new Equipe(4);

        equipe = equipeBO.procurarPorCodigo(equipe);

        if (equipe != null) {

            System.out.println(equipe.toString());

        } else {

            System.out.println("Equipe nao encontrada.");
        }

        System.out.println("  ");
        System.out.println("     --PESQUISA POR DESCRICAO--");
        System.out.println("  ");

        equipe = new Equipe("McLaren");

        equipe = equipeBO.procurarPorDescricao(equipe);

        if (equipe != null) {

            System.out.println(equipe.toString());

        } else {

            System.out.println("Equipe nao encontrada.");
        }

        System.out.println("  ");
        System.out.println("      --VERIFICAR EXISTENCIA--");
        System.out.println("  ");

        equipe = new Equipe("Ferrari");

        if (equipeBO.existe(equipe)) {

            System.out.println("Ferrari ja esta cadastrada.");

        } else {

            System.out.println("Ferrari nao encontrada.");
        }

    }
}