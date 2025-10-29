package br.com.projetocontrole.services;

import java.util.List;
import br.com.projetocontrole.dtos.DadosProjetoDTO;
import br.com.projetocontrole.dtos.ProjetoDTO;
import br.com.projetocontrole.models.Projeto;

public interface ProjetoService {
    Projeto adicionar(ProjetoDTO projetoDTO);
    DadosProjetoDTO buscarProjetoPorId(Integer id);
    void vincularFuncionario(Integer idProjeto, Integer idFuncionario);
    List<DadosProjetoDTO> listarTodos();
}