package com.example.demo.controller;

import com.example.demo.model.Veiculo;
import com.example.demo.service.VeiculoService;
import com.example.demo.repository.VeiculoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController

@RequestMapping("veiculos")

public class VeiculoController {

    @Autowired

    private VeiculoService service;

    @PostMapping("/entrada")

    public ResponseEntity<Veiculo> registrarEntrada(@RequestBody Veiculo veiculo) {
        veiculo.setValor_hr(25.00);
        Veiculo veiculoRegistrado = service.registrarEntrada(veiculo);
        return new ResponseEntity<>(veiculoRegistrado, HttpStatus.CREATED);
    }

    @PutMapping("/saida/{id}")

    public ResponseEntity<Veiculo> registrarSaida(@PathVariable Long id) {

        try {
            Veiculo veiculoSaida = service.registrarSaida(id);
            return new ResponseEntity<>(veiculoSaida, HttpStatus.OK);

        }catch (RuntimeException e) {

            return new ResponseEntity<>(HttpStatus.NOT_FOUND);

        }
    }

    @GetMapping

    public ResponseEntity<List<Veiculo>> listarVeiculo() {

        List<Veiculo> veiculos = service.listarVeiculo();
        return new ResponseEntity<>(veiculos,HttpStatus.OK);

    }


}