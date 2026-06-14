/*
 * Anna Laura 
 * Danilo Alegre
 * Diego Nogueira
 * Lívia Toledo
 * Miguel Prata
 * Thainá Gonçalves
 */
 
public class Matricula extends Arquivo {
	
	Aluno aluno;
	Curso curso;
	private boolean matriculado;
	
	public Matricula(){
		this.matriculado = false;
	}
	
	public Matricula(boolean matriculado){
		setMatriculado(matriculado);
	}
	
	public void setMatriculado(boolean matriculado){
		this.matriculado = matriculado;
	}
	
	public boolean isMatriculado(){
		return matriculado;
	}
	
	@Override
	public String toString () {
		return "aluno: " + aluno + ";\ncurso: " + curso + "; situacao: " + (matriculado ? "matriculado" : "pendente");
	}

	public String toFile () {
		return aluno.toFile() + getSeparador() + curso.toFile() + getSeparador() + matriculado;
	}
	
}

