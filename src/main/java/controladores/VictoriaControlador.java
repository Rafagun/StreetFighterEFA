package controladores;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.ImageIcon;

import modelo.Luchador;
import vista.EstilosVista;
import vista.VentanaPrincipal;
import vista.VictoriaPanel;

public class VictoriaControlador implements ActionListener {

	private VentanaPrincipal ventana;
	private VictoriaPanel victoriaPanel;

	public VictoriaControlador(VentanaPrincipal ventana, VictoriaPanel panelVictoria) {

		this.ventana = ventana;
		this.victoriaPanel = panelVictoria;
		this.victoriaPanel.getBtnMenu().addActionListener(this);
	
	}

	@Override
	public void actionPerformed(ActionEvent e) {
		if(e.getSource() == this.victoriaPanel.getBtnMenu()) {
			this.ventana.setPartida(null);
			this.ventana.cambiarPantalla("MENU");
		}
		

	}
	
	
	
	public void prepararVictoria() {
		
		Luchador jugador = this.ventana.getPartida().getJugador();
		Luchador premio = this.ventana.getPartida().getPremio();
		
		this.victoriaPanel.getLblMensaje().setText(jugador.getNombre() + " ha derrotado a M.Bison");
		
		this.victoriaPanel.getLblGifJugador().setIcon(new ImageIcon(getClass().getResource("/gif/" + jugador.getNombre() + "/victoria.gif")));
		
		if(premio !=null) {
			this.victoriaPanel.getLblImagenPremio().setIcon(EstilosVista.redimensionarImagen(premio.getRutaImagen(), 110, 125));
			this.victoriaPanel.getLblNombrePremio().setText(premio.getNombre().toUpperCase());
			this.victoriaPanel.mostrarPremio(true);
			
			
		} else {
			this.victoriaPanel.mostrarPremio(false);
		}
	}

}
