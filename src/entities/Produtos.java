package entities;

public class Produtos {
	
	private String produto;
	private Double preco;
	private Integer quantidade;
	
	
	
	
	public Produtos() {
		
	}




	public Produtos(String produto, Double preco, Integer quantidade) {
		
		this.produto = produto;
		this.preco = preco;
		this.quantidade = quantidade;
	}




	public String getProduto() {
		return produto;
	}




	public void setProduto(String produto) {
		this.produto = produto;
	}




	public Double getPreco() {
		return preco;
	}




	public void setPreco(Double preco) {
		this.preco = preco;
	}




	public Integer getQuantidade() {
		return quantidade;
	}




	public void setQuantidade(Integer quantidade) {
		this.quantidade = quantidade;
	}




	public Double total() {
		return preco*quantidade;
	}

}
