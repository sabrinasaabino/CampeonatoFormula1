package com.classes.Main;

import java.util.List;

import com.classes.DTO.Resultado;
import com.classes.BO.ResultadoBO;

public class MainPesquisarResultados {

    public static void main(String[] args) {

        ResultadoBO resultadoBO = new ResultadoBO();

        System.out.println("     --RESULTADOS CADASTRADOS--");
        System.out.println("  ");

        List<Resultado> lista =
                resultadoBO.pesquisarTodos();

        if (lista == null) {

            System.out.println("Erro ao consultar resultados.");
            return;
        }

        if (lista.size() == 0) {

            System.out.println("Nenhum resultado cadastrado.");
        }

        for (Resultado resultado : lista) {

            System.out.println("Codigo: "
                    + resultado.getCodigo());

            System.out.println("Campeonato: "
                    + resultado.getCorrida()
                    .getCampeonato().getDescricao());

            System.out.println("Temporada: "
                    + resultado.getCorrida()
                    .getCampeonato().getTemporada());

            System.out.println("Etapa: "
                    + resultado.getCorrida().getEtapa());

            System.out.println("Circuito: "
                    + resultado.getCorrida()
                    .getCircuito().getNome());

            System.out.println("Piloto: "
                    + resultado.getPiloto().getNome());

            System.out.println("Equipe: "
                    + resultado.getVeiculo()
                    .getEquipe().getDescricao());

            System.out.println("Veiculo: "
                    + resultado.getVeiculo()
                    .getIdentificacao());

            System.out.println("Posicao: "
                    + resultado.getPosicao());

            System.out.println("Situacao: "
                    + resultado.getSituacao());

            System.out.println("--------------------------------");
        }

        System.out.println("Total de resultados: "
                + lista.size());

    }
}
