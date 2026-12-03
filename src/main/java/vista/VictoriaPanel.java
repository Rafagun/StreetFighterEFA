package vista;
 
import java.awt.Color;
import java.awt.Dimension;
import java.awt.Font;
 
import javax.swing.BorderFactory;
import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.SwingConstants;
 
public class VictoriaPanel extends JPanel {
 
	private static final long serialVersionUID = 1L;
 
	private JLabel lblCampeon;
	private JLabel lblMensaje;
	private JLabel cajaTitulo;
	private JLabel lblImagenPremio;
	private JLabel lblTituloPremio;
	private JLabel lblNombrePremio;
	private JLabel cajaPremio;
	private JLabel lblGifJugador;
	private JButton btnMenu;
	private JLabel fondo;
 
	public VictoriaPanel() {
		setLayout(null);
		setPreferredSize(new Dimension(EstilosVista.ANCHO_VENTANA, EstilosVista.ALTO_VENTANA));
 
		lblCampeon = crearLabel("¡CAMPEÓN!", EstilosVista.AMARILLO, EstilosVista.FUENTE_LOGO, 400, 30, 700, 85);
		lblMensaje = crearLabel("", EstilosVista.BLANCO, EstilosVista.FUENTE_BOTON_PEQUENO, 400, 115, 700, 40);
		cajaTitulo = crearCaja(400, 25, 700, 140);
 
		lblImagenPremio = new JLabel();
		lblImagenPremio.setBorder(BorderFactory.createLineBorder(EstilosVista.AMARILLO, 3));
		lblImagenPremio.setBounds(60, 450, 116, 131);
		add(lblImagenPremio);
 
		lblTituloPremio = crearLabel("NUEVO LUCHADOR DESBLOQUEADO", EstilosVista.AMARILLO, EstilosVista.FUENTE_TEXTO_NEGRITA, 190, 465, 395, 30);
		lblNombrePremio = crearLabel("", EstilosVista.BLANCO, EstilosVista.FUENTE_TITULO, 190, 500, 395, 55);
		cajaPremio = crearCaja(40, 430, 560, 170);
 
		lblGifJugador = new JLabel();
		lblGifJugador.setBounds(880, 330, 432, 422);
		add(lblGifJugador);
 
		btnMenu = new JButton("Volver al menú");
		btnMenu.setFont(EstilosVista.FUENTE_BOTON_PEQUENO);
		btnMenu.setBackground(EstilosVista.MELOCOTON);
		btnMenu.setForeground(EstilosVista.NEGRO);
		btnMenu.putClientProperty("FlatLaf.style", EstilosVista.ESTILO_BOTON);
		btnMenu.setBounds(40, 659, 300, 60);
		add(btnMenu);
 
		fondo = new JLabel(new ImageIcon(getClass().getResource("/img/imagenesPaneles/escenario_1500x800.png")));
		fondo.setBounds(0, 0, EstilosVista.ANCHO_VENTANA, EstilosVista.ALTO_VENTANA);
		add(fondo);
	}
 
	private JLabel crearLabel(String texto, Color color, Font fuente, int x, int y, int ancho, int alto) {
		JLabel label = new JLabel(texto, SwingConstants.CENTER);
		label.setForeground(color);
		label.setFont(fuente);
		label.setBounds(x, y, ancho, alto);
		add(label);
		return label;
	}
 
	private JLabel crearCaja(int x, int y, int ancho, int alto) {
		JLabel caja = new JLabel();
		caja.setOpaque(true);
		caja.setBackground(EstilosVista.NEGRO);
		caja.setBorder(BorderFactory.createLineBorder(EstilosVista.AMARILLO, 4));
		caja.setBounds(x, y, ancho, alto);
		add(caja);
		return caja;
	}
 
	public void mostrarPremio(boolean visible) {
		lblImagenPremio.setVisible(visible);
		lblTituloPremio.setVisible(visible);
		lblNombrePremio.setVisible(visible);
		cajaPremio.setVisible(visible);
	}
 
	public JLabel getLblMensaje() {
		return lblMensaje;
	}
 
	public JLabel getLblImagenPremio() {
		return lblImagenPremio;
	}
 
	public JLabel getLblNombrePremio() {
		return lblNombrePremio;
	}
 
	public JLabel getLblGifJugador() {
		return lblGifJugador;
	}
 
	public JButton getBtnMenu() {
		return btnMenu;
	}
}
 