package lsp;

public class TesteLSP {
	public static void main(String[] args) {
		Funcionario f1 = new Funcionario("João", 1000f, LocalTrabalho.SP);
		imprimir(f1);
		
		Analista f2 = new Analista("Maria", 2000f, LocalTrabalho.RJ);
		imprimir(f2);
		
		Vendedor f3 = new Vendedor("Maria", 2000f);
		imprimir(f3);
	}

	private static void imprimir(Funcionario funcionario) {
		System.out.println("Nome: " + funcionario.getNome());
		System.out.println("Salário: " + funcionario.getSalario());
		System.out.println("Local de Trabalho: " + funcionario.getLocal());
		
	}
}
