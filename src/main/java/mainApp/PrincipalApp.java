package mainApp;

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
import vista.VentanaPrincipal;

public class PrincipalApp {

	public static void main(String[] args) {
		FlatDarkLaf.setup();
		try {
			VentanaPrincipal frame = new VentanaPrincipal();
			frame.setVisible(true);
			LoginControlador loginControlador = new LoginControlador(frame);
			RegistroControlador registroControlador = new RegistroControlador(frame);
			CombateControlador combateControlador = new CombateControlador(frame);
			RutaControlador rutaControlador = new RutaControlador(frame, combateControlador);
			SeleccionControlador seleccionControlador = new SeleccionControlador(frame, combateControlador,rutaControlador);
			MenuControlador menuControlador = new MenuControlador(frame, seleccionControlador);
			DescripcionControlador descripcionControlador = new DescripcionControlador(frame);
			AyudaControlador ayudaControlador = new AyudaControlador(frame);
			combateControlador.setRutaControlador(rutaControlador);
			
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

}
