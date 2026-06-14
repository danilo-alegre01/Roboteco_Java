/*
 * Anna Laura 
 * Danilo Alegre
 * Diego Nogueira
 * Lívia Toledo
 * Miguel Prata
 * Thainá Gonçalves
 */
 
public class Basico extends Curso {
	
	public Basico(){
		super();
		super.setNivel("Basico");
	}
	
	public Basico(String descricao, int cargaHoraria){
		super(descricao, "Basico", cargaHoraria);
	}
	
	@Override
	public void setCargaHoraria(int cargaHoraria){
		if(cargaHoraria < 4){
			throw new IllegalArgumentException("Carga horária deve ser de pelo menos quatro horas");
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

