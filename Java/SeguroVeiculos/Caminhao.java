public class Caminhao extends Veiculo implements Manutencao {
	
	private int carga;

    public Caminhao(String modelo, int ano, Double consumo, int carga) {

        super(modelo, ano, consumo);
        this.carga = carga;
    }
    
    @Override
    public Double calcularCusto(Double distancia, Double precoCombustivel) {

        return (distancia / this.getConsumo()) * precoCombustivel;
    }
    
    public Double custoManutencao() {

        return 1500.0 + (100.0 * (2025 - this.getAno()));
    }
    
    public boolean precisaManutencao(int kmRodados) {

        if(kmRodados > 20000){
			return true;
		}
		return false;
    }
    
    public int getCarga(){
		
		return this.carga;
	}
	
	public void setCarga(int carga){
		
		this.carga = carga;
	}
}

