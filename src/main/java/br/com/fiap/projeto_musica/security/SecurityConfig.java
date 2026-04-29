package br.com.fiap.projeto_musica.security;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configurers.HeadersConfigurer;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;

@Configuration
public class SecurityConfig {
	
	@Autowired
	private JWTAuthFilter authFilter;
	
	
	//ela injetar beans dentro dessa inilesao 
	//e o que vai filtrar nessa filtagem 
	//a gente vai filtar algumas visual 
	//tempo todo que vir algo novo vai ser enviado aqui
	@Bean
	public SecurityFilterChain filtar(HttpSecurity request) throws Exception {
		
		
		//ja validamos a parte de senha e usuario para ele poder acessar o sistema
		
		request.csrf(csrf -> csrf.disable())
		.headers(header -> header.frameOptions(HeadersConfigurer.FrameOptionsConfig::disable))
		.authorizeHttpRequests(req ->
		req.requestMatchers("/autenticacao/**","/swagger-ui/**","/v3/**").permitAll()
		.anyRequest().authenticated())
		.addFilterBefore(authFilter, UsernamePasswordAuthenticationFilter.class)
		.sessionManagement(session -> session.sessionCreationPolicy(SessionCreationPolicy.STATELESS));
		//autheticated e sim vai validar se o token é valido e claro vai validar se existe redidicao 
		//v3 apenas o swagger tem acesso
		return request.build();
	}

}
