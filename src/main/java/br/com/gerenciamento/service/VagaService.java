package br.com.gerenciamento.service;

import br.com.gerenciamento.dto.VagaDTO;
import br.com.gerenciamento.entity.Vaga;
import br.com.gerenciamento.exceptions.CandidatoNaoEncontrado;
import br.com.gerenciamento.exceptions.VagaNaoEncontrada;
import br.com.gerenciamento.repository.CandidatoRepository;
import br.com.gerenciamento.repository.VagaRepository;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class VagaService {

    private final ModelMapper modelMapper;
    private final VagaRepository vagaRepository;
    private final CandidatoRepository candidatoRepository;

    public VagaDTO salvarVaga(Long candidatoId, VagaDTO vagaDTO){
     var candidato = candidatoRepository.findById(candidatoId).orElseThrow(CandidatoNaoEncontrado::new);
     var vaga = modelMapper.map(vagaDTO, Vaga.class);
     vaga.setCandidato(candidato);
     var vagaSalva = vagaRepository.save(vaga);
     return modelMapper.map(vagaSalva, VagaDTO.class);
    }

    public Page<VagaDTO>listarVagas(Pageable pageable){
        return vagaRepository.findAll(pageable).map(vaga-> modelMapper.map(vaga, VagaDTO.class));
    }

    public VagaDTO buscarPorId(Long id){
        var buscar = vagaRepository.findById(id).orElseThrow(VagaNaoEncontrada::new);
        return modelMapper.map(buscar, VagaDTO.class);
    }

    public VagaDTO atualizarVaga(Long id, VagaDTO vagaDTO){
        var atualizar = vagaRepository.findById(id).orElseThrow(VagaNaoEncontrada::new);
        modelMapper.map(vagaDTO,atualizar);
        var vagaAtualizada = vagaRepository.save(atualizar);
        return modelMapper.map(vagaAtualizada, VagaDTO.class);
    }

    public void excluirVaga(Long id){
        var vaga = vagaRepository.findById(id).orElseThrow(VagaNaoEncontrada::new);
        vagaRepository.delete(vaga);
    }

}
