package com.classes.BO;

import com.classes.DTO.Equipe;
import com.classes.DAO.EquipeDAO;
import java.util.List;

public class EquipeBO {

    public boolean inserir(Equipe equipe) {

        if (existe(equipe) != true) {

            EquipeDAO equipeDAO = new EquipeDAO();

            return equipeDAO.inserir(equipe);
        }

        return false;
    }

    public boolean alterar(Equipe equipe) {

        EquipeDAO equipeDAO = new EquipeDAO();

        return equipeDAO.alterar(equipe);
    }

    public boolean excluir(Equipe equipe) {

        EquipeDAO equipeDAO = new EquipeDAO();

        return equipeDAO.excluir(equipe);
    }

    public Equipe procurarPorCodigo(Equipe equipe) {

        EquipeDAO equipeDAO = new EquipeDAO();

        return equipeDAO.procurarPorCodigo(equipe);
    }

    public Equipe procurarPorDescricao(Equipe equipe) {

        EquipeDAO equipeDAO = new EquipeDAO();

        return equipeDAO.procurarPorDescricao(equipe);
    }

    public boolean existe(Equipe equipe) {

        EquipeDAO equipeDAO = new EquipeDAO();

        return equipeDAO.existe(equipe);
    }

    public List<Equipe> pesquisarTodos() {

        EquipeDAO equipeDAO = new EquipeDAO();

        return equipeDAO.pesquisarTodos();
    }
}
