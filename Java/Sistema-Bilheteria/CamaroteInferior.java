public class CamaroteInferior extends Vip{
	
	private String localizacao;
	
	public CamaroteInferior(Double valor,Double adicional,String localizacao){
		
		super(valor,adicional);
		this.localizacao = localizacao;
	}
	
	@Override
	public String mostraValor(){
		
		if(this.localizacao.equalsIgnoreCase("lateral")){
			return Double.toString(this.getValor() + this.getAdicional() + 0.20 * (this.getValor() + this.getAdicional()));
		}else
			return Double.toString(this.getValor() + this.getAdicional() + 0.35 * (this.getValor() + this.getAdicional()));
	}
	
	public String getLocalizacao(){
		
		return this.localizacao;
	}
	
	public void setLocalizacao(String localizacao){
		
		this.localizacao = localizacao;
	}
}

