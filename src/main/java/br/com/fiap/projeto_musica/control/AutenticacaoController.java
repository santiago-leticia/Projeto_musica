package br.com.fiap.projeto_musica.control;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import br.com.fiap.projeto_musica.security.JWTUtil;

@RestController
@RequestMapping("/autenticacao")
public class AutenticacaoController {
	@Autowired
	private AuthenticationManager manager;
	
	@Autowired

	private JWTUtil jwtUtil;
	//o usuario tambem pode deixar quando tempo ele quer ficar valido
	//ele pode retornar uma string
	//depende muito em contagem de banco ja vem a sensao aberta por meio de dois 2 e sim é muito pouco tempo e sim quando mais sensivo a informacao menor a vida util do token 
	
	@PostMapping()
	public String logar(@RequestParam String username,
			@RequestParam String senha,
			@RequestParam(value = "duracao", defaultValue="10") Integer duracao) {
		try {
			var autenticacao = new UsernamePasswordAuthenticationToken(username,senha);
		//PostMapping pecitencia de dados e garar um novo token
			manager.authenticate(autenticacao);			
			
			return jwtUtil.gerarToken(username, duracao);		
			
		}catch(Exception e ) {
			return "Credenciais invalidas";
		}
	}
}
