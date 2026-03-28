package br.com.gustavo.cursos;

public class Curso {
	
	private String nomeCurso;
	private int cargaHoraria;
	private Instrutor instrutor;
	
	private boolean validarNome(String nome) {
	    return nome != null && !nome.trim().isEmpty();
	}
	
	
	public String getNomeCurso() {
		return nomeCurso;
		
	}
	
	public void setNomeCurso(String nomeCurso) {
	  if (validarNome(nomeCurso)) {
	    this.nomeCurso= nomeCurso;
	   
	} else {
		System.out.println("Nome do curso invalido!");
		}
	}
	
	public int getCargaHoraria() {
		return cargaHoraria;
		
	}
	
	public void setCargaHoraria(int cargaHoraria) {
		this.cargaHoraria = cargaHoraria;
		
	}
	
	public Instrutor getInstrutor() {
		return instrutor;
		 
	}
	
	public void setInstrutor( Instrutor instrutor  ) {
		this.instrutor = instrutor;
		
	}
	
	 public void exibirDetalhes() {
	        System.out.println("Curso: " + nomeCurso);
	        System.out.println("Carga Horária: " + cargaHoraria);

	        if (instrutor != null) {
	            System.out.println("Instrutor: " + instrutor.getNome());
	            System.out.println("Email: " + instrutor.getEmail());
	            System.out.println("Área: " + instrutor.getAreaEspecializacao());
	        } else {
	            System.out.println("Instrutor não definido.");
	        }
	    }
	}
	
	
	
	
	
	
	


