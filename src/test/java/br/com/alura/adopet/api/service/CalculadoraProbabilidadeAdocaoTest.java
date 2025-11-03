package br.com.alura.adopet.api.service;

import br.com.alura.adopet.api.dto.CadastroAbrigoDto;
import br.com.alura.adopet.api.dto.CadastroPetDto;
import br.com.alura.adopet.api.model.Abrigo;
import br.com.alura.adopet.api.model.Pet;
import br.com.alura.adopet.api.model.ProbabilidadeAdocao;
import br.com.alura.adopet.api.model.TipoPet;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class CalculadoraProbabilidadeAdocaoTest {

    @Test
    @DisplayName("Must assert high adoption probability")
    void calcularAltaProbabilidadeDeAdocaoTest() {

        //Triple A

        //Arrange
        Abrigo abrigo = new Abrigo(new CadastroAbrigoDto(
                "Casa dos Pets",
                "(12)99292-2929",
                "Casa@tetaa.com"
        ));
        Pet pet = new Pet(new CadastroPetDto(
                TipoPet.GATO, "Pedro", "Viralata", 2,"Preto", 8.5f ), abrigo);

        //ACT
        CalculadoraProbabilidadeAdocao calc = new CalculadoraProbabilidadeAdocao();
        ProbabilidadeAdocao prob = calc.calcular(pet);

        //Assert
        Assertions.assertEquals(ProbabilidadeAdocao.ALTA, prob);
    }

    @Test
    @DisplayName("Dado um pet idoso, quando calcular a probabilidade de adoção, então deve retornar BAIXA")
    void dadoPetIdoso_quandoCalcularProbabilidade_entaoRetornaBaixa() {
        // Given: um abrigo e um pet idoso
        Abrigo abrigo = new Abrigo(new CadastroAbrigoDto(
                "Casa dos Pets",
                "(12)99292-2929",
                "Casa@tetaa.com"
        ));

        Pet pet = new Pet(new CadastroPetDto(
                TipoPet.GATO,
                "Pitu",
                "Viralata",
                23,
                "Preto",
                18.5f
        ), abrigo);

        // When: calculamos a probabilidade de adoção
        CalculadoraProbabilidadeAdocao calculadora = new CalculadoraProbabilidadeAdocao();
        ProbabilidadeAdocao resultado = calculadora.calcular(pet);

        // Then: a probabilidade deve ser BAIXA
        Assertions.assertEquals(ProbabilidadeAdocao.BAIXA, resultado);
    }



}