package com.github.BillyNelson07.RHToolsServerSide.services;

import org.springframework.stereotype.Service;

@Service
public class CalcularINSSService {

    private Double salarioBruto;
    private Double aliquotaINSS;
    private Double deducaoINSS;
    private Double tetoSalarial = 8475.55;
    private Double tetoContribuicao = 988.09;


    public Double calcularINSS(Double salarioBruto){
        if(salarioBruto > tetoSalarial){
            return tetoContribuicao;
        }

        if(salarioBruto <= 1621.00){
            aliquotaINSS = 0.075;
            deducaoINSS = 0.0;
        } else if (salarioBruto <= 2902.84){
            aliquotaINSS = 0.090;
            deducaoINSS = 24.32;
        } else if (salarioBruto <= 4354.27){
            aliquotaINSS = 0.12;
            deducaoINSS = 111.40;
        } else {
            aliquotaINSS = 0.14;
            deducaoINSS = 198.49;
        }

        return (salarioBruto * aliquotaINSS) - deducaoINSS;
    };
}
