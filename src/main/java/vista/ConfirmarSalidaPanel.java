package vista;

import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.SwingConstants;

public class ConfirmarSalidaPanel extends JPanel {

	private static final long serialVersionUID = 1L;
	private static final int ANCHO = 500;
	private static final int ALTO = 220;

	private JLabel lblPregunta;
	private JButton btnSi;
	private JButton btnNo;

	public ConfirmarSalidaPanel() {
		setLayout(null);
		setOpaque(true);
		setBackground(EstilosVista.NEGRO);
		setBorder(BorderFactory.createLineBorder(EstilosVista.AMARILLO, 4));
		setBounds((EstilosVista.ANCHO_VENTANA - ANCHO) / 2, 250, ANCHO, ALTO);
		setVisible(false);

		lblPregunta = new JLabel("¿Abandonar el combate?", SwingConstants.CENTER);
		lblPregunta.setFont(EstilosVista.FUENTE_BOTON_PEQUENO);
		lblPregunta.setForeground(EstilosVista.AMARILLO);
		lblPregunta.setBounds(20, 35, ANCHO - 40, 40);
		add(lblPregunta);

		btnSi = new JButton("SÍ");
		btnSi.setFont(EstilosVista.FUENTE_BOTON_PEQUENO);
		btnSi.setBackground(EstilosVista.ROJO);
		btnSi.setForeground(EstilosVista.BLANCO);
		btnSi.putClientProperty("FlatLaf.style", EstilosVista.ESTILO_BOTON_COMBATE);
		btnSi.setBounds(50, 120, 180, 60);
		add(btnSi);

		btnNo = new JButton("NO");
		btnNo.setFont(EstilosVista.FUENTE_BOTON_PEQUENO);
		btnNo.setBackground(EstilosVista.AZUL);
		btnNo.setForeground(EstilosVista.BLANCO);
		btnNo.putClientProperty("FlatLaf.style", EstilosVista.ESTILO_BOTON_COMBATE);
		btnNo.setBounds(270, 120, 180, 60);
		add(btnNo);
	}

	public JButton getBtnSi() {
		return btnSi;
	}

	public JButton getBtnNo() {
		return btnNo;
	}
}