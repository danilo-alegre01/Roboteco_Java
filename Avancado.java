/*
 * Anna Laura 
 * Danilo Alegre
 * Diego Nogueira
 * Lívia Toledo
 * Miguel Prata
 * Thainá Gonçalves
 */
 
public class Avancado extends Curso {
	
	public Avancado(){
		super();
		super.setNivel("Avancado");
	}
	
	public Avancado(String descricao, int cargaHoraria){
		super(descricao, "Avancado", cargaHoraria);
	}
	
	@Override
	public void setCargaHoraria(int cargaHoraria){
		if(cargaHoraria < 10){
			throw new IllegalArgumentException("Carga horária deve ser de pelo menos dez horas");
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

