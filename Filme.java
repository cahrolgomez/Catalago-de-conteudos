public class Filme extends Conteudo {

	public Filme(String tipo, int Id, String nome, int anoLancamento, String genero) {
		super("Filme", Id, nome, anoLancamento, genero);
		}

	public void exibirInfor() {
		System.out.println("Id: " + getId());
		System.out.println("Nome: " + getNome());
		System.out.println("Ano de Lançamento: " + getAnoLancamento());
		System.out.println("Genero: " + getGenero());
	}
	

}
