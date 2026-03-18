package com.banco.Servicio;

import com.banco.model.Cliente;
import com.banco.repositorio.ClienteRepositorio;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ClienteServicio {
    private final ClienteRepositorio clienteRepositorio;

    public ClienteServicio (ClienteRepositorio clienteRepositorio){
        this.clienteRepositorio = clienteRepositorio;
    }
    public List<Cliente> getClientes(){
        return clienteRepositorio.getClientes();
    }
    public Cliente guardarCliente(Cliente cliente){

        boolean validarEmail = cliente.getEmail().contains("@");

        if(!validarEmail){
            throw new RuntimeException("No valido, no contiene @");
        }

        return clienteRepositorio.guardarCliente(cliente);



    }
}
