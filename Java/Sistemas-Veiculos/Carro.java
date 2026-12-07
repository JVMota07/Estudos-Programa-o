public class Carro extends Veiculo{
	
	private boolean cambioAutomatico;
	
	public Carro(int passageiros,int combustivel,Double rendimento,boolean cambioAutomatico){
		
		super(passageiros,combustivel,rendimento);
		this.cambioAutomatico = cambioAutomatico;
	}
	
	@Override
	public Double autonomia(){
		
		if(cambioAutomatico){
			return this.getCombustivel() * this.getRendimento() * 0.90;
		}else
			return this.getCombustivel() * this.getRendimento();
	}
	
	
	public boolean getCambioAutomatico(){
		
		return this.cambioAutomatico;
	}
	
	public void setCambioAutomatico(boolean cambioAutomatico){
		
		this.cambioAutomatico = cambioAutomatico;
	}
	
	
	
}

