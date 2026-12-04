package com.classes.Main;

import java.util.List;

import com.classes.DTO.Corrida;
import com.classes.DTO.Campeonato;
import com.classes.DTO.Circuito;

import com.classes.BO.CorridaBO;
import com.classes.BO.CampeonatoBO;
import com.classes.BO.CircuitoBO;

public class MainTesteCadastroCorrida {

    public static void main(String[] args) {

        CorridaBO corridaBO = new CorridaBO();

        CampeonatoBO campeonatoBO = new CampeonatoBO();

        CircuitoBO circuitoBO = new CircuitoBO();

        System.out.println("    --PREPARACAO DOS DADOS--");
        System.out.println("  ");

        Campeonato campeonato =
                new Campeonato("Campeonato Teste Corrida", 2026);

        if (campeonatoBO.inserir(campeonato) != true) {

            System.out.println("Erro ao cadastrar campeonato.");
            return;
        }

        campeonato =
                campeonatoBO.procurarPorDescricaoTemporada(
                        campeonato);

        if (campeonato == null) {

            System.out.println("Campeonato nao encontrado.");
            return;
        }

        System.out.println(campeonato.toString());

        Circuito circuito =
                new Circuito("Circuito Teste Corrida", "Brasil");

        if (circuitoBO.inserir(circuito) != true) {

            System.out.println("Erro ao cadastrar circuito.");
            return;
        }

        circuito =
                circuitoBO.procurarPorNomePais(circuito);

        if (circuito == null) {

            System.out.println("Circuito nao encontrado.");
            return;
        }

        System.out.println(circuito.toString());

        System.out.println("  ");
        System.out.println("      --TESTE DE CADASTRO--");
        System.out.println("  ");

        Corrida corrida = new Corrida(
                1, "2026-03-08", campeonato, circuito);

        if (corridaBO.inserir(corrida)) {

            System.out.println("Corrida inserida com sucesso.");

        } else {

            System.out.println("Erro ao inserir corrida.");
            return;
        }

        corrida =
                corridaBO.procurarPorEtapaCampeonato(corrida);

        if (corrida == null) {

            System.out.println("Corrida nao encontrada.");
            return;
        }

        System.out.println(corrida.toString());

        System.out.println("  ");
        System.out.println("      --TESTE DE DUPLICIDADE--");
        System.out.println("  ");

        Corrida duplicada = new Corrida(
                1, "2026-03-15", campeonato, circuito);

        if (corridaBO.inserir(duplicada)) {

            System.out.println("Falha no teste de duplicidade.");
            return;

        } else {

            System.out.println("Etapa duplicada recusada.");
        }

        System.out.println("  ");
        System.out.println("      --TESTE DE VALIDACAO--");
        System.out.println("  ");

        Corrida invalida = new Corrida(
                0, "2026-03-08", campeonato, circuito);

        if (corridaBO.inserir(invalida)) {

            System.out.println("Falha no teste de validacao.");
            return;

        } else {

            System.out.println("Etapa invalida recusada.");
        }

        System.out.println("  ");
        System.out.println("      --TESTE DE ALTERACAO--");
        System.out.println("  ");

        corrida.setEtapa(2);

        corrida.setDataCorrida("2026-03-15");

        if (corridaBO.alterar(corrida)) {

            System.out.println("Corrida alterada com sucesso.");

            Corrida alterada =
                    corridaBO.procurarPorCodigo(corrida);

            if (alterada != null) {

                System.out.println(alterada.toString());
            }

        } else {

            System.out.println("Erro ao alterar corrida.");
            return;
        }

        System.out.println("  ");
        System.out.println("    --CORRIDAS DO CAMPEONATO--");
        System.out.println("  ");

        List<Corrida> lista =
                corridaBO.pesquisarPorCampeonato(campeonato);

        if (lista != null) {

            for (Corrida obj : lista) {

                System.out.println("Etapa: " + obj.getEtapa());

                System.out.println("Data: "
                        + obj.getDataCorrida());

                System.out.println("Circuito: "
                        + obj.getCircuito().getNome());
            }

            System.out.println("Total de corridas: "
                    + lista.size());

        } else {

            System.out.println("Erro ao consultar corridas.");
            return;
        }

        System.out.println("  ");
        System.out.println("      --TESTE DE EXCLUSAO--");
        System.out.println("  ");

        if (corridaBO.excluir(corrida)) {

            System.out.println("Corrida excluida com sucesso.");

        } else {

            System.out.println("Erro ao excluir corrida.");
            return;
        }

        System.out.println("  ");
        System.out.println("     --LIMPEZA DOS TESTES--");
        System.out.println("  ");

        if (circuitoBO.excluir(circuito)) {

            System.out.println("Circuito de teste excluido.");

        } else {

            System.out.println("Erro ao excluir circuito.");
        }

        if (campeonatoBO.excluir(campeonato)) {

            System.out.println("Campeonato de teste excluido.");

        } else {

            System.out.println("Erro ao excluir campeonato.");
        }

    }
}
