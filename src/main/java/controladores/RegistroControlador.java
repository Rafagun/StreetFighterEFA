package controladores;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import basededatos.BDDConnection;
import modelo.Usuario;
import vista.RegistroPanel;
import vista.VentanaPrincipal;

public class RegistroControlador implements ActionListener {
	private BDDConnection conexion;
	private Usuario user;
	private RegistroPanel registroPanel;
	private VentanaPrincipal ventana;
	private MenuControlador menuControlador;

	public RegistroControlador(VentanaPrincipal ventana) throws Exception {
		this.conexion = BDDConnection.getInstance();
		this.user = null;
		this.ventana = ventana;
		this.registroPanel = this.ventana.getRegistroPanel();

		this.registroPanel.getBtnCrearCuenta().addActionListener(this);
		this.registroPanel.getBtnVolver().addActionListener(this);
		this.registroPanel.getPwdRepetirContrasena().addActionListener(this);
		this.registroPanel.getChkMostrarContrasenia().addActionListener(this);

	}

	@Override
	public void actionPerformed(ActionEvent e) {

		if (e.getSource() == this.registroPanel.getBtnVolver()) {
			this.registroPanel.limpiar();
			this.ventana.cambiarPantalla("LOGIN");
		}

		if (e.getSource() == this.registroPanel.getBtnCrearCuenta()
				|| e.getSource() == this.registroPanel.getPwdRepetirContrasena()) {

			String nombre = this.registroPanel.getTxtUsuario().getText().trim();
			String contrasenia = new String(this.registroPanel.getPwdContrasena().getPassword());
			String contraseniaRepetida = new String(this.registroPanel.getPwdRepetirContrasena().getPassword());

			if (nombre.isBlank()) {
				this.registroPanel.getLblError().setVisible(true);
				this.registroPanel.getLblError().setText("El nombre es obligatorio");
				return;
			}
			if (contrasenia.isBlank()) {
				this.registroPanel.getLblError().setVisible(true);
				this.registroPanel.getLblError().setText("La contraseña es obligatoria");
				return;
			}
			if (contraseniaRepetida.isBlank()) {
				this.registroPanel.getLblError().setVisible(true);
				this.registroPanel.getLblError().setText("Repite la contraseña");
				return;
			}

			if (!contrasenia.equals(contraseniaRepetida)) {
				this.registroPanel.getLblError().setVisible(true);
				this.registroPanel.getLblError().setText("Las contraseñas no coinciden");
				return;
			}

			this.user = conexion.devolverUsuario(nombre);

			if (this.user != null) {
				this.registroPanel.getLblError().setVisible(true);
				this.registroPanel.getLblError().setText("El usuario introducido ya existe");
			} else {
				Usuario usuario = new Usuario();
				usuario.setNombre(nombre);
				usuario.setContrasenia(contrasenia);
				usuario.setVictorias(0);
				usuario.setDerrotas(0);

				this.conexion.insertarUsuario(usuario);
				this.user = this.conexion.devolverUsuario(nombre);
				if (this.user == null) {
					this.registroPanel.getLblError().setVisible(true);
					this.registroPanel.getLblError().setText("No se ha podido crear el usuario");
					return;
				}
				this.user.setDesbloqueados(this.conexion.obtenerDesbloqueados(this.user));
				this.ventana.setUsuario(this.user);
				this.ventana.getMenuPanel().getLblUsuario().setText("JUGADOR: " + this.user.getNombre().toUpperCase());
				this.registroPanel.limpiar();
				menuControlador.recargarMenu();
				this.ventana.cambiarPantalla("MENU");

			}
			
			


		}
		
		if (e.getSource() == this.registroPanel.getChkMostrarContrasenia()) {
			if (registroPanel.getChkMostrarContrasenia().isSelected()) {
				registroPanel.getPwdContrasena().setEchoChar((char) 0);
				registroPanel.getPwdRepetirContrasena().setEchoChar((char) 0);
			} else {
				registroPanel.getPwdContrasena().setEchoChar('•');
				registroPanel.getPwdRepetirContrasena().setEchoChar('•');
			}
		}

	}

	public MenuControlador getMenuControlador() {
		return menuControlador;
	}

	public void setMenuControlador(MenuControlador menuControlador) {
		this.menuControlador = menuControlador;
	}
	
	
}
