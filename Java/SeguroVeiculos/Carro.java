public class Carro extends Veiculo implements Seguro,Manutencao {
	
	private boolean arCondicionado;

    public Carro(String modelo, int ano, Double consumo,boolean arCondicionado) {

        super(modelo, ano, consumo);
        this.arCondicionado = arCondicionado;
    }
    
    @Override
    public Double calcularCusto(Double distancia, Double precoCombustivel) {

        Double custoCombustivel = (distancia / this.getConsumo()) * precoCombustivel;

        if (this.arCondicionado) {
            return custoCombustivel * 1.10;
        }

        return custoCombustivel;
    }
    
    public Double custoManutencao() {

        return 500.0 + (50.0 * (2025 - this.getAno()));
    }
    
    public boolean precisaManutencao(int kmRodados) {

        if(kmRodados > 10000){
			return true;
		}
		return false;
    }
    
    public Double calcularPremioSeguro() {

        return 2000.0 + (2025 - this.getAno()) * 50.0;
    }
    
    public String renovarSeguro() {

       return "Seguro do carro " + this.getModelo() + " renovado com sucesso!";
    }

    
    public boolean getArCondicionado(){
		
		return this.arCondicionado;
	}
	
	public void setArCondicionado(boolean arCondicionado){
		
		this.arCondicionado = arCondicionado;
	}
}

