package br.com.projetocontrole.dtos;

import java.util.Collections;
import java.util.List;

import lombok.Getter;

public class ApiErrorDTO {

    @Getter
    private final List<String> errors;

    public ApiErrorDTO(String message) {
        this.errors = Collections.singletonList(message);
    }
}