package mainApp;

import com.formdev.flatlaf.FlatDarkLaf;

import basededatos.BDDConnection;
import controladores.AyudaControlador;
import controladores.CombateControlador;
import controladores.DescripcionControlador;
import controladores.LoginControlador;
import controladores.MenuControlador;
import controladores.RegistroControlador;
import controladores.SeleccionControlador;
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
			SeleccionControlador seleccionControlador = new SeleccionControlador(frame, combateControlador);
			MenuControlador menuControlador = new MenuControlador(frame, seleccionControlador);
			DescripcionControlador descripcionControlador = new DescripcionControlador(frame);
			AyudaControlador ayudaControlador = new AyudaControlador(frame);
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

}
