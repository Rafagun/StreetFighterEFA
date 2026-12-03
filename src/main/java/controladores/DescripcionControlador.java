package controladores;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;
import java.util.List;

import basededatos.BDDConnection;
import modelo.Luchador;
import vista.DescripcionPanel;
import vista.EstilosVista;
import vista.VentanaPrincipal;

public class DescripcionControlador implements ActionListener {

	private VentanaPrincipal ventana;
	private DescripcionPanel descripcionPanel;
	private List<Luchador> luchadores = new ArrayList<>();

	public DescripcionControlador(VentanaPrincipal ventana) throws Exception {
		this.ventana = ventana;
		this.descripcionPanel = this.ventana.getDescripcionPanel();
		this.luchadores = BDDConnection.getInstance().obtenerLuchadores();

		this.descripcionPanel.panelVacio();
		this.descripcionPanel.getBtnAtras().addActionListener(this);
		this.descripcionPanel.getCmbLuchadores().addActionListener(this);
	}

	@Override
	public void actionPerformed(ActionEvent e) {

		if (e.getSource() == this.descripcionPanel.getBtnAtras()) {
			this.descripcionPanel.panelVacio();
			this.ventana.cambiarPantalla("MENU");

		}

		if (e.getSource() == this.descripcionPanel.getCmbLuchadores()) {

			if (this.descripcionPanel.getCmbLuchadores().getSelectedIndex() != 0) {

				String nombre = (String) this.descripcionPanel.getCmbLuchadores().getSelectedItem();
				Luchador luchador = buscarLuchador(nombre);
				if (luchador != null) {
					this.descripcionPanel.getLblValorNombre().setText(luchador.getNombre());
					this.descripcionPanel.getLblValorEdad().setText(String.valueOf(luchador.getEdad()));
					this.descripcionPanel.getLblValorEstatura().setText(String.format("%d,%02d m", luchador.getEstatura() / 100, luchador.getEstatura() % 100));
					this.descripcionPanel.getLblValorPeso().setText(luchador.getPeso() + " kg");
					this.descripcionPanel.getLblValorPotencia().setText(String.valueOf(luchador.getPotencia()));
					this.descripcionPanel.getLblValorVelocidad().setText(String.valueOf(luchador.getVelocidad()));
					this.descripcionPanel.getLblValorFisico().setText(String.valueOf(luchador.getFisico()));
					this.descripcionPanel.getTxtDescripcion().setText(luchador.getDescripcion());
					this.descripcionPanel.getLblValorNacionalidad().setText(luchador.getNacionalidad());
					this.descripcionPanel.getLblImagen()
							.setIcon(EstilosVista.redimensionarImagen(luchador.getRutaImagen(), 460, 520));

				}

			} else {
				this.descripcionPanel.panelVacio();
			}
		}

	}

	public Luchador buscarLuchador(String nombre) {
		for (Luchador luchador : luchadores) {
			if (luchador.getNombre().equals(nombre)) {
				return luchador;
			}
		}
		return null;
	}

}
