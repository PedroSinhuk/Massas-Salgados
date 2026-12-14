package br.com.salgados.Massas.Salgados.response;

import lombok.Builder;

@Builder
public record UserResponse (Long id, String name, String email){
}
