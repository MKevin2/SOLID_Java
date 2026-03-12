package ocp;

public class Persistencia_CSV implements Persistencia {

	@Override
	public void persistir(Fatura fatura) {
		System.out.println("Salvando em CSV");
	}

}
