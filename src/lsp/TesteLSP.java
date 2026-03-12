package lsp;

public class TesteLSP {
	public static void main(String[] args) {
		Funcionario f1 = new Funcionario("João", 1000f, LocalTrabalho.SP);
		imprimir(f1);
		
		Analista f2 = new Analista("Maria", 2000f, LocalTrabalho.RJ);
		imprimir(f2);
	}

	private static void imprimir(Funcionario funcionario) {
		System.out.println("Nome: " + funcionario.getNome());
		System.out.println("Salário: " + funcionario.getSalario());
		System.out.println("Local de Trabalho: " + funcionario.getLocal());
		
	}
}
