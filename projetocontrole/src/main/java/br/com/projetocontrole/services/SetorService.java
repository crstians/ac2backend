package br.com.projetocontrole.services;

import br.com.projetocontrole.dtos.DadosSetorDTO;
import br.com.projetocontrole.dtos.SetorDTO;
import br.com.projetocontrole.models.Setor;

public interface SetorService {
    Setor adicionar(SetorDTO setorDTO);
    DadosSetorDTO buscarSetorPorId(Integer idSetor);
}