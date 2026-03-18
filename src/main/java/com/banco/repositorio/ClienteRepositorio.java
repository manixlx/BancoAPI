package com.banco.repositorio;

import com.banco.model.Cliente;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class ClienteRepositorio {
    private List<Cliente> clientes = new ArrayList<>();
    private static long id = 1L;

    public List<Cliente> getClientes(){
        return clientes;
    }
    public Cliente guardarCliente (Cliente cliente){
        cliente.setId(id++);
        clientes.add(cliente);
        return cliente;
    }
}
