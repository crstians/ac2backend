package br.com.projetocontrole.controllers;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

import br.com.projetocontrole.dtos.DadosSetorDTO;
import br.com.projetocontrole.dtos.SetorDTO;
import br.com.projetocontrole.models.Setor;
import br.com.projetocontrole.services.SetorService;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/setor")
@RequiredArgsConstructor
public class SetorController {
    
    private final SetorService setorService;

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Setor adicionar(@RequestBody SetorDTO setorDTO) {
        return setorService.adicionar(setorDTO);
    }

    @GetMapping("/{idSetor}")
    public DadosSetorDTO buscarSetorPorId(@PathVariable Integer idSetor) {
        return setorService.buscarSetorPorId(idSetor);
    }
}