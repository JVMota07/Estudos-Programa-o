public class Moto extends Veiculo implements Seguro {
	
	private boolean partidaEletrica;
	
	public Moto(String modelo,int ano,Double consumo,boolean partidaEletrica){
		
		super(modelo,ano,consumo);
		this.partidaEletrica = partidaEletrica;
	}
	
	
	@Override
	public Double calcularCusto(Double distancia,Double precoCombustivel){
		
		Double custoCombustivel = (distancia /this.getConsumo()) * precoCombustivel;
		
		if(this.partidaEletrica){
			return custoCombustivel * 1.05;
		}
		return custoCombustivel;
	}
	
	
    public Double calcularPremioSeguro(){

        return 800.0 + (2025 - this.getAno()) * 30.0;
    }
    
    public String renovarSeguro() {

        return "Seguro da moto " + this.getModelo() + " renovado com sucesso!";
    }
	
	public boolean getPartidaEletrica(){
		
		return this.partidaEletrica;
	}
	
	public void setPartidaEletrica(boolean partidaEletrica){
		
		this.partidaEletrica = partidaEletrica;
	}
}

