/*
 * Anna Laura 
 * Danilo Alegre
 * Diego Nogueira
 * Lívia Toledo
 * Miguel Prata
 * Thainá Gonçalves
 */

public class SolicitacaoAula extends Arquivo {
	
	Curso curso;
	Escola escola;
	private String status;
	
	public SolicitacaoAula(){
		this.status = status;
	}
	
	public SolicitacaoAula(String status){
		setStatus(status);
	}
	
	public void setStatus(String status){
		if(status == null){
			throw new IllegalArgumentException("Status nao pode ser nulo");
		}
		this.status = status;
	}
	
	public String getStatus(){
		return status;
	}
	
	@Override
	public String toString () {
		return "escola: " + escola + ";\n\t curso: " + curso + "; status da solicitacao: " + status;
	}

	public String toFile () {
		return escola.toFile() + getSeparador() + curso.toFile() + getSeparador() + status;
	}
	
}

