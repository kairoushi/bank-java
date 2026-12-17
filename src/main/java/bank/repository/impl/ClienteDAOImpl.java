package bank.repository.impl;

import bank.model.Cliente;
import bank.repository.ClienteDAO;

import java.util.List;

public class ClienteDAOImpl implements ClienteDAO {
    @Override
    public List<Cliente> getAll() {
        return List.of();
    }

    @Override
    public boolean update(Cliente cliente, String cpfCnpj) {
        return false;
    }

    @Override
    public void delete(String cpfCnpj) {

    }

    @Override
    public Cliente get(String s) {
        return null;
    }

    @Override
    public void add(Cliente cliente) {

    }

    @Override
    public boolean exists(String s) {
        return false;
    }
}
