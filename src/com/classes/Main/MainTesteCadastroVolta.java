package com.classes.Main;

import java.util.List;

import com.classes.DTO.Campeonato;
import com.classes.DTO.Circuito;
import com.classes.DTO.Corrida;
import com.classes.DTO.Piloto;
import com.classes.DTO.Veiculo;
import com.classes.DTO.Resultado;
import com.classes.DTO.Volta;

import com.classes.BO.CampeonatoBO;
import com.classes.BO.CircuitoBO;
import com.classes.BO.CorridaBO;
import com.classes.BO.PilotoBO;
import com.classes.BO.VeiculoBO;
import com.classes.BO.ResultadoBO;
import com.classes.BO.VoltaBO;

public class MainTesteCadastroVolta {

    public static void main(String[] args) {

        CampeonatoBO campeonatoBO = new CampeonatoBO();
        CircuitoBO circuitoBO = new CircuitoBO();
        CorridaBO corridaBO = new CorridaBO();
        PilotoBO pilotoBO = new PilotoBO();
        VeiculoBO veiculoBO = new VeiculoBO();
        ResultadoBO resultadoBO = new ResultadoBO();
        VoltaBO voltaBO = new VoltaBO();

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
                "Campeonato Teste Volta", 2026);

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
                "Circuito Teste Volta", "Brasil");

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
                "Veiculo Teste Volta", piloto.getEquipe());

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

        Resultado resultado = new Resultado(
                corrida, piloto, veiculo, 1, "CLASSIFICADO");

        if (resultadoBO.inserir(resultado) != true) {

            System.out.println("Erro ao cadastrar resultado.");
            return;
        }

        resultado =
                resultadoBO.procurarPorCorridaPiloto(resultado);

        if (resultado == null) {

            System.out.println("Resultado nao encontrado.");
            return;
        }

        System.out.println("Dados de teste preparados.");

        System.out.println("  ");
        System.out.println("      --TESTE DE CADASTRO--");
        System.out.println("  ");

        Volta volta = new Volta(resultado, 1, 85320);

        if (voltaBO.inserir(volta)) {

            System.out.println("Volta inserida com sucesso.");

        } else {

            System.out.println("Erro ao inserir volta.");
            return;
        }

        volta = voltaBO.procurarPorResultadoNumero(volta);

        if (volta == null) {

            System.out.println("Volta nao encontrada.");
            return;
        }

        System.out.println("Codigo: " + volta.getCodigo());

        System.out.println("Piloto: "
                + volta.getResultado().getPiloto().getNome());

        System.out.println("Numero: " + volta.getNumero());

        System.out.println("Tempo: "
                + volta.getTempoMs() + " ms");

        System.out.println("  ");
        System.out.println("      --TESTE DE DUPLICIDADE--");
        System.out.println("  ");

        Volta duplicada = new Volta(resultado, 1, 85000);

        if (voltaBO.inserir(duplicada)) {

            System.out.println("Falha no teste de duplicidade.");
            return;

        } else {

            System.out.println("Volta duplicada recusada.");
        }

        System.out.println("  ");
        System.out.println("      --TESTE DE VALIDACAO--");
        System.out.println("  ");

        Volta invalida = new Volta(resultado, 2, 0);

        if (voltaBO.inserir(invalida)) {

            System.out.println("Falha no teste de validacao.");
            return;

        } else {

            System.out.println("Tempo invalido recusado.");
        }

        System.out.println("  ");
        System.out.println("      --TESTE DE ALTERACAO--");
        System.out.println("  ");

        volta.setTempoMs(84200);

        if (voltaBO.alterar(volta)) {

            System.out.println("Volta alterada com sucesso.");

            Volta alterada =
                    voltaBO.procurarPorCodigo(volta);

            if (alterada != null) {

                System.out.println("Novo tempo: "
                        + alterada.getTempoMs() + " ms");
            }

        } else {

            System.out.println("Erro ao alterar volta.");
            return;
        }

        System.out.println("  ");
        System.out.println("      --VOLTAS DO RESULTADO--");
        System.out.println("  ");

        List<Volta> lista =
                voltaBO.pesquisarPorResultado(resultado);

        if (lista == null) {

            System.out.println("Erro ao consultar voltas.");
            return;
        }

        for (Volta obj : lista) {

            System.out.println("Volta: "
                    + obj.getNumero());

            System.out.println("Tempo: "
                    + obj.getTempoMs() + " ms");
        }

        System.out.println("Total de voltas: "
                + lista.size());

        System.out.println("  ");
        System.out.println("      --TESTE DE EXCLUSAO--");
        System.out.println("  ");

        if (voltaBO.excluir(volta)) {

            System.out.println("Volta excluida com sucesso.");

        } else {

            System.out.println("Erro ao excluir volta.");
            return;
        }

        System.out.println("  ");
        System.out.println("      --LIMPEZA DOS TESTES--");
        System.out.println("  ");

        if (resultadoBO.excluir(resultado)) {

            System.out.println("Resultado de teste excluido.");

        } else {

            System.out.println("Erro ao excluir resultado.");
            return;
        }

        if (veiculoBO.excluir(veiculo)) {

            System.out.println("Veiculo de teste excluido.");

        } else {

            System.out.println("Erro ao excluir veiculo.");
            return;
        }

        if (corridaBO.excluir(corrida)) {

            System.out.println("Corrida de teste excluida.");

        } else {

            System.out.println("Erro ao excluir corrida.");
            return;
        }

        if (circuitoBO.excluir(circuito)) {

            System.out.println("Circuito de teste excluido.");

        } else {

            System.out.println("Erro ao excluir circuito.");
            return;
        }

        if (campeonatoBO.excluir(campeonato)) {

            System.out.println("Campeonato de teste excluido.");

        } else {

            System.out.println("Erro ao excluir campeonato.");
            return;
        }

    }
}
