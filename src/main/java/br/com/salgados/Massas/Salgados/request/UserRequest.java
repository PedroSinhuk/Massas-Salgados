package br.com.salgados.Massas.Salgados.request;

public record UserRequest(
        String name,
        String email,
        String password
) {
}
