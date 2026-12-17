package bank.repository;


import bank.model.Conta;

import java.util.Set;

public interface ContaDAO extends GenericsInterface <Conta, String> {

    public Set<Conta> getListAll();
}
