package mainApp;

import javax.swing.JOptionPane;

import com.formdev.flatlaf.FlatDarkLaf;

import basededatos.BDDConnection;
import controladores.AyudaControlador;
import controladores.CombateControlador;
import controladores.DescripcionControlador;
import controladores.LoginControlador;
import controladores.MenuControlador;
import controladores.RegistroControlador;
import controladores.RutaControlador;
import controladores.SeleccionControlador;
import vista.RutaPanel;
import controladores.VentanaControlador;
import controladores.VictoriaControlador;
import sonido.Sonido;
import vista.VentanaPrincipal;

public class PrincipalApp {

	public static void main(String[] args) {
		FlatDarkLaf.setup();
		try {
			
	
			
			VentanaPrincipal frame = new VentanaPrincipal();
			frame.setVisible(true);
			Sonido sonido = new Sonido ();
			sonido.reproducirMusica("/sonidos/menu.wav");
			VentanaControlador ventanaControlador = new VentanaControlador(frame);
			LoginControlador loginControlador = new LoginControlador(frame);
			RegistroControlador registroControlador = new RegistroControlador(frame);
			CombateControlador combateControlador = new CombateControlador(frame, sonido);
			RutaControlador rutaControlador = new RutaControlador(frame, combateControlador);
			SeleccionControlador seleccionControlador = new SeleccionControlador(frame, combateControlador,rutaControlador);
			MenuControlador menuControlador = new MenuControlador(frame, seleccionControlador, sonido);
			DescripcionControlador descripcionControlador = new DescripcionControlador(frame);
			AyudaControlador ayudaControlador = new AyudaControlador(frame);
			VictoriaControlador victoriaControlador = new VictoriaControlador(frame);
			
			
			
			loginControlador.setMenuControlador(menuControlador);
			registroControlador.setMenuControlador(menuControlador);
			combateControlador.setMenuControlador(menuControlador);
			combateControlador.setRutaControlador(rutaControlador);
			combateControlador.setVictoriaControlador(victoriaControlador);
		
		} catch (Exception e) {
			JOptionPane.showMessageDialog(null,
					"No se puede conectar con la base de datos.\nArranca Docker y vuelve a abrir el juego.",
					"Error de conexión", JOptionPane.ERROR_MESSAGE);
			System.exit(0);
			e.printStackTrace();
		}
	}

}
