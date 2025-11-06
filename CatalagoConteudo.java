import java.util.ArrayList;
import java.util.Scanner;

public class CatalagoConteudo {

	public static void main(String[] args) {
	Scanner leitor = new Scanner(System.in);
	
	ArrayList<Conteudo> catalago = new ArrayList<>();
	
	int opcao = 0;
	int numeroId = -1;
	do {
		GerenciadorConteudo.menu();
		numeroId = leitor.nextInt();
        leitor.nextLine();

        switch (numeroId) {
        case 1:
            if (numeroId == 1)
            do {
                GerenciadorConteudo.menuCadastro();
                opcao = leitor.nextInt();
                leitor.nextLine();
                
                switch (opcao) {
                    case 1:
                        catalago.add(GerenciadorConteudo.inserirFilmes(leitor));
                        System.out.println("Filme cadastrado com sucesso.");
                        break;
                    	
                    case 2:
                        catalago.add(GerenciadorConteudo.inserirSerie(leitor));
                        System.out.println("Série cadastrada com sucesso.");
                        break;
                    	
                    case 3:
                        catalago.add(GerenciadorConteudo.inserirDocumentario(leitor));
                        System.out.println("Documentário cadastrado com sucesso.");
                        break;
                        
                    case 4:
                        System.out.println("Voltando ao menu principal.");
                        break;
                        
                    default:
                        System.out.println("Opção inválida.");
                }
            } while (opcao != 4);
            break;
            
        case 2:
            if (catalago.isEmpty()) {
                System.out.println("Ainda não há conteúdo cadastrado.");
                break;
            }
            System.out.print("Digite o ID do conteúdo a ser buscado: ");
            int idBusca = leitor.nextInt();
            leitor.nextLine();
           
            boolean encontrado = false;
           
            for (Conteudo conteudo : catalago) {
                if (conteudo.getId() == idBusca) {
                    conteudo.exibirInfor();
                    encontrado = true;
                    break;
                }
            }
            if (!encontrado) {
                System.out.println("Nenhum conteúdo encontrado com esse ID.");
            }
            break;
            
        case 3:
            if (catalago.isEmpty()) {
                System.out.println("Ainda não há conteúdo cadastrado.");
                break;
            }
            System.out.print("Digite o ID do conteúdo a ser removido: ");
            int idRemover = leitor.nextInt();
            leitor.nextLine();
           
            boolean removido = false;
            for (int i = 0; i < catalago.size(); i++) {
                if (catalago.get(i).getId() == idRemover) {
                    catalago.remove(i);
                    removido = true;
                    break;
                }
            }

            if (removido) {
                System.out.println("Conteúdo removido com sucesso.");
            } else {
                System.out.println("Nenhum conteúdo encontrado com esse ID.");
            }    
            
        case 4:
                do {
                    GerenciadorConteudo.menuListar();
                    opcao = leitor.nextInt();
                    leitor.nextLine();

                    switch (opcao) {
                        case 1:
                        	if (catalago.isEmpty()) {
                                System.out.println("Ainda não há filmes cadastrados.");
                                break;
                            }else {
                            	for (Conteudo conteudoFilme : catalago) {
                                    if (conteudoFilme.getTipo().equals("Filme")) {
                                        conteudoFilme.exibirInfor();
                                    }
                                }
                                break;
                            } 

                        case 2:
                        	if (catalago.isEmpty()) {
                                System.out.println("Ainda não há series cadastradas.");
                                break;
                            }else {
                            	for (Conteudo conteudoSerie : catalago) {
                            		if (conteudoSerie.getTipo().equals("Serie")) {
                                    conteudoSerie.exibirInfor();
                                }
                            }
                            break;}

                        case 3:
                        	if (catalago.isEmpty()) {
                                System.out.println("Ainda não há documentarios cadastrados.");
                                break;
                            }else {
                            	for (Conteudo conteudoDocumentario : catalago) {
                                    if (conteudoDocumentario.getTipo().equals("Documentario")) {
                                        conteudoDocumentario.exibirInfor();
                                    }
                                }
                                break;
                            }
                        	
                        case 4: 
                        	if (catalago.isEmpty()) {
                                System.out.println("Ainda não há conteúdo cadastrado.");
                                break;
                            }else {
                            	for (Conteudo conteudos : catalago) {
                                    conteudos.exibirInfor();
                                }
                                break;
                            } 
                        	
                        case 5:
                            System.out.println("Voltando ao menu principal.");
                            break;

                        default:
                            System.out.println("Opção inválida!");
                    }
                } while (opcao != 5);
                break;
                
        }

	}while (numeroId != 0);
	
	leitor.close();

	}
}
