package com.classes.Main;

import java.util.List;

import com.classes.DTO.Penalidade;
import com.classes.BO.PenalidadeBO;

public class MainPesquisarPenalidades {

    public static void main(String[] args) {

        PenalidadeBO penalidadeBO = new PenalidadeBO();

        System.out.println("    --PENALIDADES CADASTRADAS--");
        System.out.println("  ");

        List<Penalidade> lista =
                penalidadeBO.pesquisarTodos();

        if (lista == null) {

            System.out.println("Erro ao consultar penalidades.");
            return;
        }

        if (lista.size() == 0) {

            System.out.println("Nenhuma penalidade cadastrada.");
        }

        for (Penalidade penalidade : lista) {

            System.out.println("Codigo: "
                    + penalidade.getCodigo());

            System.out.println("Piloto: "
                    + penalidade.getResultado()
                    .getPiloto().getNome());

            System.out.println("Equipe: "
                    + penalidade.getResultado()
                    .getVeiculo().getEquipe()
                    .getDescricao());

            System.out.println("Etapa: "
                    + penalidade.getResultado()
                    .getCorrida().getEtapa());

            System.out.println("Circuito: "
                    + penalidade.getResultado()
                    .getCorrida().getCircuito().getNome());

            System.out.println("Penalidade: "
                    + penalidade.getDescricao());

            System.out.println("Segundos: "
                    + penalidade.getSegundos());

            System.out.println("--------------------------------");
        }

        System.out.println("Total de penalidades: "
                + lista.size());

    }
}
