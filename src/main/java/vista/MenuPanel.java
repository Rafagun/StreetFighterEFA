package vista;

import java.awt.Color;
import java.awt.Font;

import javax.swing.BorderFactory;
import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.SwingConstants;

public class MenuPanel extends JPanel {

	private static final long serialVersionUID = 1L;

	private static final int X_BOTONES = 100;
	private static final int Y_MODOS = 150;
	private static final int Y_OPCIONES = 450;

	private JButton btnHistoria;
	private JButton btnEnfrentamiento;
	private JButton btnPersonajes;
	private JButton btnAyuda;
	private JLabel lblLogo;
	private JLabel lblFondo;
	private JLabel lblUsuario;
	private JButton btnCerrarSesion;
	private JButton btnSonido;
	private ImageIcon iconoSonido;
	private ImageIcon iconoSilencio;

	public MenuPanel() {
		setSize(EstilosVista.ANCHO_VENTANA, EstilosVista.ALTO_VENTANA);
		setLayout(null);

		int ancho = EstilosVista.ANCHO_BOTON_MENU;
		int altoGrande = EstilosVista.ALTO_BOTON_GRANDE;
		int altoPequeno = EstilosVista.ALTO_BOTON_PEQUENO;
		int separacion = EstilosVista.SEPARACION_BOTONES;

		btnHistoria = crearBoton("Modo HISTORIA", EstilosVista.AMARILLO, EstilosVista.FUENTE_BOTON_GRANDE);
		btnHistoria.setBounds(X_BOTONES, Y_MODOS, ancho, altoGrande);
		add(btnHistoria);

		btnEnfrentamiento = crearBoton("ENFRENTAMIENTO", EstilosVista.AMARILLO, EstilosVista.FUENTE_BOTON_GRANDE);
		btnEnfrentamiento.setBounds(X_BOTONES, Y_MODOS + altoGrande + separacion, ancho, altoGrande);
		add(btnEnfrentamiento);

		btnPersonajes = crearBoton("Descripción de Personajes", EstilosVista.MELOCOTON,
				EstilosVista.FUENTE_BOTON_PEQUENO);
		btnPersonajes.setBounds(X_BOTONES, Y_OPCIONES, ancho, altoPequeno);
		add(btnPersonajes);

		btnAyuda = crearBoton("Información o Ayuda", EstilosVista.MELOCOTON, EstilosVista.FUENTE_BOTON_PEQUENO);
		btnAyuda.setBounds(X_BOTONES, Y_OPCIONES + altoPequeno + separacion, ancho, altoPequeno);
		add(btnAyuda);

		lblLogo = new JLabel();
		lblLogo.setIcon(new ImageIcon(getClass().getResource("/img/imagenesPaneles/logo.png")));
		lblLogo.setHorizontalAlignment(SwingConstants.CENTER);
		lblLogo.setBounds(780, 228, 700, 264);
		add(lblLogo);

		lblUsuario = new JLabel("", SwingConstants.CENTER);
		lblUsuario.setOpaque(true);
		lblUsuario.setBackground(EstilosVista.NEGRO);
		lblUsuario.setForeground(EstilosVista.AMARILLO);
		lblUsuario.setFont(EstilosVista.FUENTE_BOTON_PEQUENO);
		lblUsuario
				.setBorder(BorderFactory.createCompoundBorder(BorderFactory.createLineBorder(EstilosVista.AMARILLO, 3),
						BorderFactory.createEmptyBorder(5, 15, 5, 15)));
		lblUsuario.setBounds(1080, 40, 380, 55);
		add(lblUsuario);

		btnCerrarSesion = crearBoton("Cerrar sesión", EstilosVista.MELOCOTON, EstilosVista.FUENTE_BOTON_PEQUENO);
		btnCerrarSesion.setBounds(X_BOTONES, Y_OPCIONES + (altoPequeno + separacion) * 2, ancho, altoPequeno);
		add(btnCerrarSesion);
		
		iconoSonido = new ImageIcon(getClass().getResource("/img/imagenesPaneles/altavoz.png"));
		iconoSilencio = new ImageIcon(getClass().getResource("/img/imagenesPaneles/altavoz_silencio.png"));
		btnSonido = new JButton(iconoSonido);
		btnSonido.setBackground(EstilosVista.MELOCOTON);
		btnSonido.putClientProperty("FlatLaf.style", EstilosVista.ESTILO_BOTON);
		btnSonido.setBounds(1410, 690, 50, 50);
		add(btnSonido);
		
		lblFondo = new JLabel();
		lblFondo.setIcon(new ImageIcon(getClass().getResource("/gif/fondo_ryu_animado.gif")));
		lblFondo.setHorizontalAlignment(SwingConstants.CENTER);
		lblFondo.setBounds(0, 0, EstilosVista.ANCHO_VENTANA, EstilosVista.ALTO_VENTANA);
		add(lblFondo);
	}

	private JButton crearBoton(String texto, Color fondo, Font fuente) {
		JButton boton = new JButton(texto);
		boton.setFont(fuente);
		boton.setBackground(fondo);
		boton.setForeground(EstilosVista.NEGRO);
		boton.setHorizontalAlignment(SwingConstants.LEFT);
		boton.putClientProperty("FlatLaf.style", EstilosVista.ESTILO_BOTON);
		return boton;
	}
	
	public void actualizarIconoSonido (boolean silenciado) {
		if(silenciado) {
			btnSonido.setIcon(iconoSilencio);
		}else {
			btnSonido.setIcon(iconoSonido);
		}
	}
	

	public JLabel getLblUsuario() {
		return lblUsuario;
	}

	public JButton getBtnHistoria() {
		return btnHistoria;
	}

	public void setBtnHistoria(JButton btnHistoria) {
		this.btnHistoria = btnHistoria;
	}

	public JButton getBtnEnfrentamiento() {
		return btnEnfrentamiento;
	}

	public void setBtnEnfrentamiento(JButton btnEnfrentamiento) {
		this.btnEnfrentamiento = btnEnfrentamiento;
	}

	public JButton getBtnPersonajes() {
		return btnPersonajes;
	}

	public void setBtnPersonajes(JButton btnPersonajes) {
		this.btnPersonajes = btnPersonajes;
	}

	public JButton getBtnAyuda() {
		return btnAyuda;
	}

	public void setBtnAyuda(JButton btnAyuda) {
		this.btnAyuda = btnAyuda;
	}

	public JButton getBtnCerrarSesion() {
		return btnCerrarSesion;
	}

	public void setBtnCerrarSesion(JButton btnCerrarSesion) {
		this.btnCerrarSesion = btnCerrarSesion;
	}

	public JButton getBtnSonido() {
		return btnSonido;
	}

	public void setBtnSonido(JButton btnSonido) {
		this.btnSonido = btnSonido;
	}

}
