package criarUmaClasseAluno;

public class Aluno {

	//atributos
private int matricula;
private String nome;
private String curso;
private boolean status;
private float mediaGeral;


//construtor
public Aluno() {
	System.out.println("Objeto Aluno criado!");
}

public Aluno(int matricula, String nome, String curso, boolean status) {
	this.matricula = matricula;
	this.nome = nome;
	this.curso = curso;
	this.status = status;
}

//getters and setters

//metodos modificadores 


public int getMatricula() {
	return this.matricula;
}

public void setMatricula(int matricula) {
	this.matricula = matricula;
}


public String getNome(){
    return this.nome;
}


public void setNome(String nome) {
	this.nome = nome;
}

public String getCurso() {
	return this.curso;
}
	
public void setCurso(String curso) {
	this.curso = curso;
	}

public boolean getStatus() {
	return this.status;
}

public void setStatus(boolean status) {
	this.status = status;
}


public float getMediaGeral() {
	return this.mediaGeral;
}

public void setMediaGeral(float mediaGeral) {
	this.mediaGeral = mediaGeral;
}


//metodo operacional (simples)


public void calcularMedia(float n1, float n2, float n3) {
	this.mediaGeral = (n1+n2+n3)/3;	
}












}