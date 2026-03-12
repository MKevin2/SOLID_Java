package srp;

import java.sql.SQLException;
import java.util.List;

public class ListaCliente {
	
	public void listarClientes() throws SQLException {
		List<Cliente> clientes = ClienteDAO.resgatarTodos();
		
		for (Cliente c : clientes) {
			System.out.println(c);
		}
		
	}
}
