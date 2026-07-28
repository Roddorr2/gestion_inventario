package com.upn.inv.config;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import org.springframework.stereotype.Component;
import org.springframework.web.servlet.HandlerInterceptor;

@Component
public class LoginInterceptor implements HandlerInterceptor {

    @Override
    public boolean preHandle(HttpServletRequest request, HttpServletResponse response, Object handler) throws Exception {
        HttpSession session = request.getSession(false);
        
        // Si hay una sesión activa y tiene el atributo del usuario logueado, permitir el paso
        if (session != null && session.getAttribute("usuarioLogueado") != null) {
            return true;
        }
        
        // Si no está logueado, redirigir al login
        response.sendRedirect(request.getContextPath() + "/login");
        return false;
    }
}
