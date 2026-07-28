package com.upn.inv.config;

import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.InterceptorRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

@Configuration
public class WebConfig implements WebMvcConfigurer {

    private final LoginInterceptor loginInterceptor;
    private final NoCacheInterceptor noCacheInterceptor;

    public WebConfig(LoginInterceptor loginInterceptor, NoCacheInterceptor noCacheInterceptor) {
        this.loginInterceptor = loginInterceptor;
        this.noCacheInterceptor = noCacheInterceptor;
    }

    @Override
    public void addInterceptors(InterceptorRegistry registry) {
        // Interceptor de Login: Proteger todas las rutas excepto login, logout y recursos estáticos
        registry.addInterceptor(loginInterceptor)
                .addPathPatterns("/**")
                .excludePathPatterns(
                        "/login",
                        "/logout",
                        "/css/**",
                        "/js/**",
                        "/img/**",
                        "/webjars/**",
                        "/favicon.ico"
                );

        // Interceptor de No-Cache: Aplicar a las mismas rutas protegidas
        registry.addInterceptor(noCacheInterceptor)
                .addPathPatterns("/**")
                .excludePathPatterns(
                        "/login",
                        "/logout",
                        "/css/**",
                        "/js/**",
                        "/img/**",
                        "/webjars/**",
                        "/favicon.ico"
                );
    }
}
