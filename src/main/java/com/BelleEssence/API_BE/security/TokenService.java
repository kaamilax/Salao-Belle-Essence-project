package com.BelleEssence.API_BE.security;

import com.BelleEssence.API_BE.model.Cadastro;
import com.auth0.jwt.JWT;
import com.auth0.jwt.algorithms.Algorithm;
import com.auth0.jwt.exceptions.JWTCreationException;
import com.auth0.jwt.exceptions.JWTVerificationException;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import java.time.Instant;
import java.time.LocalDateTime;
import java.time.ZoneOffset;

@Service
public class TokenService {

    @Value("${api.security.token.secret:belle-essence-secret-key-2026}")
    private String secret;

    public String gerarToken(Cadastro usuario){
        try{
            Algorithm algorithm = Algorithm.HMAC256(secret);
            String perfil = usuario.getAuthorities().iterator().next().getAuthority();

            return JWT.create().withIssuer("BelleEssence-API").withSubject(usuario.getEmail()).withClaim("id", usuario.getId()).withClaim("perfil", perfil).withExpiresAt(gerarDataExpiracao()).sign(algorithm);

        }catch (JWTCreationException e){
            throw new RuntimeException("Erro ao gerar token jwt", e);
        }
    }

    public String validarToken(String token){
        try {
            Algorithm algorithm = Algorithm.HMAC256(secret);
            return JWT.require(algorithm).withIssuer("BelleEssence-API").build().verify(token).getSubject();
        }catch (JWTVerificationException e){
            return "";
        }
    }

    private Instant gerarDataExpiracao(){
        return LocalDateTime.now().plusHours(2).toInstant(ZoneOffset.of("-03:00"));
    }

}
