package com.classes.Main;

import java.util.List;

import com.classes.DTO.Volta;
import com.classes.BO.VoltaBO;

public class MainPesquisarVoltas {

    public static void main(String[] args) {

        VoltaBO voltaBO = new VoltaBO();

        System.out.println("       --VOLTAS CADASTRADAS--");
        System.out.println("  ");

        List<Volta> lista = voltaBO.pesquisarTodos();

        if (lista == null) {

            System.out.println("Erro ao consultar voltas.");
            return;
        }

        if (lista.size() == 0) {

            System.out.println("Nenhuma volta cadastrada.");
        }

        for (Volta volta : lista) {

            System.out.println("Codigo: "
                    + volta.getCodigo());

            System.out.println("Piloto: "
                    + volta.getResultado()
                    .getPiloto().getNome());

            System.out.println("Equipe: "
                    + volta.getResultado()
                    .getVeiculo().getEquipe()
                    .getDescricao());

            System.out.println("Etapa: "
                    + volta.getResultado()
                    .getCorrida().getEtapa());

            System.out.println("Circuito: "
                    + volta.getResultado()
                    .getCorrida().getCircuito().getNome());

            System.out.println("Numero da volta: "
                    + volta.getNumero());

            System.out.println("Tempo: "
                    + volta.getTempoMs() + " ms");

            System.out.println("--------------------------------");
        }

        System.out.println("Total de voltas: "
                + lista.size());

    }
}