public class CamaroteSuperior extends Vip{
	
	private char classe;
	
	
	public CamaroteSuperior(Double valor,Double adicional,char classe){
		
		super(valor,adicional);
		this.classe = classe;
	}
	
	
	@Override
	public String mostraValor(){
		
		if(this.classe == 'A'){
			return Double.toString(this.getValor() + getAdicional() * 1.75);
		}else
			return Double.toString(this.getValor() + getAdicional() * 1.50);
		
	}
	
	public char getClasse(){
		
		return this.classe;
	}
	
	public void setClasse(char classe){
		
		this.classe = classe;
	}
}

