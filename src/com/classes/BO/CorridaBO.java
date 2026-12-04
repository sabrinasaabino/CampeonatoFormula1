package com.classes.BO;

import java.util.List;

import com.classes.DTO.Corrida;
import com.classes.DTO.Campeonato;
import com.classes.DAO.CorridaDAO;

public class CorridaBO {

    private boolean validar(Corrida corrida) {

        if (corrida == null) {
            return false;
        }

        if (corrida.getEtapa() <= 0) {
            return false;
        }

        if (corrida.getDataCorrida() == null) {
            return false;
        }

        if (corrida.getDataCorrida().equals("")) {
            return false;
        }

        if (corrida.getCampeonato() == null) {
            return false;
        }

        if (corrida.getCampeonato().getCodigo() <= 0) {
            return false;
        }

        if (corrida.getCircuito() == null) {
            return false;
        }

        if (corrida.getCircuito().getCodigo() <= 0) {
            return false;
        }

        return true;
    }

    public boolean inserir(Corrida corrida) {

        if (validar(corrida) != true) {
            return false;
        }

        if (existe(corrida) != true) {

            CorridaDAO corridaDAO = new CorridaDAO();

            return corridaDAO.inserir(corrida);
        }

        return false;
    }

    public boolean alterar(Corrida corrida) {

        if (validar(corrida) != true) {
            return false;
        }

        if (corrida.getCodigo() <= 0) {
            return false;
        }

        CorridaDAO corridaDAO = new CorridaDAO();

        Corrida original =
                corridaDAO.procurarPorCodigo(corrida);

        if (original == null) {
            return false;
        }

        if (original.getCampeonato().getCodigo()
                != corrida.getCampeonato().getCodigo()) {

            return false;
        }

        Corrida encontrada =
                corridaDAO.procurarPorEtapaCampeonato(corrida);

        if (encontrada != null) {

            if (encontrada.getCodigo() != corrida.getCodigo()) {

                return false;
            }
        }

        return corridaDAO.alterar(corrida);
    }

    public boolean excluir(Corrida corrida) {

        CorridaDAO corridaDAO = new CorridaDAO();

        return corridaDAO.excluir(corrida);
    }

    public Corrida procurarPorCodigo(Corrida corrida) {

        CorridaDAO corridaDAO = new CorridaDAO();

        return corridaDAO.procurarPorCodigo(corrida);
    }

    public Corrida procurarPorEtapaCampeonato(Corrida corrida) {

        CorridaDAO corridaDAO = new CorridaDAO();

        return corridaDAO.procurarPorEtapaCampeonato(corrida);
    }

    public boolean existe(Corrida corrida) {

        CorridaDAO corridaDAO = new CorridaDAO();

        return corridaDAO.existe(corrida);
    }

    public List<Corrida> pesquisarTodos() {

        CorridaDAO corridaDAO = new CorridaDAO();

        return corridaDAO.pesquisarTodos();
    }

    public List<Corrida> pesquisarPorCampeonato(
            Campeonato campeonato) {

        CorridaDAO corridaDAO = new CorridaDAO();

        return corridaDAO.pesquisarPorCampeonato(campeonato);
    }
}
