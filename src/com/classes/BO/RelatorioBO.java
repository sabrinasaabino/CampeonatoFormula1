package com.classes.BO;

import java.util.ArrayList;
import java.util.List;

import com.classes.DTO.Campeonato;
import com.classes.DTO.Corrida;
import com.classes.DTO.Resultado;
import com.classes.DTO.Volta;
import com.classes.DTO.Penalidade;
import com.classes.DTO.Classificacao;

import com.classes.DAO.RelatorioDAO;

public class RelatorioBO {

    // ==========================================
    // CALCULO DE PONTOS
    // ==========================================

    private boolean classificado(Resultado resultado) {

        if (resultado.getPosicao() <= 0) {
            return false;
        }

        return resultado.getSituacao().equals("CLASSIFICADO")
                || resultado.getSituacao().equals("ABANDONO");
    }

    public int calcularPontos(Resultado resultado) {

        if (classificado(resultado) != true) {
            return 0;
        }

        int posicao = resultado.getPosicao();

        if (posicao == 1) {
            return 25;
        }

        if (posicao == 2) {
            return 18;
        }

        if (posicao == 3) {
            return 15;
        }

        if (posicao == 4) {
            return 12;
        }

        if (posicao == 5) {
            return 10;
        }

        if (posicao == 6) {
            return 8;
        }

        if (posicao == 7) {
            return 6;
        }

        if (posicao == 8) {
            return 4;
        }

        if (posicao == 9) {
            return 2;
        }

        if (posicao == 10) {
            return 1;
        }

        return 0;
    }

    // ==========================================
    // METODOS AUXILIARES
    // ==========================================

    private int obterCodigo(Resultado resultado,
            boolean equipe) {

        if (equipe) {

            return resultado.getVeiculo()
                    .getEquipe().getCodigo();
        }

        return resultado.getPiloto().getCodigo();
    }

    private String obterNome(Resultado resultado,
            boolean equipe) {

        if (equipe) {

            return resultado.getVeiculo()
                    .getEquipe().getDescricao();
        }

        return resultado.getPiloto().getNome();
    }

    private Classificacao procurarClassificacao(
            List<Classificacao> lista, int codigo) {

        for (Classificacao obj : lista) {

            if (obj.getCodigo() == codigo) {
                return obj;
            }
        }

        return null;
    }

    private List<Classificacao> montarClassificacao(
            List<Resultado> resultados, boolean equipe) {

        List<Classificacao> lista =
                new ArrayList<Classificacao>();

        for (Resultado resultado : resultados) {

            int codigo = obterCodigo(resultado, equipe);

            String nome = obterNome(resultado, equipe);

            Classificacao obj =
                    procurarClassificacao(lista, codigo);

            if (obj == null) {

                obj = new Classificacao(codigo, nome);

                lista.add(obj);
            }

            obj.setPontos(obj.getPontos()
                    + calcularPontos(resultado));

            if (classificado(resultado)) {

                if (resultado.getPosicao() == 1) {

                    obj.setVitorias(
                            obj.getVitorias() + 1);
                }

                if (resultado.getPosicao() <= 3) {

                    obj.setPodios(
                            obj.getPodios() + 1);
                }
            }

            if (resultado.getSituacao().equals("ABANDONO")) {

                obj.setAbandonos(
                        obj.getAbandonos() + 1);
            }
        }

        return lista;
    }

    // ==========================================
    // DESEMPATE E ORDENACAO
    // ==========================================

    private int contarPosicao(
            List<Resultado> resultados,
            int codigo, int posicao, boolean equipe) {

        int total = 0;

        for (Resultado resultado : resultados) {

            if (obterCodigo(resultado, equipe) == codigo
                    && classificado(resultado)
                    && resultado.getPosicao() == posicao) {

                total = total + 1;
            }
        }

        return total;
    }

    private int comparar(Classificacao a,
            Classificacao b,
            List<Resultado> resultados,
            boolean equipe, int modo) {

        // Modo 1: ranking por vitorias

        if (modo == 1) {

            if (a.getVitorias() != b.getVitorias()) {

                return a.getVitorias() - b.getVitorias();
            }

            if (a.getPodios() != b.getPodios()) {

                return a.getPodios() - b.getPodios();
            }
        }

        // Modo 2: ranking por podios

        if (modo == 2) {

            if (a.getPodios() != b.getPodios()) {

                return a.getPodios() - b.getPodios();
            }

            if (a.getVitorias() != b.getVitorias()) {

                return a.getVitorias() - b.getVitorias();
            }
        }

        // Modo 0: classificacao por pontos

        if (a.getPontos() != b.getPontos()) {

            return a.getPontos() - b.getPontos();
        }

        int maiorPosicao = 0;

        for (Resultado resultado : resultados) {

            if (resultado.getPosicao() > maiorPosicao) {

                maiorPosicao = resultado.getPosicao();
            }
        }

        for (int posicao = 1;
                posicao <= maiorPosicao;
                posicao++) {

            int totalA = contarPosicao(
                    resultados, a.getCodigo(),
                    posicao, equipe);

            int totalB = contarPosicao(
                    resultados, b.getCodigo(),
                    posicao, equipe);

            if (totalA != totalB) {

                return totalA - totalB;
            }
        }

        return 0;
    }

    private void ordenar(
            List<Classificacao> lista,
            List<Resultado> resultados,
            boolean equipe, int modo) {

        for (int i = 0; i < lista.size(); i++) {

            for (int j = i + 1; j < lista.size(); j++) {

                Classificacao a = lista.get(i);

                Classificacao b = lista.get(j);

                if (comparar(b, a, resultados,
                        equipe, modo) > 0) {

                    lista.set(i, b);

                    lista.set(j, a);
                }
            }
        }
    }

    private void adicionarTitulo(
            List<String> saida, String titulo) {

        saida.add("");
        saida.add("========================================");
        saida.add(titulo);
        saida.add("========================================");
    }

    private void adicionarClassificacao(
            List<String> saida,
            List<Classificacao> lista,
            List<Resultado> resultados,
            boolean equipe, int modo) {

        ordenar(lista, resultados, equipe, modo);

        int colocacao = 0;

        for (int i = 0; i < lista.size(); i++) {

            Classificacao obj = lista.get(i);

            if (i == 0) {

                colocacao = 1;

            } else {

                Classificacao anterior =
                        lista.get(i - 1);

                if (comparar(anterior, obj,
                        resultados, equipe, modo) != 0) {

                    colocacao = i + 1;
                }
            }

            saida.add(colocacao + " - "
                    + obj.getNome()
                    + " | Pontos: " + obj.getPontos()
                    + " | Vitorias: " + obj.getVitorias()
                    + " | Podios: " + obj.getPodios());
        }
    }

    // ==========================================
    // RELATORIO 01 - CLASSIFICACAO GERAL
    // ==========================================

    private void relatorioClassificacao(
            List<String> saida,
            List<Resultado> resultados,
            List<Classificacao> pilotos,
            List<Classificacao> equipes) {

        adicionarTitulo(saida,
                "01 - CLASSIFICACAO GERAL");

        saida.add("");
        saida.add("-- PILOTOS --");

        adicionarClassificacao(saida, pilotos,
                resultados, false, 0);

        saida.add("");
        saida.add("-- CONSTRUTORES --");

        adicionarClassificacao(saida, equipes,
                resultados, true, 0);
    }

    // ==========================================
    // RELATORIO 02 - VITORIAS E PODIOS
    // ==========================================

    private void relatorioVitoriasPodios(
            List<String> saida,
            List<Resultado> resultados) {

        adicionarTitulo(saida,
                "02 - RANKING DE VITORIAS E PODIOS");

        List<Classificacao> lista =
                montarClassificacao(resultados, false);

        saida.add("");
        saida.add("-- RANKING DE VITORIAS --");

        adicionarClassificacao(saida, lista,
                resultados, false, 1);

        saida.add("");
        saida.add("-- RANKING DE PODIOS --");

        adicionarClassificacao(saida, lista,
                resultados, false, 2);
    }

    // ==========================================
    // RELATORIO 03 - MELHORES VOLTAS
    // ==========================================

    private String formatarTempo(int tempoMs) {

        int minutos = tempoMs / 60000;

        int segundos = (tempoMs % 60000) / 1000;

        int milissegundos = tempoMs % 1000;

        String textoSegundos = "" + segundos;

        String textoMs = "" + milissegundos;

        if (segundos < 10) {

            textoSegundos = "0" + segundos;
        }

        if (milissegundos < 100) {

            textoMs = "0" + milissegundos;
        }

        if (milissegundos < 10) {

            textoMs = "00" + milissegundos;
        }

        return minutos + ":"
                + textoSegundos + "." + textoMs;
    }

    private Volta procurarMelhorVolta(
            List<Volta> voltas, int codigo,
            boolean porCircuito) {

        Volta melhor = null;

        for (Volta volta : voltas) {

            Corrida corrida =
                    volta.getResultado().getCorrida();

            int codigoConsulta = corrida.getCodigo();

            if (porCircuito) {

                codigoConsulta =
                        corrida.getCircuito().getCodigo();
            }

            if (codigoConsulta == codigo
                    && volta.getTempoMs() > 0) {

                if (melhor == null) {

                    melhor = volta;

                } else {

                    if (volta.getTempoMs()
                            < melhor.getTempoMs()) {

                        melhor = volta;
                    }
                }
            }
        }

        return melhor;
    }

    private boolean circuitoRepetido(
            List<Corrida> corridas, int indice) {

        int codigo = corridas.get(indice)
                .getCircuito().getCodigo();

        for (int i = 0; i < indice; i++) {

            if (corridas.get(i).getCircuito().getCodigo()
                    == codigo) {

                return true;
            }
        }

        return false;
    }

    private void adicionarMelhorVolta(
            List<String> saida,
            String identificacao, Volta melhor) {

        saida.add("");
        saida.add(identificacao);

        if (melhor == null) {

            saida.add("Nenhuma volta registrada.");

        } else {

            saida.add("Piloto: "
                    + melhor.getResultado()
                    .getPiloto().getNome());

            saida.add("Equipe: "
                    + melhor.getResultado().getVeiculo()
                    .getEquipe().getDescricao());

            saida.add("Volta: " + melhor.getNumero());

            saida.add("Tempo: "
                    + formatarTempo(melhor.getTempoMs()));
        }
    }

    private void relatorioMelhoresVoltas(
            List<String> saida,
            List<Corrida> corridas,
            List<Volta> voltas) {

        adicionarTitulo(saida,
                "03 - MELHORES VOLTAS");

        saida.add("-- POR CORRIDA --");

        for (Corrida corrida : corridas) {

            Volta melhor = procurarMelhorVolta(
                    voltas, corrida.getCodigo(), false);

            adicionarMelhorVolta(saida,
                    "Etapa " + corrida.getEtapa()
                    + " - " + corrida.getCircuito().getNome(),
                    melhor);
        }

        saida.add("");
        saida.add("-- POR CIRCUITO --");

        for (int i = 0; i < corridas.size(); i++) {

            if (circuitoRepetido(corridas, i) != true) {

                Corrida corrida = corridas.get(i);

                Volta melhor = procurarMelhorVolta(
                        voltas,
                        corrida.getCircuito().getCodigo(),
                        true);

                adicionarMelhorVolta(saida,
                        corrida.getCircuito().getNome(),
                        melhor);
            }
        }
    }

    // ==========================================
    // RELATORIO 04 - ABANDONOS E PENALIDADES
    // ==========================================

    private void relatorioAbandonosPenalidades(
            List<String> saida,
            List<Classificacao> pilotos,
            List<Penalidade> penalidades) {

        adicionarTitulo(saida,
                "04 - ABANDONOS E PENALIDADES");

        int totalAbandonos = 0;

        for (Classificacao piloto : pilotos) {

            int totalPenalidades = 0;

            for (Penalidade penalidade : penalidades) {

                if (penalidade.getResultado()
                        .getPiloto().getCodigo()
                        == piloto.getCodigo()) {

                    totalPenalidades =
                            totalPenalidades + 1;
                }
            }

            totalAbandonos = totalAbandonos
                    + piloto.getAbandonos();

            saida.add(piloto.getNome()
                    + " | Abandonos: "
                    + piloto.getAbandonos()
                    + " | Penalidades: "
                    + totalPenalidades);
        }

        saida.add("");
        saida.add("Total de abandonos: "
                + totalAbandonos);

        saida.add("Total de penalidades registradas: "
                + penalidades.size());

        saida.add("");
        saida.add("-- DETALHAMENTO DAS PENALIDADES --");

        for (Penalidade penalidade : penalidades) {

            saida.add("Etapa "
                    + penalidade.getResultado()
                    .getCorrida().getEtapa()
                    + " | "
                    + penalidade.getResultado()
                    .getPiloto().getNome()
                    + " | "
                    + penalidade.getDescricao()
                    + " | Segundos registrados: "
                    + penalidade.getSegundos());
        }
    }

    // ==========================================
    // RELATORIO 05 - DESEMPENHO POR CIRCUITO
    // ==========================================

    private void relatorioDesempenhoCircuito(
            List<String> saida,
            List<Corrida> corridas,
            List<Resultado> resultados) {

        adicionarTitulo(saida,
                "05 - DESEMPENHO POR CIRCUITO");

        for (int i = 0; i < corridas.size(); i++) {

            if (circuitoRepetido(corridas, i) != true) {

                Corrida corrida = corridas.get(i);

                int codigo = corrida.getCircuito()
                        .getCodigo();

                List<Resultado> lista =
                        new ArrayList<Resultado>();

                for (Resultado resultado : resultados) {

                    if (resultado.getCorrida()
                            .getCircuito().getCodigo()
                            == codigo) {

                        lista.add(resultado);
                    }
                }

                saida.add("");
                saida.add("--------------------------------");
                saida.add("Circuito: "
                        + corrida.getCircuito().getNome());

                saida.add("Pais: "
                        + corrida.getCircuito().getPais());

                List<Classificacao> pilotos =
                        montarClassificacao(lista, false);

                List<Classificacao> equipes =
                        montarClassificacao(lista, true);

                saida.add("");
                saida.add("-- PILOTOS --");

                adicionarClassificacao(saida, pilotos,
                        lista, false, 0);

                saida.add("");
                saida.add("-- EQUIPES --");

                adicionarClassificacao(saida, equipes,
                        lista, true, 0);
            }
        }
    }

    // ==========================================
    // RELATORIO 06 - EVOLUCAO DOS PONTOS
    // ==========================================

    private void adicionarEvolucao(
            List<String> saida,
            List<Classificacao> lista,
            List<Corrida> corridas,
            List<Resultado> resultados,
            boolean equipe) {

        String cabecalho = "Nome";

        for (Corrida corrida : corridas) {

            cabecalho = cabecalho
                    + " | Etapa " + corrida.getEtapa();
        }

        saida.add(cabecalho);

        for (Classificacao obj : lista) {

            int acumulado = 0;

            String linha = obj.getNome();

            for (Corrida corrida : corridas) {

                int pontosEtapa = 0;

                for (Resultado resultado : resultados) {

                    if (resultado.getCorrida().getCodigo()
                            == corrida.getCodigo()
                            && obterCodigo(resultado, equipe)
                            == obj.getCodigo()) {

                        pontosEtapa = pontosEtapa
                                + calcularPontos(resultado);
                    }
                }

                acumulado = acumulado + pontosEtapa;

                linha = linha + " | " + acumulado;
            }

            saida.add(linha);
        }
    }

    private void relatorioEvolucao(
            List<String> saida,
            List<Classificacao> pilotos,
            List<Classificacao> equipes,
            List<Corrida> corridas,
            List<Resultado> resultados) {

        adicionarTitulo(saida,
                "06 - EVOLUCAO DOS PONTOS");

        saida.add("");
        saida.add("-- PONTOS ACUMULADOS DOS PILOTOS --");

        adicionarEvolucao(saida, pilotos,
                corridas, resultados, false);

        saida.add("");
        saida.add("-- PONTOS ACUMULADOS DAS EQUIPES --");

        adicionarEvolucao(saida, equipes,
                corridas, resultados, true);
    }

    // ==========================================
    // GERACAO DOS RELATORIOS
    // ==========================================

    public List<String> gerarRelatorios(
            Campeonato campeonato) {

        if (campeonato == null) {
            return null;
        }

        if (campeonato.getCodigo() <= 0) {
            return null;
        }

        RelatorioDAO relatorioDAO = new RelatorioDAO();

        List<Corrida> corridas =
                relatorioDAO.pesquisarCorridas(campeonato);

        List<Resultado> resultados =
                relatorioDAO.pesquisarResultados(campeonato);

        List<Volta> voltas =
                relatorioDAO.pesquisarVoltas(campeonato);

        List<Penalidade> penalidades =
                relatorioDAO.pesquisarPenalidades(campeonato);

        if (corridas == null || resultados == null
                || voltas == null || penalidades == null) {

            return null;
        }

        List<String> saida = new ArrayList<String>();

        adicionarTitulo(saida,
                "F1 MANAGER - RELATORIOS");

        saida.add("Campeonato: "
                + campeonato.getDescricao());

        saida.add("Temporada: "
                + campeonato.getTemporada());

        saida.add("Corridas cadastradas: "
                + corridas.size());

        saida.add("Resultados registrados: "
                + resultados.size());

        saida.add("Voltas registradas: "
                + voltas.size());

        saida.add("Penalidades registradas: "
                + penalidades.size());

        saida.add("Classificacao parcial - sem Sprint.");

        if (resultados.size() == 0) {

            saida.add("Nenhum resultado cadastrado.");

            return saida;
        }

        List<Classificacao> pilotos =
                montarClassificacao(resultados, false);

        List<Classificacao> equipes =
                montarClassificacao(resultados, true);

        relatorioClassificacao(saida, resultados,
                pilotos, equipes);

        relatorioVitoriasPodios(saida, resultados);

        relatorioMelhoresVoltas(saida, corridas, voltas);

        relatorioAbandonosPenalidades(saida,
                pilotos, penalidades);

        relatorioDesempenhoCircuito(saida,
                corridas, resultados);

        relatorioEvolucao(saida, pilotos,
                equipes, corridas, resultados);

        adicionarTitulo(saida,
                "FIM DOS RELATORIOS");

        return saida;
    }
}