package br.com.alura.adopet.api.validacoes;

import br.com.alura.adopet.api.dto.SolicitacaoAdocaoDto;
import br.com.alura.adopet.api.exception.ValidacaoException;
import br.com.alura.adopet.api.model.Pet;
import br.com.alura.adopet.api.repository.PetRepository;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.BDDMockito;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.junit.jupiter.api.Assertions.*;

@ExtendWith(MockitoExtension.class)
class ValidacaoPetDisponivelTest {

    @InjectMocks
    private ValidacaoPetDisponivel validacaoPetDisponivel;

    @Mock
    private PetRepository repository;

    @Mock
    private Pet pet;

    @Test
    @DisplayName("Validar se uma adoção está disponivel")
    void validar() {

        //GIVE: Dado que exista uma solicitação
        SolicitacaoAdocaoDto dto = new SolicitacaoAdocaoDto(7L, 2L, "Motivo x");

        //When: quanto o pet é encontrado e está adotado:

        BDDMockito.given(repository.getReferenceById(7L)).willReturn(pet);
        BDDMockito.given(pet.getAdotado()).willReturn(false);

        //Then: Então a adocao deve ser valida
        Assertions.assertDoesNotThrow( ()-> validacaoPetDisponivel.validar(dto));
        ;
    }

    @Test
    @DisplayName("Certificar que a adoção não está disponivel")
    void notValidate() {

        //GIVE: Dado que exista uma solicitação
        SolicitacaoAdocaoDto dto = new SolicitacaoAdocaoDto(7L, 2L, "Motivo x");

        //When: quanto o pet é encontrado e está adotado:

        BDDMockito.given(repository.getReferenceById(7L)).willReturn(pet);
        BDDMockito.given(pet.getAdotado()).willReturn(true);

        //Then: Então a adocao deve ser valida
        Assertions.assertThrows(ValidacaoException.class, ()-> validacaoPetDisponivel.validar(dto));
        ;
    }
}