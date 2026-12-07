public class Bibliotecario extends Funcionario {
	
	private String cargo;
	
	
	public Bibliotecario(int registro,String cargo,String nome,Double salario){
		
		super(nome,salario,registro);
		this.cargo = cargo;
	}
	
	@Override
	public Double calculaSalario(){
		
		Double salarioCalculado = 0.0;
		if(cargo.equalsIgnoreCase("SENIOR")){
			salarioCalculado = getSalario() * 1.30;
		}
		if(cargo.equalsIgnoreCase("JUNIOR")){
			salarioCalculado = getSalario() * 1.10;
		}
		return salarioCalculado * 0.90;
	}
	
	public String processarEmprestimo(String titulo){
		
		return "Empréstimo de " + titulo + " processado por" + cargo + ".";
	}
	
	public String getCargo(){
		
		return this.cargo;
	}
	
	public void setCargo(String cargo){
		
		this.cargo = cargo;
	}
}

