package controladores;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;

import javax.swing.table.DefaultTableModel;

import basededatos.BDDConnection;
import modelo.Partida;
import modelo.Usuario;
import sonido.Sonido;
import vista.MenuPanel;
import vista.VentanaPrincipal;

public class MenuControlador implements ActionListener {

	private MenuPanel menuPanel;
	private VentanaPrincipal ventana;
	private BDDConnection conexion;
	private SeleccionControlador seleccionControlador;
	private Sonido sonido;

	public MenuControlador(VentanaPrincipal ventana, SeleccionControlador seleccionControlador, Sonido sonido) throws Exception {
		this.conexion = BDDConnection.getInstance();
		this.ventana = ventana;
		this.menuPanel = ventana.getMenuPanel();
		this.sonido= sonido;
		this.menuPanel.getBtnSonido().addActionListener(this);
		this.seleccionControlador = seleccionControlador;
		this.menuPanel.getBtnAyuda().addActionListener(this);
		this.menuPanel.getBtnEnfrentamiento().addActionListener(this);
		this.menuPanel.getBtnHistoria().addActionListener(this);
		this.menuPanel.getBtnPersonajes().addActionListener(this);
		this.menuPanel.getBtnCerrarSesion().addActionListener(this);
	}

	public void actionPerformed(ActionEvent e) {

		if (e.getSource() == this.menuPanel.getBtnAyuda()) {
			this.ventana.cambiarPantalla("AYUDA");
		}

		if (e.getSource() == this.menuPanel.getBtnEnfrentamiento()) {

			Usuario usuario = this.ventana.getUsuario();
			Partida partida = new Partida(usuario, false, this.conexion.obtenerLuchadores());
			this.ventana.setPartida(partida);
			this.seleccionControlador.prepararSeleccion();
			this.ventana.cambiarPantalla("SELECCION");
		}

		if (e.getSource() == this.menuPanel.getBtnHistoria()) {
			Usuario usuario = this.ventana.getUsuario();
			Partida partida = new Partida(usuario, true, this.conexion.obtenerLuchadores());
			this.ventana.setPartida(partida);
			this.seleccionControlador.prepararSeleccion();
			this.ventana.cambiarPantalla("SELECCION");

		}

		if (e.getSource() == this.menuPanel.getBtnPersonajes()) {
			this.ventana.cambiarPantalla("DESCRIPCION");
		}

		if (e.getSource() == this.menuPanel.getBtnCerrarSesion()) {
			this.ventana.setUsuario(null);
			this.ventana.setPartida(null);
			this.ventana.getLoginPanel().limpiar();
			this.ventana.cambiarPantalla("LOGIN");
		}
		
		if(e.getSource()== this.menuPanel.getBtnSonido()) {
			this.sonido.alternarSilencio();
			this.menuPanel.actualizarIconoSonido(this.sonido.isSilenciado());
			this.ventana.getCombatePanel().actualizarIconoSonido(this.sonido.isSilenciado());
		}

	}
	
	public void recargarTabla () {
		menuPanel.getRankingRenderer().setNombreUsuario(ventana.getUsuario().getNombre());
		DefaultTableModel modelRanking = menuPanel.getModeloRanking();
		modelRanking.setRowCount(0);
		try {
			ArrayList<Usuario> usuariosRanking = BDDConnection.getInstance().obtenerUsuariosRanking();
			for (Usuario usuario: usuariosRanking) {
				Object [] object = {usuario.getNombre(), usuario.getVictorias(), usuario.getDerrotas()};
				modelRanking.addRow(object);
			}
		
		} catch (Exception e) {
			e.printStackTrace();
		}
	}
	
	public void recargarMenu() {
		recargarTabla();
		recargarUsuarioLabels();
	}
	
	public void recargarUsuarioLabels() {
		menuPanel.getLblVictorias().setText(String.valueOf(ventana.getUsuario().getVictorias()));
		menuPanel.getLblDerrotas().setText(String.valueOf(ventana.getUsuario().getDerrotas()));
	}

}
