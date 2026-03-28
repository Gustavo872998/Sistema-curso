package br.com.gustavo.cursos;

public class Main {

    public static void main(String[] args) {

        // Instrutor 1
        Instrutor i1 = new Instrutor();
        i1.setNome("Carlos");
        i1.setEmail("carlos@email.com");
        

        // Curso 1
        Curso c1 = new Curso();
        c1.setNomeCurso("Java Básico");
        c1.setCargaHoraria(40);
        c1.setInstrutor(i1);

        // Instrutor 2
        Instrutor i2 = new Instrutor();
        i2.setNome("Ana");
        i2.setEmail("email_valido");
       

        // Curso 2
        Curso c2 = new Curso();
        c2.setNomeCurso(""); // inválido
        c2.setCargaHoraria(60);
        c2.setInstrutor(i2);
        
        
        System.out.println("\n--- Curso 1 ---");
        c1.exibirDetalhes();

        System.out.println("\n--- Curso 2 ---");
        c2.exibirDetalhes();
    }
}