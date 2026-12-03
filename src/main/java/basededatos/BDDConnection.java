package basededatos;

import java.io.FileReader;
import java.io.IOException;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.Properties;

import modelo.Luchador;
import modelo.Usuario;

public class BDDConnection {
	private static BDDConnection instance;
	private Connection connection;

	private BDDConnection() throws Exception {
		connection = abrirConnection();
	}

	public Connection getConnection() {
		return connection;
	}

	public void setConnection(Connection connection) {
		this.connection = connection;
	}

	public static BDDConnection getInstance() throws Exception {
		if (instance == null) {
			instance = new BDDConnection();
		}
		return instance;
	}

	public void cerrarConexion() {
		try {
			connection.close();
		} catch (SQLException e) {
			e.printStackTrace();
		}
	}
	private Connection abrirConnection() throws Exception {
		Connection connection = null;
		Properties properties = new Properties();
		try {
			properties.load(new FileReader("src/main/resources/db.properties"));
			String driver = properties.getProperty("database.driver");
			String url = properties.getProperty("database.url");
			String usuario = properties.getProperty("database.user");
			String password = properties.getProperty("database.password");

			Class.forName(driver);
			connection = DriverManager.getConnection(url, usuario, password);
			connection.setAutoCommit(false);

		} catch (IOException | ClassNotFoundException | SQLException e) {
			e.printStackTrace();
			throw e;
		}
		return connection;
	}

	public ArrayList<Luchador> obtenerLuchadores() {
		ArrayList<Luchador> luchadores = new ArrayList<Luchador>();
		String stringSentencia = "SELECT * FROM LUCHADOR ORDER BY Id_Luchador";
		try (Statement statement = connection.createStatement();
				ResultSet resultSet = statement.executeQuery(stringSentencia)) {
			while (resultSet.next()) {
				Luchador luchador = new Luchador(resultSet.getInt("Id_Luchador"), resultSet.getString("Nombre"),
						resultSet.getString("Nacionalidad"), resultSet.getInt("Edad"), resultSet.getInt("Estatura"),
						resultSet.getInt("Peso"), resultSet.getInt("Potencia"), resultSet.getInt("Velocidad"),
						resultSet.getInt("Fisico"), resultSet.getString("Descripcion"));
				luchadores.add(luchador);
			}
		} catch (SQLException e) {
			e.printStackTrace();
		}
		return luchadores;
	}

	public ArrayList<Luchador> obtenerDesbloqueados(Usuario usuario) {
		ArrayList<Luchador> desbloqueados = new ArrayList<>();
		String sentencia = "SELECT L.Id_Luchador, L.Nombre, L.Edad, L.Nacionalidad, L.Estatura, L.Peso, L.Potencia, L.Velocidad, L.Fisico, L.Descripcion\r\n"
				+ "FROM LUCHADOR L\r\n" + "INNER JOIN DESBLOQUEO D ON L.Id_Luchador = D.Id_Luchador\r\n"
				+ "WHERE D.Id_Usuario = ?\r\n" + "ORDER BY L.Id_Luchador";

		try (PreparedStatement statement = connection.prepareStatement(sentencia)) {
			statement.setInt(1, usuario.getIdUsuario());
			try (ResultSet resultados = statement.executeQuery()) {
				while (resultados.next()) {
					Luchador nuevo = new Luchador(resultados.getInt("Id_Luchador"), resultados.getString("Nombre"),
							resultados.getString("Nacionalidad"), resultados.getInt("Edad"),
							resultados.getInt("Estatura"), resultados.getInt("Peso"), resultados.getInt("Potencia"),
							resultados.getInt("Velocidad"), resultados.getInt("Fisico"),
							resultados.getString("Descripcion"));

					desbloqueados.add(nuevo);
				}

			}

		} catch (SQLException e) {
			e.printStackTrace();
		}

		return desbloqueados;
	}

	public void actualizarEstadisticas(Usuario usuario) {

		String sentencia = "UPDATE USUARIO SET Total_Victorias = ?, Total_Derrotas = ? WHERE Id_Usuario = ?";
		try (PreparedStatement statement = connection.prepareStatement(sentencia)) {
			statement.setInt(1, usuario.getVictorias());
			statement.setInt(2, usuario.getDerrotas());
			statement.setInt(3, usuario.getIdUsuario());
			statement.executeUpdate();

			connection.commit();

		} catch (SQLException e) {
			e.printStackTrace();
			try {
				connection.rollback();

			} catch (SQLException e1) {
				e1.printStackTrace();
			}

		}

	}
	
	public void actualizarVictorias(Usuario usuario) {

		String sentencia = "UPDATE USUARIO SET Total_Victorias = ? WHERE Id_Usuario = ?";
		try (PreparedStatement statement = connection.prepareStatement(sentencia)) {
			statement.setInt(1, usuario.getVictorias());
			statement.setInt(2, usuario.getIdUsuario());
			statement.executeUpdate();

			connection.commit();

		} catch (SQLException e) {
			e.printStackTrace();
			try {
				connection.rollback();

			} catch (SQLException e1) {
				e1.printStackTrace();
			}

		}

	}
	
	public void actualizarDerrotas(Usuario usuario) {

		String sentencia = "UPDATE USUARIO SET Total_Derrotas = ? WHERE Id_Usuario = ?";
		try (PreparedStatement statement = connection.prepareStatement(sentencia)) {
			statement.setInt(1, usuario.getDerrotas());
			statement.setInt(2, usuario.getIdUsuario());
			statement.executeUpdate();

			connection.commit();

		} catch (SQLException e) {
			e.printStackTrace();
			try {
				connection.rollback();

			} catch (SQLException e1) {
				e1.printStackTrace();
			}

		}

	}

	public void insertarDesbloqueo(int id_Luchador, int id_Usuario ) {
		// Eliminar victorias y derrotas del desbloqueo
		String sentencia = "INSERT INTO DESBLOQUEO (Id_Luchador, Id_Usuario)" + "VALUES (?,?)";
		try (PreparedStatement statement = connection.prepareStatement(sentencia)) {
			statement.setInt(1, id_Luchador);
			statement.setInt(2, id_Usuario);
			statement.executeUpdate();

			connection.commit();
		} catch (SQLException e) {
			e.printStackTrace();
			try {
				connection.rollback();

			} catch (SQLException e1) {
				e1.printStackTrace();
			}

		}

	}
	
	public ArrayList<Usuario> obtenerUsuariosRanking () {
		String sentencia = """
				SELECT NOMBRE, TOTAL_VICTORIAS, TOTAL_DERROTAS FROM USUARIO
				ORDER BY Total_Victorias DESC, Total_Derrotas ASC
				LIMIT 10
				""";
		ArrayList<Usuario> usuarios = new ArrayList<Usuario>();
		try (Statement statement = connection.createStatement()) {
			ResultSet resultSet = statement.executeQuery(sentencia);
			while (resultSet.next()) {
				Usuario usuario = new Usuario();
				usuario.setNombre(resultSet.getString("Nombre"));
				usuario.setVictorias(resultSet.getInt("Total_Victorias"));
				usuario.setDerrotas(resultSet.getInt("Total_Derrotas"));
				
				usuarios.add(usuario);
			}
		} catch (SQLException e) {
			e.printStackTrace();
		}
		return usuarios;
	}

	public Usuario devolverUsuario(String nombre) {
		String sentencia = "SELECT * FROM USUARIO WHERE NOMBRE = ?";

		try (PreparedStatement statement = connection.prepareStatement(sentencia)) {
			statement.setString(1, nombre);

			try (ResultSet resultado = statement.executeQuery()) {
				if (resultado.next()) {
					Usuario usuario = new Usuario();
					usuario.setIdUsuario(resultado.getInt("Id_Usuario"));
					usuario.setNombre(resultado.getString("Nombre"));
					usuario.setContrasenia(resultado.getString("Contrasenia"));
					usuario.setVictorias(resultado.getInt("Total_Victorias"));
					usuario.setDerrotas(resultado.getInt("Total_Derrotas"));
					return usuario;
				}
			}
		} catch (SQLException e) {
			e.printStackTrace();
		}
		return null;
	}

	public void insertarUsuario(Usuario usuario) {
		String sentencia = "INSERT INTO USUARIO (Nombre, Contrasenia, Total_Victorias, Total_Derrotas) "
				+ "VALUES (?, ?, ?, ?)";

		try (PreparedStatement statement = connection.prepareStatement(sentencia)) {
			statement.setString(1, usuario.getNombre());
			statement.setString(2, usuario.getContrasenia());
			statement.setInt(3, usuario.getVictorias());
			statement.setInt(4, usuario.getDerrotas());
			int filas = statement.executeUpdate();
			connection.commit();

			System.out.println("Fila insertada: " + filas);
		} catch (SQLException e) {
			e.printStackTrace();
			try {
				connection.rollback();
			} catch (SQLException e1) {
				e1.printStackTrace();
			}
		}
	}

}
