package br.com.fiap.projeto_musica.security;

import java.io.IOException;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@Component
public class JWTAuthFilter extends OncePerRequestFilter {

	@Autowired
	private JWTUtil jwtUtil;

	@Autowired
	private UserDetailsService detailsService;

	//pode gerar varios cabesarios e vai comeca essa 
	
	@Override
	protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain filterChain)
			throws ServletException, IOException {

		String header = request.getHeader("Authorization");
		//beares é o portanto
		if (header != null && header.startsWith("Bearer ")) {
			//aonde vem esse sete e estamos considerando ela como um vetor de caracteres 
			String token = header.substring(7);
			String username = jwtUtil.extrarUsername(token);
			
			///nesse momento que estarimos um token dentro dele e conseguir considerar que ele é utilizando 
			//ele foi gerando por chaver valida
			///vai gerar o endpoint na parte de banco e sim é bom 
			if(username != null && 
					//na segunda vez e sim a acessar vai ficar aberta se ficar valida ainda e se a primeira vez vai mandar algo valido
			SecurityContextHolder.getContext().getAuthentication() == null) {
				
				UserDetails usuario = detailsService.loadUserByUsername(username);
				//uma parte opcional e sim testa o valor token e o que ele fez e sim vai varidar o que é 
				//caso o usuario pedir indetificacao
				if(jwtUtil.validarToken(token)) {
					var autenticacao = 
					new UsernamePasswordAuthenticationToken(usuario, null, usuario.getAuthorities());
					SecurityContextHolder.getContext().setAuthentication(autenticacao);
				}
				
			}
			
			
		}
		
		filterChain.doFilter(request, response);

	}

}
