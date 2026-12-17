package bank.repository.impl;

import bank.model.Conta;
import bank.repository.ContaDAO;

import java.util.HashSet;
import java.util.Set;

public class ContaDAOImpl implements ContaDAO {

    // O hash set nao possui ordem e nem índice e não permite repetição -> o contrário do array list//
    public Set<Conta> listaConta = new HashSet<>();

    @Override
    public Set<Conta> getListAll() {
        return listaConta;
    }

    @Override
    public boolean update(Conta conta, String id) {
        Conta altera = get(id);
        if(altera != null) {
            altera.setNumero(conta.getNumero());
            altera.setSaldo(conta.getSaldo());
            return true;
        }

        return false;
    }

    @Override
    public void delete(String id) {
        Conta conta = get(id);
        if(conta != null) {
            listaConta.remove(conta);
        }
    }

    @Override
    public Conta get(String id) {
        for (Conta conta: listaConta){
            if (conta.getId().equals(id)) {
                return conta;
            }
        }
        return null;
    }

    @Override
    public void add(Conta conta) {
        listaConta.add(conta);
    }

    @Override
    public boolean exists(String s) {
        Conta existe = get(s);
        if(existe != null){
            return true;
        }
        return false;
    }
}
