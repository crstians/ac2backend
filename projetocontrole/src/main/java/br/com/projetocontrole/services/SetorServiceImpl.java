package br.com.projetocontrole.services;

import java.util.stream.Collectors;

import org.springframework.stereotype.Service;

import br.com.projetocontrole.dtos.DadosFuncionarioDTO;
import br.com.projetocontrole.dtos.DadosSetorDTO;
import br.com.projetocontrole.dtos.SetorDTO;
import br.com.projetocontrole.exceptions.RegraNegocioException;
import br.com.projetocontrole.models.Funcionario;
import br.com.projetocontrole.models.Setor;
import br.com.projetocontrole.repositories.SetorRepository;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class SetorServiceImpl implements SetorService {

    private final SetorRepository setorRepository;

    @Override
    public Setor adicionar(SetorDTO setorDTO) {
        if (setorDTO.getNome() == null || setorDTO.getNome().isBlank()) {
            throw new RegraNegocioException("O nome do setor é obrigatório.");
        }
        Setor setor = new Setor(setorDTO.getNome());
        return setorRepository.save(setor);
    }

    @Override
    public DadosSetorDTO buscarSetorPorId(Integer idSetor) {
        return setorRepository.findById(idSetor)
            .map(setor -> {
                return DadosSetorDTO.builder()
                    .id(setor.getId())
                    .nome(setor.getNome())
                    .funcionarios(setor.getFuncionarios()
                        .stream()
                        .map((Funcionario func) -> new DadosFuncionarioDTO(func.getId(), func.getNome()))
                        .collect(Collectors.toList()))
                    .build();
            })
            .orElseThrow(() -> new RegraNegocioException("Setor não encontrado."));
    }
}