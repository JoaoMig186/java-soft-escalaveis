package com.tp1_spring_boot.registro_oficial_guilda.application.service.utils;

public final class UtilsService {

    private UtilsService() {
    }

    public static void validarParametrosPaginacao(int page, int size) {
        if (page < 0) {
            throw new IllegalArgumentException("page não pode ser negativo.");
        }

        if (size < 1 || size > 50) {
            throw new IllegalArgumentException("size deve estar entre 1 e 50.");
        }
    }
}
