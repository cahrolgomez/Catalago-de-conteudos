import java.util.Scanner;

public class GerenciadorConteudo {
	
	public static void menu() {
		 System.out.println("Escolha uma das opções a seguir: ");
	     System.out.println("1 - Cadastrar.");
         System.out.println("2 - Buscar pelo ID.");
         System.out.println("3 - Remover pelo ID.");
	     System.out.println("4 - Listar ");
         System.out.println("0 - Para encerrar.");
	}
	
	public static void menuCadastro() {
		System.out.println("1 - Cadastrar Filme. ");
		System.out.println("2 - Cadastar Serie. ");
		System.out.println("3 - Cadastrar Documentario. ");
		System.out.println("4 - Voltar ao menu principal. ");
	}
	
	public static void menuListar() {
		System.out.println("1 - Listar Filme. ");
		System.out.println("2 - Listar Serie. ");
		System.out.println("3 - Listar Documentario. ");
		System.out.println("4 - Listar todos os conteudos cadastrados. ");
		System.out.println("5 - Voltar ao menu principal. ");
	}
	
	public static void menuBuscar() {
		System.out.println("1 - Buscar Filme. ");
		System.out.println("2 - Buscar Serie. ");
		System.out.println("3 - Buscar Documentario. ");
		System.out.println("4 - Voltar ao menu principal. ");
	}
	
	public static void menuRemover() {
		System.out.println("1 - Remover Filme. ");
		System.out.println("2 - Remover Serie. ");
		System.out.println("3 - Remover Documentario. ");
		System.out.println("4 - Voltar ao menu principal. ");
	}
	
	public static Conteudo inserirFilmes(Scanner leitor) {
		try {
			System.out.println("Digite um id para o filme: ");
			int Id = leitor.nextInt();
			leitor.nextLine();
			
			System.out.println("Digite o nome do filme: ");
	        String nome = leitor.nextLine();
	    
	        System.out.println("Digite o ano de lançamento do filme: ");
	        int anoLancamento = leitor.nextInt();
	        leitor.nextLine();

	        System.out.println("Digite o gênero do filme: ");
	        String genero = leitor.nextLine();
	    
	        return new Filme("Filme", Id, nome, anoLancamento, genero);
	    
	     } catch (Exception e) {
	        System.out.println("Erro ao cadastrar filme. Verifique os dados.");
	        leitor.nextLine();
	        return null; 
	    }
	}
	
	public static Conteudo inserirSerie(Scanner leitor) {
		try {
			System.out.println("Digite um id para a Serie: ");
			int Id = leitor.nextInt();
			leitor.nextLine();
			
			System.out.println("Digite o nome da Serie: ");
	        String nome = leitor.nextLine();
	    
	        System.out.println("Digite o ano de lançamento da Serie: ");
	        int anoLancamento = leitor.nextInt();
	        leitor.nextLine();

	        System.out.println("Digite o gênero da Serie: ");
     	    String genero = leitor.nextLine();

	        System.out.println("Digite o número de temporadas da Serie: ");
	        int temporadas = leitor.nextInt();
	    
	        System.out.println("Digite o número de episodios por temporada: ");
	        int  episodiosTemporada = leitor.nextInt();

	        return new Serie("Serie", Id, nome, anoLancamento, genero, temporadas, episodiosTemporada);
	    
		 } catch (Exception e) {
		        System.out.println("Erro ao cadastrar Serie. Verifique os dados.");
		        leitor.nextLine();
		        return null; 
		    }
	}
	
	public static Conteudo inserirDocumentario(Scanner leitor) {
		try {
			System.out.println("Digite um id para o Documentario: ");
			int Id = leitor.nextInt();
			leitor.nextLine();
			
			System.out.println("Digite o nome do Documentario: ");
		    String nome = leitor.nextLine();
	    
	        System.out.println("Digite o ano de lançamento do Documentario: ");
	        int anoLancamento = leitor.nextInt();
	        leitor.nextLine();

	        System.out.println("Digite o gênero do Documentario: ");
	        String genero = leitor.nextLine();
	        
	        System.out.println("Digite o nome do tema do Documentario: ");
	        String tema = leitor.nextLine();
	    
	        return new Documentario ("Documentario", Id, nome, anoLancamento, genero, tema);
	    
		 } catch (Exception e) {
		        System.out.println("Erro ao cadastrar Documentario. Verifique os dados.");
		        leitor.nextLine();
		        return null; 
		    }
	}

}
