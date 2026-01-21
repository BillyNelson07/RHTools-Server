package com.github.BillyNelson07.RHToolsServerSide.controllers;

import com.github.BillyNelson07.RHToolsServerSide.DTOs.CalcularINSSDTO;
import com.github.BillyNelson07.RHToolsServerSide.DTOs.CalcularSalarioLiquidoDTO;
import com.github.BillyNelson07.RHToolsServerSide.services.CalcularINSSService;
import com.github.BillyNelson07.RHToolsServerSide.services.CalcularSalarioBrutoService;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/calculo-salario-liquido")
public class CalcularSalarioLiquidoController {

    private final CalcularINSSService calcularINSSService;

    public CalcularSalarioLiquidoController(CalcularINSSService calcularINSSService) {
        this.calcularINSSService = calcularINSSService;
    }

    @PostMapping
    public Double calcularSalarioLiquido(@RequestBody CalcularSalarioLiquidoDTO request){
        Double salarioBruto = request.salarioBruto();

        Double resultadoCalculoInss = calcularINSSService.calcularINSS(salarioBruto);

        return salarioBruto - resultadoCalculoInss;
    }
}
