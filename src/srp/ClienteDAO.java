package srp;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class ClienteDAO {

	public static List<Cliente> resgatarTodos() throws SQLException {
		List<Cliente> clientes = new ArrayList<Cliente>();
		Connection conn = FabricaDB.getConnection();
		PreparedStatement stmt = conn.prepareStatement("select * from clientes");
		
		ResultSet rs = stmt.getResultSet();
		while (rs.next()) {
			// Mapeamento do Resultado do BD para Objetos
			map(clientes, rs);
		}
		return clientes;
	}

	private static void map(List<Cliente> clientes, ResultSet rs) throws SQLException {
		Cliente c = new Cliente();
		c.setId(rs.getInt("Id"));
		c.setNome(rs.getString("nome"));
		clientes.add(c);
	}

}
