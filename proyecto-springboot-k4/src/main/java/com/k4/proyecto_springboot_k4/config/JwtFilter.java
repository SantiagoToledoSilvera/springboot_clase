package com.k4.proyecto_springboot_k4.config;

import jakarta.servlet.*;
import jakarta.servlet.http.HttpServletRequest;
import lombok.RequiredArgsConstructor;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Component;

import java.io.IOException;
import java.util.Collections;

@Component
@RequiredArgsConstructor
public class JwtFilter extends GenericFilter {
    private final JwtService jwtService;

    @Override
    public void doFilter(ServletRequest request, ServletResponse response, FilterChain chain) throws IOException, ServletException {

        //haremos la conversión del request generico en un HttpServletRequest
        HttpServletRequest http = (HttpServletRequest) request;

        String header = http.getHeader("Authorization");

        /*
         * Verificar q encabezado exista y que empiece por Bearer
         * **/
        if(header != null && header.startsWith("Bearer ")){
            //Quitamos el espacio de bearer
            String token = header.substring(7);

            //Validamos que el token sea el correcto haciendo uso del servicio
            String username = jwtService.validarToken(token);


            if(username != null){
                UsernamePasswordAuthenticationToken auth =
                        new UsernamePasswordAuthenticationToken(
                                username,
                                null,
                                Collections.emptyList() //No lleva roles
                        );
                //Le decimos a Spring: "el usuario ... ya se encuentra autenticado"
                SecurityContextHolder.getContext().setAuthentication(auth);
            }
        }

        chain.doFilter(request, response);
    }
}