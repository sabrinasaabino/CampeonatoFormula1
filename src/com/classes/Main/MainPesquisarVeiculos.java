package com.classes.Main;

import java.util.List;

import com.classes.DTO.Veiculo;
import com.classes.BO.VeiculoBO;

public class MainPesquisarVeiculos {

    public static void main(String[] args) {

        VeiculoBO veiculoBO = new VeiculoBO();

        System.out.println("      --VEICULOS CADASTRADOS--");
        System.out.println("  ");

        List<Veiculo> lista = veiculoBO.pesquisarTodos();

        if (lista == null) {

            System.out.println("Erro ao consultar veiculos.");
            return;
        }

        if (lista.size() == 0) {

            System.out.println("Nenhum veiculo cadastrado.");
        }

        for (Veiculo veiculo : lista) {

            System.out.println("Codigo: "
                    + veiculo.getCodigo());

            System.out.println("Identificacao: "
                    + veiculo.getIdentificacao());

            System.out.println("Equipe: "
                    + veiculo.getEquipe().getDescricao());

            System.out.println("--------------------------------");
        }

        System.out.println("Total de veiculos: " + lista.size());

    }
}
