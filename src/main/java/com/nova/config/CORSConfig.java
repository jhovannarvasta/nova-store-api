package com.nova.config;

import java.io.IOException;

import org.springframework.core.Ordered;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;

import jakarta.servlet.Filter;
import jakarta.servlet.FilterChain;
import jakarta.servlet.FilterConfig;
import jakarta.servlet.ServletException;
import jakarta.servlet.ServletRequest;
import jakarta.servlet.ServletResponse;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@Component
@Order(Ordered.HIGHEST_PRECEDENCE)
public class CORSConfig implements Filter {
    
    @Override
    public void init(FilterConfig filterConfig) throws ServletException {
        // Método de inicialización del filtro.
        // Se ejecuta una sola vez cuando el filtro es creado.
        // En este caso no se necesita inicializar nada.
    }

    @Override
    public void doFilter(ServletRequest req, ServletResponse res, FilterChain chain)
            throws IOException, ServletException {

        // Se hace cast a las interfaces HTTP para poder usar métodos específicos como headers
        HttpServletResponse response = (HttpServletResponse) res;
        HttpServletRequest request = (HttpServletRequest) req;

        // Permite que cualquier origen (dominio) pueda acceder a la API
        response.setHeader("Access-Control-Allow-Origin", "*");

        // Define los métodos HTTP permitidos para CORS
        response.setHeader("Access-Control-Allow-Methods", "DELETE, GET, OPTIONS, PATCH, POST, PUT");

        // Define cuánto tiempo (en segundos) se pueden cachear las respuestas de preflight (OPTIONS)
        response.setHeader("Access-Control-Max-Age", "3600");

        // Define qué headers pueden ser enviados en la petición
        response.setHeader(
            "Access-Control-Allow-Headers",
            "x-requested-with, authorization, Content-Type, Authorization, credential, X-XSRF-TOKEN"
        );

        // Si la petición es de tipo OPTIONS (preflight request del navegador)
        if ("OPTIONS".equalsIgnoreCase(request.getMethod())) {
            // Se responde inmediatamente con 200 OK sin continuar la cadena
            response.setStatus(HttpServletResponse.SC_OK);
        } else {
            // Para cualquier otro tipo de petición (GET, POST, etc.)
            // se continúa con el siguiente filtro en la cadena
            chain.doFilter(req, res);
        }

        // Esta línea está comentada porque ya no es necesaria.
        // chain.doFilter(req, res);
    }

    @Override
    public void destroy() {
        // Método que se ejecuta cuando el filtro es destruido (al cerrar la aplicación).
        // Se usa para liberar recursos si fuera necesario.
    }
}
