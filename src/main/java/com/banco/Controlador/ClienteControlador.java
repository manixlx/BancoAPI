package com.banco.Controlador;

import com.banco.Servicio.ClienteServicio;
import com.banco.model.Cliente;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
@RequestMapping("/clientes")
@RestController
@Slf4j
public class ClienteControlador {
    private final ClienteServicio clienteServicio;

    public ClienteControlador (ClienteServicio clienteServicio){
        this.clienteServicio = clienteServicio;
    }
    @GetMapping
    public ResponseEntity<List<Cliente>> getClientes(){
        return ResponseEntity.ok(clienteServicio.getClientes());
    }
    @PostMapping
    public ResponseEntity<Cliente> guardarCliente (@RequestBody Cliente cliente) {
        log.info ("Guardando cliente con nombre: " + cliente.getNombre());
        return new ResponseEntity<>(clienteServicio.guardarCliente(cliente ), HttpStatus.CREATED);
    }
}
