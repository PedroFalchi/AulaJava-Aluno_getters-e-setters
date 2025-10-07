package criarUmaClasseAluno;

public class TesteAluno {
	
	public static void main(String[] args) {
		//criar um objeto da Classe Aluno
		Aluno a1 = new Aluno();
		a1.setMatricula(1);
		a1.setNome("Marcos");
		a1.setCurso("ADS");
		a1.setStatus(true);
		a1.calcularMedia(6, 7, 8);
		System.out.println("Matrícula: " + a1.getMatricula());
		System.out.println("Nome: " + a1.getNome());
		System.out.println("Curso: " + a1.getCurso());
		System.out.println("Status: " + a1.getStatus());
		System.out.println("Média: " + a1.getMediaGeral());
		
		
		System.out.println("\n-----------------------------------\n");
		
		//criar um objeto da classe aluno com o construtor parametrizado
		Aluno a2 = new Aluno(2, "Alisson", "ADS", false);
		System.out.println("Matrícula: " + a2.getMatricula());
		System.out.println("Nome: " + a2.getNome());
		System.out.println("Curso: " + a2.getCurso());
		System.out.println("Status: " + a2.getStatus());
		System.out.println("Média: " + a2.getMediaGeral());
		a2.calcularMedia(8,  9, 10);
		a2.setStatus(true);
		
		
		System.out.println("\n-----------------------------------\n");
		
			
		
		Aluno a3 = new Aluno(3, "Sergio", "ADS", true);
		System.out.println("Matrícula: " + a3.getMatricula());
		System.out.println("Nome: " + a3.getNome());
		System.out.println("Curso: " + a3.getCurso());
		System.out.println("Status: " + a3.getStatus());
		System.out.println("Média: " + a3.getMediaGeral());
		a3.setCurso("ADS");
		a3.setStatus(true);
		a3.calcularMedia(7, 8, 9);
		
		
		
		
		
	}
	

}
