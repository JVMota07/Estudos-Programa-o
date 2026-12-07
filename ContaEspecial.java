public class ContaEspecial extends ContaBancaria {
	
	private Double limite;
	
	
	public ContaEspecial(Pessoa cliente,int numeroDaConta,Double saldo,Double limite){
		
		super(cliente,numeroDaConta,saldo);
		this.limite = limite;
	}
	
	public boolean sacar(Double valor){
		
		if(valor > 0 && this.getSaldo() + this.limite >= valor){
			this.setSaldo(this.getSaldo() - valor);
			return true;
		}
		return false;
	}
	
	public Double getLimite(){
		
		return this.limite;
	}
	
	public void setLimite(Double limite){
		
		this.limite = limite;
	}
	
	
}

