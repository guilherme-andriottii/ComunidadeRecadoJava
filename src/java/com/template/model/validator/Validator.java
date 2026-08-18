package com.template.model.validador;

public interface Validator<T> {

    boolean validar(T valor);

    String getErrorMessage();
}