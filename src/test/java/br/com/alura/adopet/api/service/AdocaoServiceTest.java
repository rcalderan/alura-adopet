package br.com.alura.adopet.api.service;

import br.com.alura.adopet.api.dto.SolicitacaoAdocaoDto;
import br.com.alura.adopet.api.model.Abrigo;
import br.com.alura.adopet.api.model.Adocao;
import br.com.alura.adopet.api.model.Pet;
import br.com.alura.adopet.api.model.Tutor;
import br.com.alura.adopet.api.repository.AdocaoRepository;
import br.com.alura.adopet.api.repository.PetRepository;
import br.com.alura.adopet.api.repository.TutorRepository;
import br.com.alura.adopet.api.validacoes.ValidacaoSolicitacaoAdocao;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.*;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.ArrayList;
import java.util.List;


@ExtendWith(MockitoExtension.class)
class AdocaoServiceTest {

    @InjectMocks
    private AdocaoService adocaoService;

    @Mock
    private AdocaoRepository adocaoRepository;
    @Mock
    private PetRepository petRepository;
    @Mock
    private TutorRepository tutorRepository;
    @Mock
    private EmailService emailService;

    @Spy
    private List<ValidacaoSolicitacaoAdocao> validacoes = new ArrayList<>();

    @Mock
    private ValidacaoSolicitacaoAdocao validador1;


    private SolicitacaoAdocaoDto solDto;

    @Mock
    private Pet pet;

    @Mock
    private Tutor tutor;
    @Mock
    private Abrigo abrigo;

    @Captor
    private ArgumentCaptor<Adocao> adocaoCaptor;

    @Test
    @DisplayName("Deveria salvar uam adoção ao Solicitar")
    void solicitar() {
        //Arrange
        solDto = new SolicitacaoAdocaoDto(10L,20L,"QQ motivo");
        BDDMockito.given(petRepository.getReferenceById(solDto.idPet())).willReturn(pet);
        BDDMockito.given(tutorRepository.getReferenceById(solDto.idTutor())).willReturn(tutor);
        BDDMockito.given(pet.getAbrigo()).willReturn(abrigo);
        //BDDMockito.given(pet.getAdotado()).willReturn(true);

        //Act
        adocaoService.solicitar(solDto);

        //Assert
        BDDMockito.then(adocaoRepository).should().save(adocaoCaptor.capture());

        Adocao saved = adocaoCaptor.getValue();
        Assertions.assertEquals(pet, saved.getPet());
        Assertions.assertEquals(tutor, saved.getTutor());
        Assertions.assertEquals(solDto.motivo(), saved.getMotivo());
    }

    @Test
    @DisplayName("Deveria chamar validadores ao Solicitar")
    void solicitar2() {
        //Arrange
        solDto = new SolicitacaoAdocaoDto(10L,20L,"QQ motivo");
        BDDMockito.given(petRepository.getReferenceById(solDto.idPet())).willReturn(pet);
        BDDMockito.given(tutorRepository.getReferenceById(solDto.idTutor())).willReturn(tutor);
        BDDMockito.given(pet.getAbrigo()).willReturn(abrigo);
        validacoes.add(validador1);

        //Act
        adocaoService.solicitar(solDto);

        //Assert

        BDDMockito.then(validador1).should().validar(solDto);
    }

    @Test
    void aprovar() {
    }

    @Test
    void reprovar() {
    }
}