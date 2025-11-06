public abstract class Conteudo {
	private String tipo;
	private int Id;
	private String nome;
	private int anoLancamento;
	private String genero;
	
	public Conteudo(String tipo, int Id, String nome, int anoLancamento, String genero) {
		this.tipo = tipo;
		this.Id = Id;
		this.nome = nome;
		this.anoLancamento = anoLancamento;
		this.genero = genero;
	}
	
	public abstract void exibirInfor();
	
	public String getTipo() {
		return tipo;
	}

	public void setTipo(String tipo) {
		this.tipo = tipo;
	}

	public int getId() {
		return Id;
	}

	public void setId(int id) {
		Id = id;
	}

	public String getNome() {
		return nome;
	}

	public void setNome(String nome) {
		this.nome = nome;
	}

	public int getAnoLancamento() {
		return anoLancamento;
	}

	public void setAnoLancamento(int anoLancamento) {
		this.anoLancamento = anoLancamento;
	}

	public String getGenero() {
		return genero;
	}

	public void setGenero(String genero) {
		this.genero = genero;
	}
	
}