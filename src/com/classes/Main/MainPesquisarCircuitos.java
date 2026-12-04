package com.classes.Main;

import java.util.List;

import com.classes.DTO.Circuito;
import com.classes.BO.CircuitoBO;

public class MainPesquisarCircuitos {

    public static void main(String[] args) {

        CircuitoBO circuitoBO = new CircuitoBO();

        System.out.println("      --CIRCUITOS CADASTRADOS--");
        System.out.println("  ");

        List<Circuito> lista =
                circuitoBO.pesquisarTodos();

        if (lista == null) {

            System.out.println("Erro ao consultar circuitos.");
            return;
        }

        if (lista.size() == 0) {

            System.out.println("Nenhum circuito cadastrado.");
        }

        for (Circuito circuito : lista) {

            System.out.println("Codigo: "
                    + circuito.getCodigo());

            System.out.println("Nome: "
                    + circuito.getNome());

            System.out.println("Pais: "
                    + circuito.getPais());

            System.out.println("--------------------------------");
        }

        System.out.println("Total de circuitos: "
                + lista.size());

    }
}
