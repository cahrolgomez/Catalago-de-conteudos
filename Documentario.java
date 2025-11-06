public class Documentario extends Conteudo {
	private String tema;

	public Documentario(String tipo, int Id, String nome, int anoLancamento, String genero, String tema) {
		super("Documentario", Id, nome, anoLancamento, genero);
		this.tema = tema;
	}

	public void exibirInfor() {
		System.out.println("Id: " + getId());
		System.out.println("Nome: " + getNome());
		System.out.println("Ano de Lançamento: " + getAnoLancamento());
		System.out.println("Genero: " + getGenero());
		System.out.println("Tema: " + getTema());
		
	}

	public String getTema() {
		return tema;
	}

	public void setTema(String tema) {
		this.tema = tema;
	}

}
