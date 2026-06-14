/*
 * Anna Laura 
 * Danilo Alegre
 * Diego Nogueira
 * Lívia Toledo
 * Miguel Prata
 * Thainá Gonçalves
 */
 
public class Escola extends Arquivo {
	
	private String nome;
	private String municipio;
	private String responsavel;
	
	public Escola(){
		this.nome = nome;
		this.municipio = municipio;
		this.responsavel = responsavel;
	}
	
	public Escola(String nome, String municipio, String responsavel){
		setNome(nome);
		setMunicipio(municipio);
		setResponsavel(responsavel);
	}
	
	public void setNome(String nome){
		
		if ( nome == null || nome.length() < 3 ){
			throw new IllegalArgumentException("Nome nao pode estar vazio e deve ter pelo menos tres letras.");
		}
			
		this.nome = nome;
		
	}
	
	public void setMunicipio(String municipio){
		
		if ( municipio == null || municipio.length() < 3 ){
			throw new IllegalArgumentException("Municipio nao pode estar vazio e deve ter pelo menos tres letras.");
		}
			
		this.municipio = municipio;
		
	}
	
	public void setResponsavel(String responsavel){
		
		if ( responsavel == null || responsavel.length() < 2 ){
			throw new IllegalArgumentException("Nome do responsavel nao pode estar vazio e deve ter pelo menos duas letras.");
		}
			
		this.responsavel = responsavel;
		
	}
	
	public String getNome(){
		return nome;
	}
	
	public String getMunicipio(){
		return municipio;
	}
	
	public String getResponsavel(){
		return responsavel;
	}
	
	@Override
	public String toString () {
		return "nome da escola: " + nome + "; municipio: " + municipio + "; responsavel: " + responsavel;
	}
	
	public String toFile () {
		return nome + getSeparador() + municipio + getSeparador() + responsavel;
	}
}

