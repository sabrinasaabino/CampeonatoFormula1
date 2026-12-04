package com.classes.BO;

import java.util.List;

import com.classes.DTO.Circuito;
import com.classes.DAO.CircuitoDAO;

public class CircuitoBO {

    private boolean validar(Circuito circuito) {

        if (circuito == null) {
            return false;
        }

        if (circuito.getNome() == null) {
            return false;
        }

        if (circuito.getNome().equals("")) {
            return false;
        }

        if (circuito.getPais() == null) {
            return false;
        }

        if (circuito.getPais().equals("")) {
            return false;
        }

        return true;
    }

    public boolean inserir(Circuito circuito) {

        if (validar(circuito) != true) {
            return false;
        }

        if (existe(circuito) != true) {

            CircuitoDAO circuitoDAO = new CircuitoDAO();

            return circuitoDAO.inserir(circuito);
        }

        return false;
    }

    public boolean alterar(Circuito circuito) {

        if (validar(circuito) != true) {
            return false;
        }

        if (circuito.getCodigo() <= 0) {
            return false;
        }

        CircuitoDAO circuitoDAO = new CircuitoDAO();

        Circuito original =
                circuitoDAO.procurarPorCodigo(circuito);

        if (original == null) {
            return false;
        }

        Circuito encontrado =
                circuitoDAO.procurarPorNomePais(circuito);

        if (encontrado != null) {

            if (encontrado.getCodigo() != circuito.getCodigo()) {

                return false;
            }
        }

        return circuitoDAO.alterar(circuito);
    }

    public boolean excluir(Circuito circuito) {

        CircuitoDAO circuitoDAO = new CircuitoDAO();

        return circuitoDAO.excluir(circuito);
    }

    public Circuito procurarPorCodigo(Circuito circuito) {

        CircuitoDAO circuitoDAO = new CircuitoDAO();

        return circuitoDAO.procurarPorCodigo(circuito);
    }

    public Circuito procurarPorNomePais(Circuito circuito) {

        CircuitoDAO circuitoDAO = new CircuitoDAO();

        return circuitoDAO.procurarPorNomePais(circuito);
    }

    public boolean existe(Circuito circuito) {

        CircuitoDAO circuitoDAO = new CircuitoDAO();

        return circuitoDAO.existe(circuito);
    }

    public List<Circuito> pesquisarTodos() {

        CircuitoDAO circuitoDAO = new CircuitoDAO();

        return circuitoDAO.pesquisarTodos();
    }
}
