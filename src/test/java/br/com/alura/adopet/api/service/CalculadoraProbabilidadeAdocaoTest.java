package br.com.alura.adopet.api.service;

import br.com.alura.adopet.api.dto.CadastroAbrigoDto;
import br.com.alura.adopet.api.dto.CadastroPetDto;
import br.com.alura.adopet.api.model.Abrigo;
import br.com.alura.adopet.api.model.Pet;
import br.com.alura.adopet.api.model.ProbabilidadeAdocao;
import br.com.alura.adopet.api.model.TipoPet;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class CalculadoraProbabilidadeAdocaoTest {

    @Test
    void calcular() {
        Abrigo abrigo = new Abrigo(new CadastroAbrigoDto(
                "Casa dos Pets",
                "(12)99292-2929",
                "Casa@tetaa.com"
        ));
        Pet pet = new Pet(new CadastroPetDto(
                TipoPet.GATO, "Pedro", "Viralata", 2,"Preto", 8.5f ), abrigo);


        CalculadoraProbabilidadeAdocao calc = new CalculadoraProbabilidadeAdocao();
        ProbabilidadeAdocao prob = calc.calcular(pet);

        Assertions.assertEquals(ProbabilidadeAdocao.ALTA, prob);
    }
}