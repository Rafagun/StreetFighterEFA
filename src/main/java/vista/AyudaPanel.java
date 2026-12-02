package vista;
 
import java.awt.Color;
import java.awt.Font;
 
import javax.swing.BorderFactory;
import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.SwingConstants;
 
public class AyudaPanel extends JPanel {
 
	private static final long serialVersionUID = 1L;
 
	private String[] lineasModos;
	private String[] lineasConsejos;
 
	private JLabel lblTitulo;
 
	private JLabel lblAtacar;
	private JLabel lblAtacarAtributo;
	private JLabel lblAtacarTexto1;
	private JLabel lblAtacarTexto2;
	private JLabel lblCajaAtacar;
 
	private JLabel lblDefender;
	private JLabel lblDefenderAtributo;
	private JLabel lblDefenderTexto1;
	private JLabel lblDefenderTexto2;
	private JLabel lblCajaDefender;
 
	private JLabel lblDescansar;
	private JLabel lblDescansarAtributo;
	private JLabel lblDescansarTexto1;
	private JLabel lblDescansarTexto2;
	private JLabel lblCajaDescansar;
 
	private JLabel lblTituloModos;
	private JLabel[] lblModos;
	private JLabel lblCajaModos;
 
	private JLabel lblTituloConsejos;
	private JLabel[] lblConsejos;
	private JLabel lblCajaConsejos;
 
	private JLabel lblTituloControles;
	private JLabel lblControlAtacar;
	private JLabel lblControlDefender;
	private JLabel lblControlDescansar;
	private JLabel lblCajaControles;
 
	private JButton btnVolver;
	private JLabel lblFondo;
 
	public AyudaPanel() {
		setLayout(null);
		setSize(EstilosVista.ANCHO_VENTANA, EstilosVista.ALTO_VENTANA);
 
		lineasModos = new String[9];
		lineasModos[0] = "Historia";
		lineasModos[1] = "En el modo historia seleccionarás un personaje y te enfrentarás";
		lineasModos[2] = "a 5 luchadores antes de llegar a M.Bison.";
		lineasModos[3] = "Si vences a M.Bison desbloquearás el quinto luchador contra el que";
		lineasModos[4] = "te hayas enfrentado y podrás jugar con él en el modo historia.";
		lineasModos[5] = "Si pierdes, perderás el progreso.";
		lineasModos[6] = "Enfrentamiento";
		lineasModos[7] = "En el modo enfrentamiento podrás seleccionar cualquier personaje";
		lineasModos[8] = "y deberás seleccionar también tu contrincante.";
 
		lineasConsejos = new String[6];
		lineasConsejos[0] = "- Si te queda poco cansancio, descansa:";
		lineasConsejos[1] = "   una acción fallida te deja sin turno.";
		lineasConsejos[2] = "- Defiende cuando creas que va a atacar.";
		lineasConsejos[3] = "- Mucha Potencia: ataca más.";
		lineasConsejos[4] = "   Mucho Físico: aguantas descansando.";
		lineasConsejos[5] = "- La vida y cansancio se reinician en cada combate.";
 
		lblTitulo = crearLabel("INFORMACIÓN Y AYUDA", EstilosVista.AMARILLO, EstilosVista.FUENTE_TITULO, 0, 20, 1500, 60);
		lblTitulo.setHorizontalAlignment(SwingConstants.CENTER);
 
		lblAtacar = crearLabel("ATACAR", EstilosVista.BLANCO, EstilosVista.FUENTE_BOTON_GRANDE, 80, 100, 420, 55);
		lblAtacar.setHorizontalAlignment(SwingConstants.CENTER);
		lblAtacar.setOpaque(true);
		lblAtacar.setBackground(EstilosVista.ROJO);
		lblAtacarAtributo = crearLabel("Usa: Potencia", EstilosVista.AMARILLO, EstilosVista.FUENTE_BOTON_PEQUENO, 110, 175, 380, 35);
		lblAtacarTexto1 = crearLabel("Quita vida al rival", EstilosVista.BLANCO, EstilosVista.FUENTE_TEXTO, 110, 225, 380, 30);
		lblAtacarTexto2 = crearLabel("Gasta cansancio igual al valor del ataque", EstilosVista.BLANCO, EstilosVista.FUENTE_TEXTO, 110, 260, 380, 30);
		lblCajaAtacar = crearCaja(EstilosVista.ROJO, 80, 100, 420, 230);
 
		lblDefender = crearLabel("DEFENDER", EstilosVista.BLANCO, EstilosVista.FUENTE_BOTON_GRANDE, 540, 100, 420, 55);
		lblDefender.setHorizontalAlignment(SwingConstants.CENTER);
		lblDefender.setOpaque(true);
		lblDefender.setBackground(EstilosVista.AZUL);
		lblDefenderAtributo = crearLabel("Usa: Velocidad", EstilosVista.AMARILLO, EstilosVista.FUENTE_BOTON_PEQUENO, 570, 175, 380, 35);
		lblDefenderTexto1 = crearLabel("Bloquea el ataque rival", EstilosVista.BLANCO, EstilosVista.FUENTE_TEXTO, 570, 225, 380, 30);
		lblDefenderTexto2 = crearLabel("Gasta la mitad del valor", EstilosVista.BLANCO, EstilosVista.FUENTE_TEXTO, 570, 260, 380, 30);
		lblCajaDefender = crearCaja(EstilosVista.AZUL, 540, 100, 420, 230);
 
		lblDescansar = crearLabel("DESCANSAR", EstilosVista.BLANCO, EstilosVista.FUENTE_BOTON_GRANDE, 1000, 100, 420, 55);
		lblDescansar.setHorizontalAlignment(SwingConstants.CENTER);
		lblDescansar.setOpaque(true);
		lblDescansar.setBackground(EstilosVista.VERDE);
		lblDescansarAtributo = crearLabel("Usa: Físico", EstilosVista.AMARILLO, EstilosVista.FUENTE_BOTON_PEQUENO, 1030, 175, 380, 35);
		lblDescansarTexto1 = crearLabel("Recupera cansancio", EstilosVista.BLANCO, EstilosVista.FUENTE_TEXTO, 1030, 225, 380, 30);
		lblDescansarTexto2 = crearLabel("Quedas indefenso ante tu oponente", EstilosVista.BLANCO, EstilosVista.FUENTE_TEXTO, 1030, 260, 380, 30);
		lblCajaDescansar = crearCaja(EstilosVista.VERDE, 1000, 100, 420, 230);
 
		lblTituloModos = crearLabel("MODOS DE JUEGO", EstilosVista.AMARILLO, EstilosVista.FUENTE_BOTON_PEQUENO, 80, 362, 740, 35);
		lblTituloModos.setHorizontalAlignment(SwingConstants.CENTER);
		lblModos = new JLabel[9];
		for (int i = 0; i < 9; i++) {
			if (i == 0 || i == 6) {
				lblModos[i] = crearLabel(lineasModos[i], EstilosVista.NARANJA, EstilosVista.FUENTE_BOTON_PEQUENO, 110, 405 + i * 30, 690, 30);
			} else {
				lblModos[i] = crearLabel(lineasModos[i], EstilosVista.BLANCO, EstilosVista.FUENTE_TEXTO, 110, 405 + i * 30, 690, 30);
			}
		}
		lblCajaModos = crearCaja(EstilosVista.AMARILLO, 80, 350, 740, 340);
 
		lblTituloConsejos = crearLabel("CONSEJOS", EstilosVista.NARANJA, EstilosVista.FUENTE_BOTON_PEQUENO, 860, 358, 560, 35);
		lblTituloConsejos.setHorizontalAlignment(SwingConstants.CENTER);
		lblConsejos = new JLabel[6];
		for (int i = 0; i < 6; i++) {
			lblConsejos[i] = crearLabel(lineasConsejos[i], EstilosVista.BLANCO, EstilosVista.FUENTE_TEXTO, 890, 395 + i * 28, 510, 28);
		}
		lblCajaConsejos = crearCaja(EstilosVista.NARANJA, 860, 350, 560, 225);
 
		lblTituloControles = crearLabel("CONTROLES DE COMBATE", EstilosVista.AMARILLO, EstilosVista.FUENTE_BOTON_PEQUENO, 860, 592, 560, 35);
		lblTituloControles.setHorizontalAlignment(SwingConstants.CENTER);
		lblControlAtacar = crearLabel("Q: Atacar", EstilosVista.BLANCO, EstilosVista.FUENTE_TEXTO_NEGRITA, 900, 635, 150, 40);
		lblControlDefender = crearLabel("W: Defender", EstilosVista.BLANCO, EstilosVista.FUENTE_TEXTO_NEGRITA, 1070, 635, 150, 40);
		lblControlDescansar = crearLabel("E: Descansar", EstilosVista.BLANCO, EstilosVista.FUENTE_TEXTO_NEGRITA, 1250, 635, 150, 40);
		lblCajaControles = crearCaja(EstilosVista.AMARILLO, 860, 585, 560, 105);
 
		btnVolver = new JButton("Volver");
		EstilosVista.estilizarBoton(btnVolver);
		btnVolver.setBounds(655, 705, 190, 45);
		add(btnVolver);
 
		lblFondo = new JLabel(new ImageIcon(getClass().getResource("/img/imagenesPaneles/menu_fondos/fondo_ryu_oscuro40.png")));
		lblFondo.setBounds(0, 0, EstilosVista.ANCHO_VENTANA, EstilosVista.ALTO_VENTANA);
		add(lblFondo);
	}
 
	private JLabel crearLabel(String texto, Color color, Font fuente, int x, int y, int ancho, int alto) {
		JLabel label = new JLabel(texto);
		label.setForeground(color);
		label.setFont(fuente);
		label.setBounds(x, y, ancho, alto);
		add(label);
		return label;
	}
 
	private JLabel crearCaja(Color borde, int x, int y, int ancho, int alto) {
		JLabel caja = new JLabel();
		caja.setOpaque(true);
		caja.setBackground(EstilosVista.NEGRO);
		caja.setBorder(BorderFactory.createLineBorder(borde, 4));
		caja.setBounds(x, y, ancho, alto);
		add(caja);
		return caja;
	}
 
	public JButton getBtnVolver() {
		return btnVolver;
	}
}
 