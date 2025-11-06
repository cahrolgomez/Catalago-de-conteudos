public class Serie  extends Conteudo{
	private int temporadas;
	private int episodiosTemporada;
	
	public Serie(String tipo, int Id, String nome, int anoLancamento, String genero, int temporadas, int episodiosTemporada) {
		super("Serie", Id, nome, anoLancamento, genero);
		this.temporadas = temporadas;
		this.episodiosTemporada = episodiosTemporada;
	}

	public void exibirInfor() {
		System.out.println("Id: " + getId());
		System.out.println("Nome: " + getNome());
		System.out.println("Ano de Lançamento: " + getAnoLancamento());
		System.out.println("Genero: " + getGenero());
		System.out.println("Temporadas: " + getTemporadas());
		System.out.println("Episodios por Temporada: " + getEpisodiosTemporada());		
	}

	public int getTemporadas() {
		return temporadas;
	}

	public void setTemporadas(int temporadas) {
		this.temporadas = temporadas;
	}

	public int getEpisodiosTemporada() {
		return episodiosTemporada;
	}

	public void setEpisodiosTemporada(int episodiosTemporada) {
		this.episodiosTemporada = episodiosTemporada;
	}
	

}
