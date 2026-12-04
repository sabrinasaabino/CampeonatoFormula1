package com.classes.Main;

import java.util.List;

import com.classes.DTO.Piloto;
import com.classes.BO.PilotoBO;

public class MainPesquisarPilotos {

    public static void main(String[] args) {

        PilotoBO pilotoBO = new PilotoBO();

        System.out.println("       -PILOTOS CADASTRADOS- ");
        System.out.println("  ");

        List<Piloto> lista = pilotoBO.pesquisarTodos();

        if (lista == null) {

            System.out.println("Erro ao consultar pilotos.");
            return;
        }

        for (Piloto piloto : lista) {

            System.out.println("Codigo: " + piloto.getCodigo());

            System.out.println("Nome: " + piloto.getNome());

            System.out.println("Numero: " + piloto.getNumero());

            System.out.println("Equipe: "
                    + piloto.getEquipe().getDescricao());

            System.out.println("--------------------------------");
        }

        System.out.println("Total de pilotos: " + lista.size());

        System.out.println("  ");
        System.out.println("       -PESQUISA POR CODIGO-");
        System.out.println("  ");

        Piloto piloto = new Piloto(7);

        piloto = pilotoBO.procurarPorCodigo(piloto);

        if (piloto != null) {

            System.out.println(piloto.toString());

        } else {

            System.out.println("Piloto nao encontrado.");
        }

        System.out.println("  ");
        System.out.println("       -PESQUISA POR NUMERO-");
        System.out.println("  ");

        piloto = new Piloto();

        piloto.setNumero(16);

        piloto = pilotoBO.procurarPorNumero(piloto);

        if (piloto != null) {

            System.out.println(piloto.toString());

        } else {

            System.out.println("Piloto nao encontrado.");
        }

    }
}
