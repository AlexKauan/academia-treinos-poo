package academia.util;

import java.time.LocalDate;

import academia.exception.DadosInvalidosException;

public final class Validador {

    private Validador() {
    }

    public static String texto(String valor, String campo) {
        if (valor == null || valor.trim().isEmpty()) {
            throw new DadosInvalidosException(campo + " e obrigatorio.");
        }
        return valor.trim();
    }

    public static int positivo(int valor, String campo) {
        if (valor <= 0) {
            throw new DadosInvalidosException(campo + " deve ser maior que zero.");
        }
        return valor;
    }

    public static double positivo(double valor, String campo) {
        if (valor <= 0) {
            throw new DadosInvalidosException(campo + " deve ser maior que zero.");
        }
        return valor;
    }

    public static double naoNegativo(double valor, String campo) {
        if (valor < 0) {
            throw new DadosInvalidosException(campo + " nao pode ser negativo.");
        }
        return valor;
    }

    public static String cpf(String cpf) {
        String numeros = texto(cpf, "CPF").replaceAll("\\D", "");
        if (numeros.length() != 11) {
            throw new DadosInvalidosException("CPF deve ter 11 digitos.");
        }
        return numeros;
    }

    public static LocalDate dataPassada(LocalDate data, String campo) {
        if (data == null || data.isAfter(LocalDate.now())) {
            throw new DadosInvalidosException(campo + " invalida.");
        }
        return data;
    }
}
