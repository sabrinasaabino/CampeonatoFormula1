package com.classes.Main;

import java.util.List;

import com.classes.DTO.Campeonato;
import com.classes.DTO.Circuito;
import com.classes.DTO.Corrida;
import com.classes.DTO.Piloto;
import com.classes.DTO.Veiculo;
import com.classes.DTO.Resultado;
import com.classes.DTO.Penalidade;

import com.classes.BO.CampeonatoBO;
import com.classes.BO.CircuitoBO;
import com.classes.BO.CorridaBO;
import com.classes.BO.PilotoBO;
import com.classes.BO.VeiculoBO;
import com.classes.BO.ResultadoBO;
import com.classes.BO.PenalidadeBO;

public class MainTesteCadastroPenalidade {

    public static void main(String[] args) {

        CampeonatoBO campeonatoBO = new CampeonatoBO();
        CircuitoBO circuitoBO = new CircuitoBO();
        CorridaBO corridaBO = new CorridaBO();
        PilotoBO pilotoBO = new PilotoBO();
        VeiculoBO veiculoBO = new VeiculoBO();
        ResultadoBO resultadoBO = new ResultadoBO();
        PenalidadeBO penalidadeBO = new PenalidadeBO();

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
                "Campeonato Teste Penalidade", 2026);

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
                "Circuito Teste Penalidade", "Brasil");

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
                "Veiculo Teste Penalidade", piloto.getEquipe());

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

        Penalidade penalidade = new Penalidade(
                resultado, "Exceder limites de pista", 5);

        if (penalidadeBO.inserir(penalidade)) {

            System.out.println("Penalidade inserida com sucesso.");

        } else {

            System.out.println("Erro ao inserir penalidade.");
            return;
        }

        List<Penalidade> lista =
                penalidadeBO.pesquisarPorResultado(resultado);

        if (lista == null || lista.size() != 1) {

            System.out.println("Erro ao recuperar penalidade.");
            return;
        }

        penalidade = lista.get(0);

        System.out.println("Codigo: "
                + penalidade.getCodigo());

        System.out.println("Piloto: "
                + penalidade.getResultado()
                .getPiloto().getNome());

        System.out.println("Descricao: "
                + penalidade.getDescricao());

        System.out.println("Segundos: "
                + penalidade.getSegundos());

        System.out.println("  ");
        System.out.println("      --TESTE DE VALIDACAO--");
        System.out.println("  ");

        Penalidade invalida = new Penalidade(
                resultado, "Penalidade invalida", -5);

        if (penalidadeBO.inserir(invalida)) {

            System.out.println("Falha no teste de validacao.");
            return;

        } else {

            System.out.println("Tempo negativo recusado.");
        }

        System.out.println("  ");
        System.out.println("      --TESTE DE ALTERACAO--");
        System.out.println("  ");

        penalidade.setDescricao("Causar colisao");

        penalidade.setSegundos(10);

        if (penalidadeBO.alterar(penalidade)) {

            System.out.println("Penalidade alterada com sucesso.");

            Penalidade alterada =
                    penalidadeBO.procurarPorCodigo(penalidade);

            if (alterada == null) {

                System.out.println("Penalidade nao encontrada.");
                return;
            }

            System.out.println("Descricao: "
                    + alterada.getDescricao());

            System.out.println("Segundos: "
                    + alterada.getSegundos());

        } else {

            System.out.println("Erro ao alterar penalidade.");
            return;
        }

        System.out.println("  ");
        System.out.println("    --MULTIPLAS PENALIDADES--");
        System.out.println("  ");

        Penalidade segunda = new Penalidade(
                resultado, "Causar colisao", 10);

        if (penalidadeBO.inserir(segunda) != true) {

            System.out.println("Erro ao inserir segunda penalidade.");
            return;
        }

        System.out.println("Segunda penalidade inserida.");

        lista = penalidadeBO.pesquisarPorResultado(resultado);

        if (lista == null || lista.size() != 2) {

            System.out.println("Erro ao consultar penalidades.");
            return;
        }

        int totalSegundos = 0;

        for (Penalidade obj : lista) {

            System.out.println("Codigo: "
                    + obj.getCodigo());

            System.out.println("Descricao: "
                    + obj.getDescricao());

            System.out.println("Segundos: "
                    + obj.getSegundos());

            totalSegundos =
                    totalSegundos + obj.getSegundos();

            System.out.println("--------------------------------");
        }

        System.out.println("Total de penalidades: "
                + lista.size());

        System.out.println("Soma dos segundos registrados: "
                + totalSegundos);

        System.out.println("  ");
        System.out.println("      --TESTE DE EXCLUSAO--");
        System.out.println("  ");

        for (Penalidade obj : lista) {

            if (penalidadeBO.excluir(obj)) {

                System.out.println(
                        "Penalidade excluida com sucesso.");

            } else {

                System.out.println("Erro ao excluir penalidade.");
                return;
            }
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
