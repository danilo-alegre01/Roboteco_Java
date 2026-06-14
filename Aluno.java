/*
 * Anna Laura 
 * Danilo Alegre
 * Diego Nogueira
 * Lívia Toledo
 * Miguel Prata
 * Thainá Gonçalves
 */

public class Aluno extends Arquivo {
	
	Escola escola;
	
	private String nome;
	private int idade;
	
	public Aluno(){
		this.nome = nome;
		this.idade = idade;
	}
	
	public Aluno (String nome, int idade){
		setNome(nome);
		setIdade(idade);
	}
			
	public void setNome(String nome){
		
		if ( nome == null || nome.length() < 2 ){
			throw new IllegalArgumentException("Nome nao pode estar vazio e deve ter pelo menos duas letras.");
		}
			
		this.nome = nome;
		
	}
	
	public void setIdade(int idade){
		
		if(idade < 6 || idade > 16){
			throw new IllegalArgumentException("Idade invalida");
		}
		
		this.idade = idade;
		
	}
	
	public String getNome(){
		return nome;
	}
	
	public int getIdade(){
		return idade;
	}
	
	@Override
	public String toString () {
		return "nome do aluno: " + nome + "; idade: " + idade + "; escola: " + (escola != null ? escola.getNome() : "Sem escola");
	}
	
	public String toFile () {
		return nome + getSeparador() + idade + getSeparador() + escola.getNome();
	}
	
}

