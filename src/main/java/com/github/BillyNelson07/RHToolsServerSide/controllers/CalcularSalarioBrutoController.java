package com.github.BillyNelson07.RHToolsServerSide.controllers;

import com.github.BillyNelson07.RHToolsServerSide.DTOs.CalculoSalarioBrutoDTO;
import com.github.BillyNelson07.RHToolsServerSide.services.CalcularSalarioBrutoService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/calculo-salario-bruto")
public class CalcularSalarioBrutoController {


    private final CalcularSalarioBrutoService calcularSalarioBrutoService;

    public CalcularSalarioBrutoController(CalcularSalarioBrutoService calcularSalarioBrutoService) {
        this.calcularSalarioBrutoService = calcularSalarioBrutoService;
    }

    @PostMapping
    public Double calcularSalarioBruto(@RequestBody CalculoSalarioBrutoDTO request){
        return calcularSalarioBrutoService.calcularSalarioBruto(request.salarioBase(), request.dias());
    }

}
