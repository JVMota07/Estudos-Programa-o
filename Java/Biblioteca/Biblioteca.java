public class Biblioteca{
	
	private Funcionario[] funcionarios;
	
	public Biblioteca(){
		
		funcionarios = new Funcionario[10];
	}
	
	public boolean adicionaFuncionario(Bibliotecario b){
		
		for(int i=0;i<funcionarios.length;i++){
			if(funcionarios[i] == null){
				funcionarios[i] = b;
				return true;
			}
		}
		return false;
	}
	
	public boolean adicionaFuncionario(Auxiliar aux){
		
		for(int i=0;i<funcionarios.length;i++){
			if(funcionarios[i] == null){
				funcionarios[i] = aux;
				return true;
			}
		}
		return false;
	}
	
	public boolean adicionaFuncionario(Atendente ate){
		
		for(int i=0;i<funcionarios.length;i++){
			if(funcionarios[i] == null){
				funcionarios[i] = ate;
				return true;
			}
		}
		return false;
	}
	
	public boolean excluiFuncionario(String nome){
		
		for(int i=0;i<funcionarios.length;i++){
			if(funcionarios[i] != null){
				if(funcionarios[i].getNome().equalsIgnoreCase(nome)){
					funcionarios[i] = null;
					return true;
				}
			}
		}
		return false;
	}
	
	public Funcionario buscaFuncionario(String nome){
		
		for (int i = 0; i < funcionarios.length; i++){
			if(funcionarios[i] != null){
				if(funcionarios[i].getNome().equalsIgnoreCase(nome)){
					return funcionarios[i];
				}
			}
		}
		return null;
	}
	
	public Double mostraSalario(String nome){
		
		Funcionario f = buscaFuncionario(nome);
		
		if(f == null){
			return 0.0;
		}
		
		if(f instanceof Bibliotecario){
			Bibliotecario b = (Bibliotecario) f;
			return b.calculaSalario();
		}
		
		if(f instanceof Auxiliar){
			Auxiliar aux = (Auxiliar) f;
			return aux.calculaSalario();
		}
		
		if(f instanceof Atendente){
			Atendente ate = (Atendente) f;
			return ate.calculaSalario();
		}
		return 0.0;
	}
	
	public String executaTarefa(Funcionario f,String texto){
		
		if(f instanceof Bibliotecario){
			Bibliotecario b = (Bibliotecario) f;
			return b.processarEmprestimo(texto);
		}
		
		if(f instanceof Auxiliar){
			Auxiliar aux = (Auxiliar) f;
			return aux.organizarLivros(texto);
		}
		
		if(f instanceof Atendente){
			Atendente ate = (Atendente) f;
			return ate.atenderUsuario(texto);
		}
		return "";
	}
	
	public Funcionario[] getFuncionario(){
		
		return this.funcionarios;
	}
	
	public void setFuncionario(Funcionario[] f){
		
		this.funcionarios = f;
	}
}

