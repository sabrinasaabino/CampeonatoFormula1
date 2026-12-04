package com.classes.DAO;

import java.util.List;
import java.util.ArrayList;

import com.classes.DTO.Campeonato;
import com.classes.DTO.Corrida;
import com.classes.DTO.Resultado;
import com.classes.DTO.Volta;
import com.classes.DTO.Penalidade;

public class RelatorioDAO {

    public List<Corrida> pesquisarCorridas(
            Campeonato campeonato) {

        CorridaDAO corridaDAO = new CorridaDAO();

        return corridaDAO.pesquisarPorCampeonato(
                campeonato);
    }

    public List<Resultado> pesquisarResultados(
            Campeonato campeonato) {

        ResultadoDAO resultadoDAO = new ResultadoDAO();

        List<Resultado> todos =
                resultadoDAO.pesquisarTodos();

        if (todos == null) {
            return null;
        }

        List<Resultado> lista =
                new ArrayList<Resultado>();

        for (Resultado resultado : todos) {

            if (resultado.getCorrida()
                    .getCampeonato().getCodigo()
                    == campeonato.getCodigo()) {

                lista.add(resultado);
            }
        }

        return lista;
    }

    public List<Volta> pesquisarVoltas(
            Campeonato campeonato) {

        VoltaDAO voltaDAO = new VoltaDAO();

        List<Volta> todas =
                voltaDAO.pesquisarTodos();

        if (todas == null) {
            return null;
        }

        List<Volta> lista =
                new ArrayList<Volta>();

        for (Volta volta : todas) {

            if (volta.getResultado().getCorrida()
                    .getCampeonato().getCodigo()
                    == campeonato.getCodigo()) {

                lista.add(volta);
            }
        }

        return lista;
    }

    public List<Penalidade> pesquisarPenalidades(
            Campeonato campeonato) {

        PenalidadeDAO penalidadeDAO =
                new PenalidadeDAO();

        List<Penalidade> todas =
                penalidadeDAO.pesquisarTodos();

        if (todas == null) {
            return null;
        }

        List<Penalidade> lista =
                new ArrayList<Penalidade>();

        for (Penalidade penalidade : todas) {

            if (penalidade.getResultado().getCorrida()
                    .getCampeonato().getCodigo()
                    == campeonato.getCodigo()) {

                lista.add(penalidade);
            }
        }

        return lista;
    }
}
