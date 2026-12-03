package vista;

import java.awt.BasicStroke;
import java.awt.Color;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.RenderingHints;

import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.SwingConstants;

public class ResultadoPanel extends JPanel {

	private static final long serialVersionUID = 1L;

	private static final Color FONDO_TRANSLUCIDO = new Color(0, 0, 0, 215);
	private static final int ANCHO = 760;
	private static final int ALTO = 560;

	private static final String[] ESTADISTICAS = { "Vida final", "Daño causado", "Daño repelido",
			"Ataques acertados", "Ataques fallidos", "Defensas acertadas", "Defensas fallidas", "Descansos" };

	private JLabel lblResultado;
	private JLabel lblSubtitulo;
	private JLabel lblNombreJugador;
	private JLabel lblNombreCpu;
	private JLabel[] lblValoresJugador;
	private JLabel[] lblValoresCpu;
	private JButton btnContinuar;

	public ResultadoPanel() {
		setLayout(null);
		setOpaque(false);
		setBounds((EstilosVista.ANCHO_VENTANA - ANCHO) / 2, 100, ANCHO, ALTO);
		setVisible(false);

		lblResultado = new JLabel("", SwingConstants.CENTER);
		lblResultado.setFont(EstilosVista.FUENTE_LOGO);
		lblResultado.setForeground(EstilosVista.AMARILLO);
		lblResultado.setBounds(20, 25, ANCHO - 40, 90);
		add(lblResultado);

		lblSubtitulo = new JLabel("", SwingConstants.CENTER);
		lblSubtitulo.setFont(EstilosVista.FUENTE_TEXTO_NEGRITA);
		lblSubtitulo.setForeground(EstilosVista.BLANCO);
		lblSubtitulo.setBounds(20, 115, ANCHO - 40, 30);
		add(lblSubtitulo);

		lblNombreJugador = new JLabel("", SwingConstants.CENTER);
		lblNombreJugador.setFont(EstilosVista.FUENTE_TEXTO_NEGRITA);
		lblNombreJugador.setForeground(EstilosVista.AMARILLO);
		lblNombreJugador.setBounds(380, 165, 150, 40);
		add(lblNombreJugador);

		lblNombreCpu = new JLabel("", SwingConstants.CENTER);
		lblNombreCpu.setFont(EstilosVista.FUENTE_TEXTO_NEGRITA);
		lblNombreCpu.setForeground(EstilosVista.AMARILLO);
		lblNombreCpu.setBounds(550, 165, 150, 40);
		add(lblNombreCpu);

		lblValoresJugador = new JLabel[ESTADISTICAS.length];
		lblValoresCpu = new JLabel[ESTADISTICAS.length];
		for (int i = 0; i < ESTADISTICAS.length; i++) {
			int y = 210 + i * 34;

			JLabel lblEstadistica = new JLabel(ESTADISTICAS[i]);
			lblEstadistica.setFont(EstilosVista.FUENTE_TEXTO);
			lblEstadistica.setForeground(EstilosVista.BLANCO);
			lblEstadistica.setBounds(60, y, 300, 30);
			add(lblEstadistica);

			lblValoresJugador[i] = new JLabel("", SwingConstants.CENTER);
			lblValoresJugador[i].setFont(EstilosVista.FUENTE_TEXTO_NEGRITA);
			lblValoresJugador[i].setForeground(EstilosVista.BLANCO);
			lblValoresJugador[i].setBounds(380, y, 150, 30);
			add(lblValoresJugador[i]);

			lblValoresCpu[i] = new JLabel("", SwingConstants.CENTER);
			lblValoresCpu[i].setFont(EstilosVista.FUENTE_TEXTO_NEGRITA);
			lblValoresCpu[i].setForeground(EstilosVista.BLANCO);
			lblValoresCpu[i].setBounds(550, y, 150, 30);
			add(lblValoresCpu[i]);
		}

		btnContinuar = new JButton("Continuar");
		btnContinuar.setFont(EstilosVista.FUENTE_BOTON_PEQUENO);
		btnContinuar.setBackground(EstilosVista.MELOCOTON);
		btnContinuar.setForeground(EstilosVista.NEGRO);
		btnContinuar.putClientProperty("FlatLaf.style", EstilosVista.ESTILO_BOTON);
		btnContinuar.setBounds((ANCHO - 220) / 2, 490, 220, 50);
		add(btnContinuar);
	}

	@Override
	protected void paintComponent(Graphics g) {
		Graphics2D g2 = (Graphics2D) g.create();
		g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
		g2.setColor(FONDO_TRANSLUCIDO);
		g2.fillRoundRect(0, 0, getWidth(), getHeight(), 30, 30);
		g2.setColor(lblResultado.getForeground());
		g2.setStroke(new BasicStroke(4));
		g2.drawRoundRect(2, 2, getWidth() - 5, getHeight() - 5, 30, 30);
		g2.dispose();
		super.paintComponent(g);
	}

	public JLabel getLblResultado() {
		return lblResultado;
	}

	public JLabel getLblSubtitulo() {
		return lblSubtitulo;
	}

	public JLabel getLblNombreJugador() {
		return lblNombreJugador;
	}

	public JLabel getLblNombreCpu() {
		return lblNombreCpu;
	}

	public JLabel[] getLblValoresJugador() {
		return lblValoresJugador;
	}

	public JLabel[] getLblValoresCpu() {
		return lblValoresCpu;
	}

	public JButton getBtnContinuar() {
		return btnContinuar;
	}
}
