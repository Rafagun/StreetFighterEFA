package controladores;

import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;

import basededatos.BDDConnection;
import vista.VentanaPrincipal;

public class VentanaControlador extends WindowAdapter {

	private VentanaPrincipal ventana;
	private BDDConnection conexion;

	public VentanaControlador(VentanaPrincipal ventana) throws Exception {
		this.ventana = ventana;
		this.conexion = BDDConnection.getInstance();
		this.ventana.addWindowListener(this);
	}

	@Override
	public void windowClosing(WindowEvent e) {
		this.conexion.cerrarConexion();
		System.exit(0);
	}
}