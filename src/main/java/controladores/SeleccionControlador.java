package controladores;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.List;

import javax.swing.JButton;

import modelo.Luchador;
import modelo.Partida;
import vista.EstilosVista;
import vista.SeleccionPanel;
import vista.VentanaPrincipal;

public class SeleccionControlador implements ActionListener {

	private SeleccionPanel seleccionPanel;
	private VentanaPrincipal ventana;
	private Luchador luchadorEscogido;
	private int indiceJugador;
	private CombateControlador combateControlador;
	private RutaControlador rutaControlador;

	public SeleccionControlador(VentanaPrincipal ventana, CombateControlador combateControlador, RutaControlador rutaControlador) {

		this.ventana = ventana;
		this.luchadorEscogido = null;
		this.seleccionPanel = ventana.getSeleccionPanel();
		this.indiceJugador = -1;
		for (JButton boton : this.seleccionPanel.getBtnLuchadores()) {
			boton.addActionListener(this);
		}
		this.seleccionPanel.getBtnSeleccionar().addActionListener(this);
		this.seleccionPanel.getBtnVolver().addActionListener(this);
		this.combateControlador = combateControlador;
		this.rutaControlador = rutaControlador;
	}

	public void actionPerformed(ActionEvent e) {
		JButton[] botones = this.seleccionPanel.getBtnLuchadores();
		for (int i = 0; i < botones.length; i++) {
			if (e.getSource() == botones[i]) {
				this.luchadorEscogido = this.ventana.getPartida().getTodosLuchadores().get(i);
				this.seleccionPanel.marcarBoton(i, this.indiceJugador);
				this.seleccionPanel.getBtnSeleccionar().setEnabled(true);
				this.seleccionPanel.getLblValorPotencia().setText(String.valueOf(luchadorEscogido.getPotencia()));
				this.seleccionPanel.getLblValorVelocidad().setText(String.valueOf(luchadorEscogido.getVelocidad()));
				this.seleccionPanel.getLblValorFisico().setText(String.valueOf(luchadorEscogido.getFisico()));
				this.seleccionPanel.getLblNombreLuchador().setText(luchadorEscogido.getNombre());
			}
		}

		if (e.getSource() == this.seleccionPanel.getBtnSeleccionar()) {

			Partida partida = this.ventana.getPartida();
			if (partida.isModoHistoria()) {
				partida.setJugador(this.luchadorEscogido);
				partida.seleccionarRivales();
				rutaControlador.prepararRuta();
				this.ventana.cambiarPantalla("RUTA");
			} else {

				if (partida.getJugador() == null) {
					partida.setJugador(this.luchadorEscogido);
					this.indiceJugador = partida.getTodosLuchadores().indexOf(this.luchadorEscogido);
					this.seleccionPanel.getLblTurno().setText("CPU");
					this.luchadorEscogido = null;
					this.seleccionPanel.getLblValorPotencia().setText("");
					this.seleccionPanel.getLblValorVelocidad().setText("");
					this.seleccionPanel.getLblValorFisico().setText("");
					this.seleccionPanel.getBtnSeleccionar().setEnabled(false);
					this.seleccionPanel.getLblNombreLuchador().setText("");
					this.seleccionPanel.marcarBoton(-1, this.indiceJugador);

				} else {
					partida.elegirRivalEnfrentamiento(this.luchadorEscogido);
					partida.iniciarCombate();
					this.ventana.cambiarPantalla("COMBATE");
					combateControlador.prepararCombate();
				}

			}
		}

		if (e.getSource() == this.seleccionPanel.getBtnVolver()) {
			Partida partida = this.ventana.getPartida();
			if (partida.isModoHistoria()) {
				this.ventana.setPartida(null);
				this.ventana.cambiarPantalla("MENU");
			} else {
				if (partida.getJugador() == null) {
					this.ventana.setPartida(null);
					this.ventana.cambiarPantalla("MENU");
				} else {
					partida.setJugador(null);
					prepararSeleccion();
				}
			}
		}

	}

	public void prepararSeleccion() {
		Partida partida = this.ventana.getPartida();
		List<Luchador> todosLuchadores = partida.getTodosLuchadores();
		JButton[] botones = this.seleccionPanel.getBtnLuchadores();
		this.luchadorEscogido = null;
		this.indiceJugador = -1;
		this.seleccionPanel.getLblTurno().setText("JUGADOR");

		for (int i = 0; i < botones.length; i++) {
			Luchador luchador = todosLuchadores.get(i);
			botones[i].setIcon(EstilosVista.redimensionarImagen(luchador.getRutaImagen(), 165, 180));
			botones[i].setEnabled(partida.estaDisponible(luchador));
			if (partida.estaDisponible(luchador)) {
				botones[i].setToolTipText(luchador.getNombre());
			} else {
				botones[i].setToolTipText(luchador.getNombre() + " (bloqueado: derrótalo en el modo historia)");
			}
		}

		this.seleccionPanel.getLblValorPotencia().setText("");
		this.seleccionPanel.getLblValorVelocidad().setText("");
		this.seleccionPanel.getLblValorFisico().setText("");
		this.seleccionPanel.getLblNombreLuchador().setText("");
		this.seleccionPanel.marcarBoton(-1, this.indiceJugador);
		this.seleccionPanel.getBtnSeleccionar().setEnabled(false);

	}
}
