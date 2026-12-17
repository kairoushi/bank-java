package bank.repository;


import bank.model.Funcionario;

import java.util.List;

public interface FuncionarioDAO extends GenericsInterface <Funcionario, String >{

    public List <Funcionario> getListAll();

}
