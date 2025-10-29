package br.com.projetocontrole.repositories;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import br.com.projetocontrole.models.Funcionario;
import br.com.projetocontrole.models.Projeto;

public interface FuncionarioRepository extends JpaRepository<Funcionario, Integer> {
    
    @Query("SELECT p FROM Funcionario f JOIN f.projetos p WHERE f.id = :funcionarioId")
    List<Projeto> findProjetosByFuncionarioId(@Param("funcionarioId") Integer funcionarioId);

}