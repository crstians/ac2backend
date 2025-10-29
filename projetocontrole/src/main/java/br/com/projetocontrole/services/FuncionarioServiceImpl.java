package br.com.projetocontrole.services;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;

import br.com.projetocontrole.dtos.DadosProjetoDTO;
import br.com.projetocontrole.dtos.FuncionarioDTO;
import br.com.projetocontrole.exceptions.RegraNegocioException;
import br.com.projetocontrole.models.Funcionario;
import br.com.projetocontrole.models.Projeto;
import br.com.projetocontrole.models.Setor;
import br.com.projetocontrole.repositories.FuncionarioRepository;
import br.com.projetocontrole.repositories.SetorRepository;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class FuncionarioServiceImpl implements FuncionarioService {

    private final FuncionarioRepository funcionarioRepository;
    private final SetorRepository setorRepository;

    @Override
    public Funcionario adicionar(FuncionarioDTO funcionarioDTO) {
        if (funcionarioDTO.getNome() == null || funcionarioDTO.getNome().isBlank()) {
            throw new RegraNegocioException("O nome do funcionário é obrigatório.");
        }
        if (funcionarioDTO.getSetorId() == null) {
            throw new RegraNegocioException("O ID do setor é obrigatório.");
        }

        Setor setor = setorRepository.findById(funcionarioDTO.getSetorId())
            .orElseThrow(() -> new RegraNegocioException("Setor não encontrado."));

        Funcionario funcionario = new Funcionario(funcionarioDTO.getNome(), setor);
        return funcionarioRepository.save(funcionario);
    }

    @Override
    public List<DadosProjetoDTO> buscarProjetos(Integer idFuncionario) {
        funcionarioRepository.findById(idFuncionario)
            .orElseThrow(() -> new RegraNegocioException("Funcionário não encontrado."));
        
        List<Projeto> projetos = funcionarioRepository.findProjetosByFuncionarioId(idFuncionario);
        
        return projetos.stream().map(projeto -> 
            DadosProjetoDTO.builder()
                .id(projeto.getId())
                .descricao(projeto.getDescricao())
                .dataInicio(projeto.getDataInicio())
                .dataFim(projeto.getDataFim())
                .build()
        ).collect(Collectors.toList());
    }
}