package com.classes.Main;

import java.util.List;

import com.classes.DTO.Campeonato;
import com.classes.DTO.Circuito;
import com.classes.DTO.Corrida;
import com.classes.DTO.Piloto;
import com.classes.DTO.Veiculo;
import com.classes.DTO.Resultado;

import com.classes.BO.CampeonatoBO;
import com.classes.BO.CircuitoBO;
import com.classes.BO.CorridaBO;
import com.classes.BO.PilotoBO;
import com.classes.BO.VeiculoBO;
import com.classes.BO.ResultadoBO;

public class MainTesteCadastroResultado {

    public static void main(String[] args) {

        CampeonatoBO campeonatoBO = new CampeonatoBO();
        CircuitoBO circuitoBO = new CircuitoBO();
        CorridaBO corridaBO = new CorridaBO();
        PilotoBO pilotoBO = new PilotoBO();
        VeiculoBO veiculoBO = new VeiculoBO();
        ResultadoBO resultadoBO = new ResultadoBO();

        System.out.println("     --PREPARACAO DOS DADOS--");
        System.out.println("  ");

        Piloto piloto = new Piloto();

        piloto.setNumero(16);

        piloto = pilotoBO.procurarPorNumero(piloto);

        if (piloto == null) {

            System.out.println("Piloto nao encontrado.");
            return;
        }

        Campeonato campeonato = new Campeonato(
                "Campeonato Teste Resultado", 2026);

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

        Circuito circuito = new Circuito(
                "Circuito Teste Resultado", "Brasil");

        if (circuitoBO.inserir(circuito) != true) {

            System.out.println("Erro ao cadastrar circuito.");
            return;
        }

        circuito = circuitoBO.procurarPorNomePais(circuito);

        if (circuito == null) {

            System.out.println("Circuito nao encontrado.");
            return;
        }

        Corrida corrida = new Corrida(
                1, "2026-03-08", campeonato, circuito);

        if (corridaBO.inserir(corrida) != true) {

            System.out.println("Erro ao cadastrar corrida.");
            return;
        }

        corrida =
                corridaBO.procurarPorEtapaCampeonato(corrida);

        if (corrida == null) {

            System.out.println("Corrida nao encontrada.");
            return;
        }

        Veiculo veiculo = new Veiculo(
                "Veiculo Teste Resultado", piloto.getEquipe());

        if (veiculoBO.inserir(veiculo) != true) {

            System.out.println("Erro ao cadastrar veiculo.");
            return;
        }

        veiculo =
                veiculoBO.procurarPorIdentificacao(veiculo);

        if (veiculo == null) {

            System.out.println("Veiculo nao encontrado.");
            return;
        }

        System.out.println("Dados de teste preparados.");

        System.out.println("  ");
        System.out.println("      --TESTE DE CADASTRO--");
        System.out.println("  ");

        Resultado resultado = new Resultado(
                corrida, piloto, veiculo, 1, "CLASSIFICADO");

        if (resultadoBO.inserir(resultado)) {

            System.out.println("Resultado inserido com sucesso.");

        } else {

            System.out.println("Erro ao inserir resultado.");
            return;
        }

        resultado =
                resultadoBO.procurarPorCorridaPiloto(resultado);

        if (resultado == null) {

            System.out.println("Resultado nao encontrado.");
            return;
        }

        System.out.println("Codigo: " + resultado.getCodigo());

        System.out.println("Piloto: "
                + resultado.getPiloto().getNome());

        System.out.println("Equipe: "
                + resultado.getVeiculo()
                .getEquipe().getDescricao());

        System.out.println("Posicao: " + resultado.getPosicao());

        System.out.println("Situacao: "
                + resultado.getSituacao());

        System.out.println("  ");
        System.out.println("      --TESTE DE DUPLICIDADE--");
        System.out.println("  ");

        Resultado duplicado = new Resultado(
                corrida, piloto, veiculo, 2, "CLASSIFICADO");

        if (resultadoBO.inserir(duplicado)) {

            System.out.println("Falha no teste de duplicidade.");
            return;

        } else {

            System.out.println("Resultado duplicado recusado.");
        }

        System.out.println("  ");
        System.out.println("      --TESTE DE VALIDACAO--");
        System.out.println("  ");

        Resultado invalido = new Resultado(
                corrida, piloto, veiculo, 0, "CLASSIFICADO");

        if (resultadoBO.inserir(invalido)) {

            System.out.println("Falha no teste de validacao.");
            return;

        } else {

            System.out.println("Posicao invalida recusada.");
        }

        System.out.println("  ");
        System.out.println("      --TESTE DE ALTERACAO--");
        System.out.println("  ");

        resultado.setPosicao(0);
        resultado.setSituacao("ABANDONO");

        if (resultadoBO.alterar(resultado)) {

            System.out.println("Resultado alterado com sucesso.");

            Resultado alterado =
                    resultadoBO.procurarPorCodigo(resultado);

            if (alterado != null) {

                System.out.println("Piloto: "
                        + alterado.getPiloto().getNome());

                System.out.println("Posicao: "
                        + alterado.getPosicao());

                System.out.println("Situacao: "
                        + alterado.getSituacao());
            }

        } else {

            System.out.println("Erro ao alterar resultado.");
            return;
        }

        System.out.println("  ");
        System.out.println("      --RESULTADOS DA CORRIDA--");
        System.out.println("  ");

        List<Resultado> lista =
                resultadoBO.pesquisarPorCorrida(corrida);

        if (lista == null) {

            System.out.println("Erro ao consultar resultados.");
            return;
        }

        for (Resultado obj : lista) {

            System.out.println("Piloto: "
                    + obj.getPiloto().getNome());

            System.out.println("Posicao: "
                    + obj.getPosicao());

            System.out.println("Situacao: "
                    + obj.getSituacao());
        }

        System.out.println("Total de resultados: "
                + lista.size());

        System.out.println("  ");
        System.out.println("      --TESTE DE EXCLUSAO--");
        System.out.println("  ");

        if (resultadoBO.excluir(resultado)) {

            System.out.println("Resultado excluido com sucesso.");

        } else {

            System.out.println("Erro ao excluir resultado.");
            return;
        }

        System.out.println("  ");
        System.out.println("      --LIMPEZA DOS TESTES--");
        System.out.println("  ");

        if (veiculoBO.excluir(veiculo)) {

            System.out.println("Veiculo de teste excluido.");

        } else {

            System.out.println("Erro ao excluir veiculo.");
        }

        if (corridaBO.excluir(corrida)) {

            System.out.println("Corrida de teste excluida.");

        } else {

            System.out.println("Erro ao excluir corrida.");
        }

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
