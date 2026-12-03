package controladores;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.ImageIcon;
import javax.swing.JLabel;

import modelo.Partida;
import vista.EstilosVista;
import vista.RutaPanel;
import vista.VentanaPrincipal;

public class RutaControlador implements ActionListener {
	private VentanaPrincipal ventana;
	private RutaPanel rutaPanel;
	private CombateControlador combateControlador;
	private Partida partida;
	public RutaControlador(VentanaPrincipal ventana, CombateControlador combateControlador) {
		this.ventana = ventana;
		this.rutaPanel = ventana.getRutaPanel();
		this.combateControlador = combateControlador;
		
		
		implementarListeners();
	}
	private void implementarListeners() {
		rutaPanel.getBtnSiguiente().addActionListener(this);
		
	}
	@Override
	public void actionPerformed(ActionEvent e) {
		partida.iniciarCombate();
		combateControlador.setPartida(partida);
		combateControlador.setCombate(partida.getCombate());
		combateControlador.prepararCombate();
		ventana.cambiarPantalla("COMBATE");
		
		
	}
	
	public void prepararRuta () {
		partida = ventana.getPartida();
		JLabel jugadorImg = rutaPanel.getLblJugador();
		JLabel jugadorNombre = rutaPanel.getLblNombreJugador();
		String nombreJugador = partida.getJugador().getNombre();
		
		jugadorImg.setIcon(EstilosVista.redimensionarImagen(("/img/luchadores/" + nombreJugador + ".jpg"), jugadorImg.getWidth(), jugadorImg.getHeight()));
		jugadorNombre.setText(nombreJugador);
		
		
		
		JLabel [] imagenes = rutaPanel.getLblRivales();
		JLabel [] nombres = rutaPanel.getLblNombresRivales();
		
		for (int i = 0 ; i < imagenes.length; i ++) {
			JLabel imagen = imagenes[i];
			JLabel nombre = nombres[i];
			String nombreRival = partida.getRivales().get(i).getNombre();
			imagen.setIcon(EstilosVista.redimensionarImagen(("/img/luchadores/" + nombreRival + ".jpg"), imagen.getWidth(), imagen.getHeight()));
			imagen.setEnabled(true);
			nombre.setText(nombreRival);
			nombre.setEnabled(true);
			
		}
		
		JLabel [] flechas = rutaPanel.getLblFlechas();
		for (JLabel flecha : flechas) {
			flecha.setForeground(EstilosVista.NEGRO);
		}
		
		
	}
	
	public void avanzarRuta () {
		int ronda = partida.getRonda()-1;
		JLabel imagenDerrotado = rutaPanel.getLblRivales()[ronda]; 
		imagenDerrotado.setEnabled(false);
		JLabel nombreDerrotado = rutaPanel.getLblNombresRivales()[ronda];
		nombreDerrotado.setEnabled(false);
		
		if (ronda != 6) {
			JLabel flecha =rutaPanel.getLblFlechas()[ronda];
			flecha.setForeground(EstilosVista.NARANJA);
		}
		
	}
	
	
	
	
	
}
