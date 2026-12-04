package com.classes.Main;

import java.util.List;

import com.classes.DTO.Corrida;
import com.classes.BO.CorridaBO;

public class MainPesquisarCorridas {

    public static void main(String[] args) {

        CorridaBO corridaBO = new CorridaBO();

        System.out.println("      --CORRIDAS CADASTRADAS--");
        System.out.println("  ");

        List<Corrida> lista = corridaBO.pesquisarTodos();

        if (lista == null) {

            System.out.println("Erro ao consultar corridas.");
            return;
        }

        if (lista.size() == 0) {

            System.out.println("Nenhuma corrida cadastrada.");
        }

        for (Corrida corrida : lista) {

            System.out.println("Codigo: "
                    + corrida.getCodigo());

            System.out.println("Etapa: "
                    + corrida.getEtapa());

            System.out.println("Data: "
                    + corrida.getDataCorrida());

            System.out.println("Campeonato: "
                    + corrida.getCampeonato().getDescricao());

            System.out.println("Temporada: "
                    + corrida.getCampeonato().getTemporada());

            System.out.println("Circuito: "
                    + corrida.getCircuito().getNome());

            System.out.println("Pais: "
                    + corrida.getCircuito().getPais());

            System.out.println("--------------------------------");
        }

        System.out.println("Total de corridas: " + lista.size());

    }
}
