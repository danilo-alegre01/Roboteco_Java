/*
 * Anna Laura 
 * Danilo Alegre
 * Diego Nogueira
 * Lívia Toledo
 * Miguel Prata
 * Thainá Gonçalves
 */

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.List;
import java.util.Scanner;

public class Roboteco extends Arquivo {

	static Scanner leia    = new Scanner ( System.in );
	static Scanner leiaStr = new Scanner ( System.in );
	
	static int maxAlunos = 1000,
			   maxEscolas = 1000,
			   maxCursos = 50,
			   maxMatriculas = 1000,
			   maxSolicitacoes = 1000,
			   maxLinhas = 1000;
			   
	static Aluno alunos[] = new Aluno[maxAlunos];
	static Escola escolas[] = new Escola[maxEscolas];
	static Curso cursos[] = new Curso[maxCursos];
	static Matricula matriculas[] = new Matricula[maxMatriculas];
	static SolicitacaoAula solicitacoes[] = new SolicitacaoAula[maxSolicitacoes];
	
	static int qtdAlunos = 0,
			   qtdEscolas = 0,
			   qtdCursos = 0,
			   qtdMatriculas = 0,
			   qtdSolicitacoes = 0;
	
	static int opcao = 0,  i = 0, opcaoA = 0, opcaoE = 0, opcaoC = 0, opcaoM = 0, opcaoS = 0;
	
	static String opC  = "", ops = "";
	
	static String arqA = "alunos.txt",
				  arqE = "escolas.txt",
				  arqC = "cursos.txt",
				  arqM = "matriculas.txt",
				  arqS = "solicitacoes.txt";
	              
	static String separador = ";";
	
	public static void main (String[] args) throws IOException {
		
		carregarDados();
		do{
			menu();
			opcao = leia.nextInt();
			switch(opcao){
				
				case 1: 
					cadastrarAluno();
				break;
				
				case 2:
					cadastrarEscola();
				break;
				
				case 3: 
					cadastrarCurso();
				break;
				
				case 4:
					matricularAluno();
				break;
				
				case 5:
					solicitarAula();
				break;
				
				case 6:
					listarAlunos();
				break;
				
				case 7:
					listarEscolas();
				break;
				
				case 8:
					listarCursos();
				break;
				
				case 9:
					listarMatriculas();
				break;
				
				case 10:
					listarSolicitacoes();
				break;
				
				case 11:
					efetivarMatricula();
				break;
				
				case 12:
					analisarSolicitacao();
				break;
				
				case 13:
					System.out.print("\n\tFinalizando o programa!");
				break;
				
				default:
					System.out.print("\n\tOpcao invalida! Selecione outra...\n\n");
					opcao = 1;
			}
			
		}while(opcao != 13);
		
	}
	
	public static void menu(){
		System.out.println("===============================");
		System.out.print("\t----Roboteco----\n\n");
        System.out.print("|-----------------------------|\n");
        System.out.print("| 1 - Cadastrar aluno    		\n");
        System.out.print("| 2 - Cadastrar escola        \n");
        System.out.print("| 3 - Cadastrar curso         \n");
        System.out.print("| 4 - Matricular aluno        \n");
        System.out.print("| 5 - Solicitar aula        	\n");
        System.out.print("| 6 - Listar alunos	        \n");
        System.out.print("| 7 - Listar escolas       	\n");
        System.out.print("| 8 - Listar cursos 	        \n");
        System.out.print("| 9 - Listar matriculas       \n");
        System.out.print("| 10 - Listar solicitacoes    \n");
        System.out.print("| 11 - Efetivar matricula    	\n");
        System.out.print("| 12 - Atender solicitacao    \n");
        System.out.print("| 13 - Encerrar o programa    \n");
        System.out.print("|-----------------------------|\n");
        System.out.print("Digite uma opcao: ");
	}
	
	public static void cadastrarAluno(){
		if(qtdAlunos < maxAlunos){
			alunos[qtdAlunos] = new Aluno();
			
			System.out.println("\n===============================");
			System.out.println("-------Cadastro de aluno-------");
			System.out.println("===============================");
			
			System.out.print("Nome: ");
			alunos[qtdAlunos].setNome(leiaStr.nextLine());
			
			System.out.print("\nIdade: ");
			alunos[qtdAlunos].setIdade(leia.nextInt());
			
			if (qtdEscolas == 0) {
				System.out.print("\n\tNenhuma escola cadastrada!\n");
				return;
			}
			
			listarEscolas();
			System.out.print("\nSelecione uma escola: ");
			opcaoE = leia.nextInt();
			if ( ( opcaoE > 0 ) && ( opcaoE <= qtdEscolas )) {
				alunos[qtdAlunos].escola = escolas[opcaoE - 1];
			
				System.out.print("\n\tSalvar dados? [S/N]: ");
				if ( leiaStr.nextLine().equalsIgnoreCase ("S") ) {
					gravarNoArquivo ( arqA, alunos[qtdAlunos].toFile() );
					qtdAlunos++;
				}
			}else{
				System.out.print("\n\tOpcao invalida!\n");
			}
		}else{
			System.out.print("\n\tErro! Quantidade maxima de cadastros atingida...\n");
		}
	}
	
	public static void cadastrarEscola(){
		if(qtdEscolas < maxEscolas){
			escolas[qtdEscolas] = new Escola();
		
			System.out.println("\n===============================");
			System.out.println("-------Cadastro de escola-------");
			System.out.println("===============================");
			
			System.out.print("Nome da escola: ");
			escolas[qtdEscolas].setNome(leiaStr.nextLine());
			
			System.out.print("Municipio da escola: ");
			escolas[qtdEscolas].setMunicipio(leiaStr.nextLine());
			
			System.out.print("Responsavel da escola: ");
			escolas[qtdEscolas].setResponsavel(leiaStr.nextLine());
			
			System.out.print("\n\tSalvar dados? [S/N]: ");
			if ( leiaStr.nextLine().equalsIgnoreCase ("S") ) {
				gravarNoArquivo ( arqE, escolas[qtdEscolas].toFile() );
				qtdEscolas++;
			}
		}else{
			System.out.print("\n\tErro! Quantidade maxima de cadastros atingida...\n");
		}
	}
	
	public static void cadastrarCurso(){
		if(qtdCursos < maxCursos){
			System.out.println("\n===============================");
			System.out.println("-------Cadastro de curso-------");
			System.out.println("===============================");
			
			System.out.print("|-----------------------------|\n");
			System.out.print("| B - Nivel Basico    		\n");
			System.out.print("| I - Nivel Intermediario     \n");
			System.out.print("| A - Nivel Avancado       	\n");
			System.out.print("Digite uma opcao: ");
			
			opC = leiaStr.nextLine();
			
			if (opC.equalsIgnoreCase("B")) {
				cursos[qtdCursos] = new Basico();
			} else if (opC.equalsIgnoreCase("I")) {
				cursos[qtdCursos] = new Intermediario();
			} else if (opC.equalsIgnoreCase("A")) {
				cursos[qtdCursos] = new Avancado();
			} else {
				System.out.println("Opçao invalida.");
				return;
			}
			
			System.out.print("Descricao do curso: ");
			cursos[qtdCursos].setDescricao(leiaStr.nextLine());
			
			System.out.print("Carga horaria: ");
			cursos[qtdCursos].setCargaHoraria(leia.nextInt());
			
			System.out.print("\n\tSalvar dados? [S/N]: ");
			if ( leiaStr.nextLine().equalsIgnoreCase ("S") ) {
				gravarNoArquivo ( arqC, cursos[qtdCursos].toFile() );
				qtdCursos++;
			}
			
		}else {
			System.out.print("\n\tErro! Quantidade maxima de cadastros atingida...\n");
		}
	}
	
	public static void matricularAluno(){
		if(qtdMatriculas < maxMatriculas){
			matriculas[qtdMatriculas] = new Matricula();
			System.out.println("\n-------Matricular aluno-------");
			
			if (qtdAlunos == 0) {
				System.out.print("\n\tNenhum aluno cadastrado!\n");
				return;
			}

			if (qtdCursos == 0) {
				System.out.print("\n\tNenhum curso cadastrado!\n");
				return;
			}
			
			System.out.print("\nAluno: ");
			listarAlunos();
			System.out.print("\nSelecione um aluno: ");
			opcaoA = leia.nextInt();
			
			if ( ( opcaoA > 0 ) && ( opcaoA <= qtdAlunos )) {
				matriculas[qtdMatriculas].aluno = alunos[opcaoA - 1];
			}else{
				System.out.print("\n\tOpcao invalida!\n");
				return;
			}
			
			System.out.print("\nCurso: ");
			listarCursos();
			System.out.print("\nSelecione um curso: ");
			opcaoC = leia.nextInt();
			
			if ( ( opcaoC > 0 ) && ( opcaoC <= qtdCursos )) {
				matriculas[qtdMatriculas].curso = cursos[opcaoC - 1];
			}else{
				System.out.print("\n\tOpcao invalida!\n");
				return;
			}
			
			System.out.print("\n\tEfetivar matricula? [S/N]: ");
			if ( leiaStr.nextLine().equalsIgnoreCase ("S") ) {
				matriculas[qtdMatriculas].setMatriculado(true);
			}
			
			System.out.print("\n\tSalvar dados? [S/N]: ");
			if ( leiaStr.nextLine().equalsIgnoreCase ("S") ) {
				gravarNoArquivo ( arqM, matriculas[qtdMatriculas].toFile() );
				qtdMatriculas++;
			}
			
		}else {
			System.out.print("\n\tErro! Quantidade maxima de cadastros atingida...\n");
		}	
	}
	
	public static void solicitarAula(){
		if(qtdSolicitacoes < maxSolicitacoes){
			solicitacoes[qtdSolicitacoes] = new SolicitacaoAula();
			System.out.println("\n-------Solicitar aula-------");
			
			if (qtdEscolas == 0) {
				System.out.print("\n\tNenhuma escola cadastrada!\n");
				return;
			}

			if (qtdCursos == 0) {
				System.out.print("\n\tNenhum curso cadastrado!\n");
				return;
			}
						
			System.out.print("\nEscola: ");
			listarEscolas();
			System.out.print("\nSelecione uma escola: ");
			opcaoE = leia.nextInt();
			
			if ( ( opcaoE > 0 ) && ( opcaoE <= qtdEscolas )) {
				solicitacoes[qtdSolicitacoes].escola = escolas[opcaoE - 1];
			}else{
				System.out.print("\n\tOpcao invalida!\n");
				return;
			}
			
			System.out.print("\nCurso: ");
			listarCursos();
			System.out.print("\nSelecione um curso: ");
			opcaoC = leia.nextInt();
			if ( ( opcaoC > 0 ) && ( opcaoC <= qtdCursos )) {
				solicitacoes[qtdSolicitacoes].curso = cursos[opcaoC - 1];
			}else{
				System.out.print("\n\tOpcao invalida!\n");
				return;
			}
			
			solicitacoes[qtdSolicitacoes].setStatus("Pendente");
			
			System.out.print("\n\tSalvar dados? [S/N]: ");
			if ( leiaStr.nextLine().equalsIgnoreCase ("S") ) {
				gravarNoArquivo ( arqS, solicitacoes[qtdSolicitacoes].toFile() );
				qtdSolicitacoes++;
			}
		}			
	}
	
	public static void efetivarMatricula() throws IOException {
		System.out.println("\n-------Efetivar matricula-------");
		
		int contador = 0;
		
		for(i = 0; i < qtdMatriculas; i++){
			if(matriculas[i].isMatriculado() != true){
				System.out.println("\n" + ( i + 1 ) + ") " + matriculas[i] + "\n");
				contador++;
			}
		}
		
		if(contador >= 1){
			System.out.print("\nSelecione uma matricula: ");
			opcaoM = leia.nextInt();
			
			if ( ( opcaoM > 0 ) && ( opcaoM <= qtdMatriculas ) && matriculas[opcaoM - 1].isMatriculado() == false) {
				String oldM = matriculas[opcaoM-1].toFile ();
				System.out.print("\n\tEfetivar matricula? [S/N]: ");
				
				if (leiaStr.nextLine().equalsIgnoreCase("S")) {
					matriculas[opcaoM - 1].setMatriculado(true);
					alterarArquivo(arqM, oldM, matriculas[opcaoM - 1].toFile());
				} else {
					System.out.println("\n\tOperacao cancelada.");
				}

			}else{
				System.out.print("\n\tOpcao invalida!\n");
				return;
			}
		}else{
			System.out.println("\nNenhuma matricula pendente\n");
		}
	}

	public static void analisarSolicitacao() throws IOException {
		System.out.println("\n-------Analisar solicitacoes-------");
		
		int contador = 0;
		
		for(i = 0; i < qtdSolicitacoes; i++){
			if(solicitacoes[i].getStatus().equalsIgnoreCase("Pendente")){
				System.out.println("\n" + ( i + 1 ) + ") " + solicitacoes[i] + "\n");
				contador++;
			}
		}
		
		if(contador >= 1){
			System.out.print("\nSelecione uma solicitacao: ");
			opcaoS = leia.nextInt();
			
			
			if ( ( opcaoS > 0 ) && ( opcaoS <= qtdSolicitacoes ) && (solicitacoes[opcaoS - 1].getStatus().equalsIgnoreCase("Pendente"))) {
				String oldS = solicitacoes[opcaoS-1].toFile ();
				
				System.out.print("|--------------------|\n");
				System.out.print("| A - Aprovar  		\n");
				System.out.print("| C - Cancelar	    \n");
				System.out.print("Digite uma opcao: ");
			
				ops = leiaStr.nextLine();
								
				if(ops.equalsIgnoreCase("A")){
					solicitacoes[opcaoS-1].setStatus("Aprovado");
					System.out.println("\nSolicitacao aprovada!");
				}else if(ops.equalsIgnoreCase("C")){
					solicitacoes[opcaoS-1].setStatus("Cancelado");
					System.out.println("\nSolicitacao cancelada!");
				}else{
					System.out.print("\n\tOpcao invalida!\n");
					return;
				}
								
				alterarArquivo(arqS, oldS, solicitacoes[opcaoS-1].toFile());
			} else {
				System.out.print("\n\tOpcao invalida!\n");
				return;
			}
			
		}else{
				System.out.println("\nNenhuma solicitacao pendente\n");
		}
	}
	
	
	
	public static void listarAlunos(){
		System.out.println("\n===============================");
		System.out.println("------Listagem de alunos------");
		System.out.println("===============================");
		for(i = 0; i < qtdAlunos; i++){
			System.out.println("\n\t" + ( i + 1 ) + ") " + alunos[i] + "\n");
		}
	}
	
	public static void listarEscolas(){
		System.out.println("\n===============================");
		System.out.println("-------Listagem de escolas-------");
		System.out.println("===============================");
		for(i = 0; i < qtdEscolas; i++){
			System.out.println("\n\t" + ( i + 1 ) + ") " + escolas[i] + "\n");
		}
	}
	
	public static void listarCursos(){
		System.out.println("\n===============================");
		System.out.println("-------Listagem de cursos-------");
		System.out.println("===============================");
		for(i = 0; i < qtdCursos; i++){
			System.out.println("\n\t" + ( i + 1 ) + ") " + cursos[i] + "\n");
		}
	}
	
	public static void listarMatriculas(){
		System.out.println("\n===============================");
		System.out.println("-----Listagem de matriculas-----");
		System.out.println("===============================");
		for(i = 0; i < qtdMatriculas; i++){
			System.out.println("\n" + ( i + 1 ) + ") " + matriculas[i] + "\n");
		}
	}
	
	public static void listarSolicitacoes(){
		System.out.println("\n===============================");
		System.out.println("-------Listagem de solicitacoes-------");
		System.out.println("===============================");
		for(i = 0; i < qtdSolicitacoes; i++){
			System.out.println("\n\t" + ( i + 1 ) + ") " + solicitacoes[i] + "\n");
		}
	}
	
	public static void carregarDados(){
		
		//Escolas
		String linhasE[] = lerDoArquivo ( arqE );
		for ( int i = 0 ; i < linhasE.length ; i++ ) {
			if ( linhasE[i] != null ) {
				if ( qtdEscolas < maxEscolas ) {
					String campos[] = linhasE[i].split ( separador );
						escolas[qtdEscolas] = new Escola();
						escolas[qtdEscolas].setNome  ( campos[0] );
						escolas[qtdEscolas].setMunicipio ( campos[1] );
						escolas[qtdEscolas].setResponsavel ( campos[2] );
						qtdEscolas++;
				} else {
					System.out.print("\n\tErro! Quantidade maxima de cadastros atingida...\n");
				}
			}
		}
		
		
		//Alunos
		String linhasA[] = lerDoArquivo ( arqA );
		for ( int i = 0 ; i < linhasA.length ; i++ ) {
			if ( linhasA[i] != null ) {
				if ( qtdAlunos < maxAlunos ) {
					String campos[] = linhasA[i].split ( separador );
						alunos[qtdAlunos] = new Aluno();
						alunos[qtdAlunos].setNome  ( campos[0] );
						alunos[qtdAlunos].setIdade ( Integer.parseInt ( campos[1] ) );
						
						int idE = -1;
						for(int e = 0; e < qtdEscolas; e++){
							if(escolas[e] != null && campos[2].equalsIgnoreCase(escolas[e].getNome())){
								idE = e;
								e = qtdEscolas;
							}
						}
						
						if (idE != -1) {
							alunos[qtdAlunos].escola = escolas[idE];
						} else {
							System.out.println("\n\tEscola não encontrada: " + campos[2]);
						}
						
						qtdAlunos++;
				} else {
					System.out.print("\n\tErro! Quantidade maxima de cadastros atingida...\n");
				}
			}
		}
		
		//Cursos
		String linhasC[] = lerDoArquivo ( arqC );
		for ( int i = 0 ; i < linhasC.length ; i++ ) {
			if ( linhasC[i] != null ) {
				if ( qtdCursos < maxCursos ) {
					String campos[] = linhasC[i].split ( separador );
						if(campos[1].equals("Basico")){
							cursos[qtdCursos] = new Basico();
							cursos[qtdCursos].setDescricao(campos[0]);
							cursos[qtdCursos].setCargaHoraria(Integer.parseInt ( campos[2] ));
						}else if(campos[1].equals("Intermediario")){
							cursos[qtdCursos] = new Intermediario();
							cursos[qtdCursos].setDescricao(campos[0]);
							cursos[qtdCursos].setCargaHoraria(Integer.parseInt ( campos[2] ));
						}else{
							cursos[qtdCursos] = new Avancado();
							cursos[qtdCursos].setDescricao(campos[0]);
							cursos[qtdCursos].setCargaHoraria(Integer.parseInt ( campos[2] ));
						}
						qtdCursos++;
				} else {
					System.out.print("\n\tErro! Quantidade maxima de cadastros atingida...\n");
				}
			}
		}
		
		//Matriculas
		String linhasM[] = lerDoArquivo ( arqM );
		for ( int i = 0 ; i < linhasM.length ; i++ ) {
			if ( linhasM[i] != null ) {
				if ( qtdMatriculas < maxMatriculas ) {
					String campos[] = linhasM[i].split ( separador );
					
					matriculas[qtdMatriculas] = new Matricula();
					
					for(int a = 0; a < qtdAlunos; a++){
						if(campos[0].equalsIgnoreCase(alunos[a].getNome())){
							matriculas[qtdMatriculas].aluno = alunos[a];
						}
					}
					
					for(int c = 0; c < qtdCursos; c++){
						if(campos[3].equalsIgnoreCase(cursos[c].getDescricao())){
							matriculas[qtdMatriculas].curso = cursos[c];
						}
					}
					
					if (matriculas[qtdMatriculas].aluno != null && matriculas[qtdMatriculas].curso != null) {
						matriculas[qtdMatriculas].setMatriculado(Boolean.parseBoolean(campos[6]));
						qtdMatriculas++;
					} else {
						System.out.println("\n\tErro ao carregar matricula. Aluno ou curso nao encontrado.");
					}
					
				} else {
					System.out.print("\n\tErro! Quantidade maxima de cadastros atingida...\n");
				}
			}
		}
		
		//Solicitacoes
		String linhasS[] = lerDoArquivo ( arqS );
		for ( int i = 0 ; i < linhasS.length ; i++ ) {
			if ( linhasS[i] != null ) {
				if ( qtdSolicitacoes < maxSolicitacoes ) {
					String campos[] = linhasS[i].split ( separador );
					
					solicitacoes[qtdSolicitacoes] = new SolicitacaoAula();
					
					for(int e = 0; e < qtdEscolas; e++){
						if(campos[0].equalsIgnoreCase(escolas[e].getNome())){
							solicitacoes[qtdSolicitacoes].escola = escolas[e];
						}
					}
					
					for(int c = 0; c < qtdCursos; c++){
						if(campos[3].equalsIgnoreCase(cursos[c].getDescricao())){
							solicitacoes[qtdSolicitacoes].curso = cursos[c];
						}
					}
					
					if (solicitacoes[qtdSolicitacoes].escola != null && solicitacoes[qtdSolicitacoes].curso != null) {
						solicitacoes[qtdSolicitacoes].setStatus(campos[6]);
						qtdSolicitacoes++;
					} else {
						System.out.println("\n\tErro ao carregar solicitacao. Escola ou curso nao encontrado.");
					}
				} else {
					System.out.print("\n\tErro! Quantidade maxima de cadastros atingida...\n");
				}
			}
		}
		
	}
	
	public static void gravarNoArquivo ( String arquivo, String dado ) {
		try {
			FileWriter     fw = new FileWriter     ( arquivo, true );
			BufferedWriter bw = new BufferedWriter ( fw );
			bw.write   ( dado );
			bw.newLine ();
			bw.close ();
			fw.close ();
			System.out.println("\n\tSalvo!\n\t\tDados cadastrados com sucesso!");
		} catch ( IOException ex ){
			System.out.println("\n\tErro ao escrever no arquivo: " + arquivo + "!");
		}
	}
	
	public static String[] lerDoArquivo ( String arquivo ) {
		String linhas[] = new String[maxLinhas];
		int    controle = 0; 
		try {
			FileReader     fr = new FileReader     ( arquivo );
			BufferedReader br = new BufferedReader ( fr );
			while ( br.ready () ) {
				linhas[controle++] = br.readLine();
			}
			br.close();
			fr.close();
		} catch ( IOException ex ) {
			System.out.println("\n\tErro ao ler o arquivo: " + arquivo + "!");
		}
		return linhas;
	}
	
	public static void alterarArquivo ( String file, String oldValue, String newValue ) throws IOException {
		try {
			File diretorio = new File ( "" );  
			Path path = Paths.get ( diretorio.getAbsolutePath () + "/" + file );
			List<String> linhas = Files.readAllLines ( path );
			for ( int i = 0 ; i < linhas.size () ; i++ ) {
				if ( linhas.get ( i ).equals ( oldValue ) ) {
					linhas.remove ( i );
					linhas.add    ( i, newValue );
				}
			}
			Files.write(path, linhas);
			System.out.println("\n\tSalvo!\nDados alterados com sucesso!");
		} catch ( IOException ex ){
			System.out.println("\n\tErro ao escrever no arquivo: " + file + "!");
		}		
	}
	
}

