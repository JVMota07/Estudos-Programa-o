public abstract class Veiculo {
	
	private String modelo;
	private int ano;
	private Double consumo;
	
	public Veiculo(String modelo,int ano,Double consumo){
		
		this.modelo = modelo;
		this.ano = ano;
		this.consumo = consumo;
	}
	
	public abstract Double calcularCusto(Double distancia,Double precoCombustivel);
	
	public String getModelo(){
		
		return this.modelo;
	}
	
	public void setModelo(String modelo){
		
		this.modelo = modelo;
	}
	
	public int getAno(){
		
		return this.ano;
	}
	
	public void setAno(int ano){
		
		this.ano = ano;
	}
	
	public Double getConsumo(){
		
		return this.consumo;
	}
	
	public void setConsumo(Double consumo){
		
		this.consumo = consumo;
	}
	
}

