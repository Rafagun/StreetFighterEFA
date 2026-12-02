package controladores;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import vista.AyudaPanel;
import vista.VentanaPrincipal;

public class AyudaControlador implements ActionListener {

	private VentanaPrincipal ventana;
	private AyudaPanel ayudaPanel;

	public AyudaControlador(VentanaPrincipal ventana) {

		this.ventana = ventana;
		this.ayudaPanel = this.ventana.getAyudaPanel();
		this.ayudaPanel.getBtnVolver().addActionListener(this);
		;

	}

	@Override
	public void actionPerformed(ActionEvent e) {

		if (e.getSource() == this.ayudaPanel.getBtnVolver()) {
			this.ventana.cambiarPantalla("MENU");
		}

	}

}
