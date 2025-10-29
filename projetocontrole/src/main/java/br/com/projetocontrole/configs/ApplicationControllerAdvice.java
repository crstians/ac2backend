package br.com.projetocontrole.configs;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import br.com.projetocontrole.dtos.ApiErrorDTO;
import br.com.projetocontrole.exceptions.RegraNegocioException;

@RestControllerAdvice
public class ApplicationControllerAdvice {
    
    @ExceptionHandler(RegraNegocioException.class)
    @ResponseStatus(HttpStatus.BAD_REQUEST)
    public ApiErrorDTO handleRegraNegocioException(RegraNegocioException ex) {
        String errorMessage = ex.getMessage();
        return new ApiErrorDTO(errorMessage);
    }
}