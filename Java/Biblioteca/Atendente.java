public class Atendente extends Funcionario{
	
	private String turno;
	
	
	public Atendente(int registro,String turno,String nome,Double salario){
		
		super(nome,salario,registro);
		this.turno = turno;
	}
	
	@Override
	public Double calculaSalario(){
		
		Double salarioCalculado = getSalario();
		if(turno.equalsIgnoreCase("Noite")){
			salarioCalculado = getSalario() * 1.20;
		}
		return salarioCalculado * 0.90;
	}
	
	public String atenderUsuario(String usuario){
		
		return "Usuário " + usuario + " atendido no turno " + turno + ".";
	}
	
	public String getTurno(){
		
		return this.turno;
	}
	
	public void setTurno(String turno){
		
		this.turno = turno;
	}
}

