package com.senpaiclub.senpaiclub.infra.Security;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.config.annotation.authentication.configuration.AuthenticationConfiguration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;

@Configuration
@EnableWebSecurity
public class SecurityConfigurations {
    private final SecurityFilter securityFilter;
    private final SecurityEntryPoint entryPoint;
    private final SecurityDeniedHandler deniedHandler;

    public SecurityConfigurations(SecurityFilter securityFilter,SecurityEntryPoint entryPoint,
                                  SecurityDeniedHandler deniedHandler) {
        this.securityFilter = securityFilter;
        this.entryPoint = entryPoint;
        this.deniedHandler = deniedHandler;
    }

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity httpSecurity) throws Exception{
        return httpSecurity.csrf(csrf -> csrf.disable())
                .sessionManagement(session ->
                        session.sessionCreationPolicy(SessionCreationPolicy.STATELESS))
                .authorizeHttpRequests(authorize -> authorize
                        //Para todos
                        .requestMatchers(HttpMethod.POST, "/auth/login").permitAll()
                        .requestMatchers(HttpMethod.POST, "/auth/register").permitAll()

                        .requestMatchers(HttpMethod.GET, "/animes").permitAll()
                        .requestMatchers(HttpMethod.GET, "/animes/**").permitAll()

                        .requestMatchers(HttpMethod.GET, "/mangas").permitAll()
                        .requestMatchers(HttpMethod.GET,"/mangas/**").permitAll()

                        .requestMatchers(HttpMethod.GET, "/temas").permitAll()
                        .requestMatchers(HttpMethod.GET, "/temas/**").permitAll()

                        //Para ADMIN
                        //CRUD ANIMES
                        .requestMatchers(HttpMethod.POST, "/animes").hasRole("ADMIN")
                        .requestMatchers(HttpMethod.PUT, "/animes/**").hasRole("ADMIN")
                        .requestMatchers(HttpMethod.DELETE, "/animes/**").hasRole("ADMIN")
                        //CRUD MANGAS
                        .requestMatchers(HttpMethod.POST, "/mangas").hasRole("ADMIN")
                        .requestMatchers(HttpMethod.PUT, "/mangas/**").hasRole("ADMIN")
                        .requestMatchers(HttpMethod.DELETE, "/mangas/**").hasRole("ADMIN")
                        //CRUD TEMAS
                        .requestMatchers(HttpMethod.POST, "/temas").hasRole("ADMIN")
                        .requestMatchers(HttpMethod.PUT, "/temas/**").hasRole("ADMIN")
                        .requestMatchers(HttpMethod.DELETE, "/temas/**").hasRole("ADMIN")
                        //ME
                        .requestMatchers(HttpMethod.GET, "/usuarios/me").authenticated()
                        .requestMatchers(HttpMethod.PUT, "/usuarios/me").authenticated()
                        //CRUD USUARIOS
                        .requestMatchers(HttpMethod.GET,"/usuarios").hasRole("ADMIN")
                        .requestMatchers(HttpMethod.GET,"/usuarios/**").hasRole("ADMIN")
                        .requestMatchers(HttpMethod.POST, "/usuarios").hasRole("ADMIN")
                        .requestMatchers(HttpMethod.PUT, "/usuarios/**").hasRole("ADMIN")
                        .requestMatchers(HttpMethod.DELETE, "/usuarios/**").hasRole("ADMIN")
                        .anyRequest().authenticated()
                )
                .addFilterBefore(securityFilter, UsernamePasswordAuthenticationFilter.class)
                .exceptionHandling(ex -> ex.authenticationEntryPoint(entryPoint)
                        .accessDeniedHandler(deniedHandler))
                .build();

    }

    @Bean
    public AuthenticationManager authenticationManager(AuthenticationConfiguration authenticationConfiguration) throws Exception{
        return authenticationConfiguration.getAuthenticationManager();
    }

    @Bean
    public PasswordEncoder passwordEncoder(){
        return new BCryptPasswordEncoder();
    }
}
