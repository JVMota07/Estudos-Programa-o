public class Normal extends Ingresso {
	
	private boolean pista;
	
	public Normal(Double valor,boolean pista){
		
		super(valor);
		this.pista = pista;
	}
	
	@Override
	public String mostraValor(){
		
		if(this.pista){
			return Double.toString(this.getValor() + (this.getValor() * 0.10));
		}else
			return Double.toString(this.getValor());
	}
	
	public boolean getPista(){
		
		return this.pista;
	}
	
	public void setPista(boolean pista){
		
		this.pista = pista;
	}
}

