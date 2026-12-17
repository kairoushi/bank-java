package bank.repository.impl;

import bank.model.Funcionario;
import bank.repository.FuncionarioDAO;

import java.util.ArrayList;
import java.util.List;

public class FuncionarioDAOImpl implements FuncionarioDAO {

    // ArrayList possui ordem, possui índice e permite repetição > trabalha bem com o for //
    public List <Funcionario> database = new ArrayList<>();

    @Override
    public List<Funcionario> getListAll() {
        return this.database;
    }

    @Override
    public boolean update(Funcionario funcionario, String cpfCnpj) {
        Funcionario atualiza = get(cpfCnpj);
        if (atualiza != null) {
            int i = database.indexOf(atualiza);
            database.set(i,funcionario);
        }
        return false;
    }


    @Override
    public void delete(String cpfCnpj) {
        Funcionario encontrado = get(cpfCnpj);
        if (encontrado!= null) {
            database.remove(encontrado);
        }
        else{
            System.out.println("Esse funcionário não existe");
        }
    }

//privacidade retorno nome_variável (parâmetros) //
    @Override
    public Funcionario get(String cpfCnpj) {
        for(int i = 0; i < database.size(); i ++){
          if ( database.get(i).getCpfCnpj().equals(cpfCnpj)) {
              return database.get(i);
          }
        }
        return null;
    }

    @Override
    public void add(Funcionario funcionario) {
        database.add(funcionario);
    }

    @Override
    public boolean exists(String cpfCnpj) {
     Funcionario existe = get(cpfCnpj);
     if (existe !=null) {
         return true;
     }
            return false;
    }
}


