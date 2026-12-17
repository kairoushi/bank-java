package bank.repository;

import bank.model.Cliente;

import java.util.List;

public interface ClienteDAO extends GenericsInterface < Cliente,String > {

    public List<Cliente> getAll();
}
