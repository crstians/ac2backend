package br.com.projetocontrole.services;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import br.com.projetocontrole.dtos.DadosFuncionarioDTO;
import br.com.projetocontrole.dtos.DadosProjetoDTO;
import br.com.projetocontrole.dtos.ProjetoDTO;
import br.com.projetocontrole.exceptions.RegraNegocioException;
import br.com.projetocontrole.models.Funcionario;
import br.com.projetocontrole.models.Projeto;
import br.com.projetocontrole.repositories.FuncionarioRepository;
import br.com.projetocontrole.repositories.ProjetoRepository;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class ProjetoServiceImpl implements ProjetoService {

    private final ProjetoRepository projetoRepository;
    private final FuncionarioRepository funcionarioRepository;

    @Override
    @Transactional
    public Projeto adicionar(ProjetoDTO projetoDTO) {
        if (projetoDTO.getDescricao() == null || projetoDTO.getDescricao().isBlank()) {
            throw new RegraNegocioException("A descrição do projeto é obrigatória.");
        }
        if (projetoDTO.getDataInicio() == null || projetoDTO.getDataFim() == null) {
            throw new RegraNegocioException("As datas de início e fim são obrigatórias.");
        }
        if (projetoDTO.getDataFim().isBefore(projetoDTO.getDataInicio())) {
            throw new RegraNegocioException("A data de fim não pode ser anterior à data de início.");
        }

        Projeto projeto = new Projeto(
            projetoDTO.getDescricao(), 
            projetoDTO.getDataInicio(), 
            projetoDTO.getDataFim()
        );
        return projetoRepository.save(projeto);
    }

    @Override
    public DadosProjetoDTO buscarProjetoPorId(Integer id) {
        return projetoRepository.findByIdWithFuncionarios(id)
            .map(projeto -> {
                return DadosProjetoDTO.builder()
                    .id(projeto.getId())
                    .descricao(projeto.getDescricao())
                    .dataInicio(projeto.getDataInicio())
                    .dataFim(projeto.getDataFim())
                    .funcionarios(projeto.getFuncionarios()
                        .stream()
                        .map(func -> new DadosFuncionarioDTO(func.getId(), func.getNome()))
                        .collect(Collectors.toList()))
                    .build();
            })
            .orElseThrow(() -> new RegraNegocioException("Projeto não encontrado."));
    }

    @Override
    @Transactional
    public void vincularFuncionario(Integer idProjeto, Integer idFuncionario) {
        Projeto projeto = projetoRepository.findById(idProjeto)
            .orElseThrow(() -> new RegraNegocioException("Projeto não encontrado."));
        
        Funcionario funcionario = funcionarioRepository.findById(idFuncionario)
            .orElseThrow(() -> new RegraNegocioException("Funcionário não encontrado."));

        if (projeto.getFuncionarios().contains(funcionario)) {
            throw new RegraNegocioException("Funcionário já vinculado a este projeto.");
        }

        projeto.getFuncionarios().add(funcionario);
        projetoRepository.save(projeto);
    }
    @Override
    public List<DadosProjetoDTO> listarTodos() {
        return projetoRepository.findAll().stream()
            .map(projeto -> {
                return DadosProjetoDTO.builder()
                    .id(projeto.getId())
                    .descricao(projeto.getDescricao())
                    .dataInicio(projeto.getDataInicio())
                    .dataFim(projeto.getDataFim())
                    .funcionarios(projeto.getFuncionarios()
                        .stream()
                        .map(func -> new DadosFuncionarioDTO(func.getId(), func.getNome()))
                        .collect(Collectors.toList()))
                    .build();
            }).collect(Collectors.toList());
    }
}