/*
 * Anna Laura 
 * Danilo Alegre
 * Diego Nogueira
 * Lívia Toledo
 * Miguel Prata
 * Thainá Gonçalves
 */
 
public class Intermediario extends Curso {
	
	public Intermediario(){
		super();
		super.setNivel("Intermediario");
	}
	
	public Intermediario(String descricao, int cargaHoraria){
		super(descricao, "Intermediario", cargaHoraria);
	}
	
	@Override
	public void setCargaHoraria(int cargaHoraria){
		if(cargaHoraria < 8){
			throw new IllegalArgumentException("Carga horária deve ser de pelo menos oito horas");
		}
		
		super.setCargaHoraria(cargaHoraria);
	}
	
	@Override
	public String toString () {
		return super.toString();
	}

	@Override
	public String toFile () {
		return super.toFile();
	}
}

