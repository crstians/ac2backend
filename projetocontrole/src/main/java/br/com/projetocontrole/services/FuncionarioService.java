package br.com.projetocontrole.services;

import java.util.List;

import br.com.projetocontrole.dtos.DadosProjetoDTO;
import br.com.projetocontrole.dtos.FuncionarioDTO;
import br.com.projetocontrole.models.Funcionario;

public interface FuncionarioService {
    Funcionario adicionar(FuncionarioDTO funcionarioDTO);
    List<DadosProjetoDTO> buscarProjetos(Integer idFuncionario);
}