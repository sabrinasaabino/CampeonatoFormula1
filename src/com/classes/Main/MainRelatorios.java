package com.classes.Main;

import java.util.List;

import com.classes.DTO.Campeonato;

import com.classes.BO.CampeonatoBO;
import com.classes.BO.RelatorioBO;

public class MainRelatorios {

    public static void main(String[] args) {

        CampeonatoBO campeonatoBO = new CampeonatoBO();

        RelatorioBO relatorioBO = new RelatorioBO();

        Campeonato campeonato = new Campeonato(1);

        campeonato =
                campeonatoBO.procurarPorCodigo(campeonato);

        if (campeonato == null) {

            System.out.println("Campeonato nao encontrado.");

            return;
        }

        List<String> lista =
                relatorioBO.gerarRelatorios(campeonato);

        if (lista == null) {

            System.out.println("Erro ao gerar relatorios.");

            return;
        }

        for (String linha : lista) {

            System.out.println(linha);
        }
    }
}
