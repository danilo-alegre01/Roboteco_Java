/*
 * Anna Laura 
 * Danilo Alegre
 * Diego Nogueira
 * Lívia Toledo
 * Miguel Prata
 * Thainá Gonçalves
 */
 
public abstract class Curso extends Arquivo {
	
	private String descricao;
	private String nivel;
	private int cargaHoraria;
	
	public Curso(){
		this.descricao = descricao;
		this.nivel = nivel;
		this.cargaHoraria = cargaHoraria;
	}
	
	public Curso(String descricao, String nivel, int cargaHoraria){
		setDescricao(descricao);
		setNivel(nivel);
		setCargaHoraria(cargaHoraria);
	}
	
	public void setDescricao ( String descricao ) {
		if ( descricao == null || descricao.length() < 2 )
			throw new IllegalArgumentException("Descricao nao pode ser nulo e deve ter pelo menos duas letras.");
		this.descricao = descricao;
	}
	
	protected void setNivel(String nivel){
		this.nivel = nivel;
	}
	
	public void setCargaHoraria(int cargaHoraria){		
		this.cargaHoraria = cargaHoraria;
	}
	
	public String getDescricao () {
		return descricao;
	}
	
	public String getNivel(){
		return nivel;
	}
	
	public int getCargaHoraria(){
		return cargaHoraria;
	}
	
	@Override
	public String toString () {
		return "descricao: " + descricao + "; nivel: " + nivel + "; carga horaria: " + cargaHoraria + "h";
	}
	
	public String toFile () {
		return descricao + getSeparador() + nivel + getSeparador() + cargaHoraria;
	}
	
}

