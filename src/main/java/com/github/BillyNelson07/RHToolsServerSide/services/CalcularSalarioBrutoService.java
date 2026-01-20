package com.github.BillyNelson07.RHToolsServerSide.services;

import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

@Service
public class CalcularSalarioBrutoService {

    private Double salarioBase;

    private Double diasTrabalhados;

    public Double calcularSalarioBruto(Double salario, Double dias){

      return (salario / 30) * dias;

    };

}
