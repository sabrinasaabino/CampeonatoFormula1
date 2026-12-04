package com.classes.Main;

import java.util.List;

import com.classes.DTO.Campeonato;
import com.classes.BO.CampeonatoBO;

public class MainPesquisarCampeonatos {

    public static void main(String[] args) {

        CampeonatoBO campeonatoBO = new CampeonatoBO();

        System.out.println("    --CAMPEONATOS CADASTRADOS--");
        System.out.println("  ");

        List<Campeonato> lista =
                campeonatoBO.pesquisarTodos();

        if (lista == null) {

            System.out.println("Erro ao consultar campeonatos.");
            return;
        }

        if (lista.size() == 0) {

            System.out.println("Nenhum campeonato cadastrado.");
        }

        for (Campeonato campeonato : lista) {

            System.out.println("Codigo: "
                    + campeonato.getCodigo());

            System.out.println("Descricao: "
                    + campeonato.getDescricao());

            System.out.println("Temporada: "
                    + campeonato.getTemporada());

            System.out.println("--------------------------------");
        }

        System.out.println("Total de campeonatos: "
                + lista.size());

    }
}
