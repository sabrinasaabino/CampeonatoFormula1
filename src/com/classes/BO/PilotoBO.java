package com.classes.BO;

import java.util.List;

import com.classes.DTO.Piloto;
import com.classes.DAO.PilotoDAO;

public class PilotoBO {

    private boolean validar(Piloto piloto) {

        if (piloto == null) {
            return false;
        }

        if (piloto.getNome() == null) {
            return false;
        }

        if (piloto.getNome().equals("")) {
            return false;
        }

        if (piloto.getNumero() <= 0) {
            return false;
        }

        if (piloto.getEquipe() == null) {
            return false;
        }

        if (piloto.getEquipe().getCodigo() <= 0) {
            return false;
        }

        return true;
    }

    public boolean inserir(Piloto piloto) {

        if (validar(piloto) != true) {
            return false;
        }

        if (existe(piloto) != true) {

            PilotoDAO pilotoDAO = new PilotoDAO();

            return pilotoDAO.inserir(piloto);
        }

        return false;
    }

    public boolean alterar(Piloto piloto) {

        if (validar(piloto) != true) {
            return false;
        }

        if (piloto.getCodigo() <= 0) {
            return false;
        }

        PilotoDAO pilotoDAO = new PilotoDAO();

        Piloto encontrado = pilotoDAO.procurarPorNumero(piloto);

        if (encontrado != null) {

            if (encontrado.getCodigo() != piloto.getCodigo()) {
                return false;
            }
        }

        return pilotoDAO.alterar(piloto);
    }

    public boolean excluir(Piloto piloto) {

        PilotoDAO pilotoDAO = new PilotoDAO();

        return pilotoDAO.excluir(piloto);
    }

    public Piloto procurarPorCodigo(Piloto piloto) {

        PilotoDAO pilotoDAO = new PilotoDAO();

        return pilotoDAO.procurarPorCodigo(piloto);
    }

    public Piloto procurarPorNumero(Piloto piloto) {

        PilotoDAO pilotoDAO = new PilotoDAO();

        return pilotoDAO.procurarPorNumero(piloto);
    }

    public boolean existe(Piloto piloto) {

        PilotoDAO pilotoDAO = new PilotoDAO();

        return pilotoDAO.existe(piloto);
    }

    public List<Piloto> pesquisarTodos() {

        PilotoDAO pilotoDAO = new PilotoDAO();

        return pilotoDAO.pesquisarTodos();
    }
}