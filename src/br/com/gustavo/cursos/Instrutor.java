package br.com.gustavo.cursos;

public class Instrutor {

	private String nome;
	private String email;
	private String areaEspecializacao;
	
	private boolean validarEmail(String email) {
        return email != null && email.contains("@") && email.contains(".");
    }
	
	
	public String getNome() {
		return nome;
		
	}
	
	public void setNome(String nome) {
	    if (nome != null && !nome.trim().isEmpty()) {
	        this.nome = nome;
	    } else {
	        System.out.println("Erro: nome invalido!");
	    }
	}
		
		
	
	
	public String getEmail() {
		return email;
		
	}
	
	public void setEmail(String email) {
		if (validarEmail(email)) {
			this.email = email;
	}
		else {
			
		System.out.println("Email invalido!");
		}
		
	}
	
	public String getAreaEspecializacao() {
		return areaEspecializacao; 
		
		
	}
	
}
