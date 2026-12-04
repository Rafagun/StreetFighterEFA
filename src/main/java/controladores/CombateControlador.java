package controladores;
 
import java.awt.Color;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.KeyEvent;
 
import javax.swing.ImageIcon;
import javax.swing.JComponent;
import javax.swing.JLabel;
import javax.swing.JProgressBar;
import javax.swing.KeyStroke;
import javax.swing.Timer;
 
import basededatos.BDDConnection;
import modelo.Combate;
import modelo.LuchadorEnCombate;
import modelo.Partida;
import sonido.Sonido;
import vista.CombatePanel;
import vista.ConfirmarSalidaPanel;
import vista.EstilosVista;
import vista.ResultadoPanel;
import vista.VentanaPrincipal;
 
public class CombateControlador implements ActionListener {
	private VentanaPrincipal ventana;
	private CombatePanel combatePanel;
	private ResultadoPanel resultadoPanel;
	private ConfirmarSalidaPanel confirmarSalidaPanel;
	private VictoriaControlador victoriaControlador;
	private Partida partida;
	private Combate combate;
	private Timer timer;
	private RutaControlador rutaControlador;
	private Sonido sonido;
	private MenuControlador menuControlador;
	public VentanaPrincipal getVentana() {
		return ventana;
	}
 
	public CombateControlador(VentanaPrincipal ventana, Sonido sonido) {
		this.ventana = ventana;
		this.combatePanel = ventana.getCombatePanel();
		this.resultadoPanel = combatePanel.getResultadoPanel();
		this.confirmarSalidaPanel = combatePanel.getConfirmarSalidaPanel();
		this.sonido= sonido;
		this.partida = null;
		this.combate = null;
		this.timer = new Timer(20, this);
 
		implementarListeners();
	}
 
	private void implementarListeners() {
		this.combatePanel.getBtnAtacar().addActionListener(this);
		this.combatePanel.getBtnDefender().addActionListener(this);
		this.combatePanel.getBtnDescansar().addActionListener(this);
		this.combatePanel.getBtnVolver().addActionListener(this);
		this.resultadoPanel.getBtnContinuar().addActionListener(this);
		this.confirmarSalidaPanel.getBtnSi().addActionListener(this);
		this.confirmarSalidaPanel.getBtnNo().addActionListener(this);
		this.combatePanel.getBtnSonido().addActionListener(this);
 
		this.combatePanel.registerKeyboardAction(this, "ATACAR", KeyStroke.getKeyStroke(KeyEvent.VK_Q, 0), JComponent.WHEN_IN_FOCUSED_WINDOW);
		this.combatePanel.registerKeyboardAction(this, "DEFENDER", KeyStroke.getKeyStroke(KeyEvent.VK_W, 0), JComponent.WHEN_IN_FOCUSED_WINDOW);
		this.combatePanel.registerKeyboardAction(this, "DESCANSAR", KeyStroke.getKeyStroke(KeyEvent.VK_E, 0), JComponent.WHEN_IN_FOCUSED_WINDOW);
	}
 
	public void prepararCombate() {
		timer.stop();
		resultadoPanel.setVisible(false);
		confirmarSalidaPanel.setVisible(false);
		sonido.reproducirMusica("/sonidos/combate.wav");
		partida = ventana.getPartida();
		combate = partida.getCombate();
		String nombreJugador = combate.getJugador().getLuchador().getNombre();
		String nombreCPU = combate.getCpu().getLuchador().getNombre();
 
		combatePanel.getBtnVolver().setEnabled(true);
		combatePanel.getLblImagenJugador()
				.setIcon(new ImageIcon(getClass().getResource("/gif/" + nombreJugador + "/inicio.gif")));
		combatePanel.getLblImagenCpu()
				.setIcon(new ImageIcon(getClass().getResource("/gif/" + nombreCPU + "/inicio.gif")));
 
		combatePanel.getLblNombreJugador().setText(nombreJugador);
		combatePanel.getLblNombreCpu().setText(nombreCPU);
 
		combatePanel.getLblAccionJugador().setText("");
		combatePanel.getLblAccionCpu().setText("");
 
		combatePanel.getLblCansancioJugador().setText(String.valueOf(100));
		combatePanel.getLblCansancioCpu().setText(String.valueOf(100));
 
		combatePanel.getBarCansancioJugador().setValue(100);
		combatePanel.getBarCansancioCpu().setValue(100);
 
		combatePanel.getLblVidaJugador().setText(String.valueOf(100));
		combatePanel.getLblVidaCpu().setText(String.valueOf(100));
 
		combatePanel.getBarVidaJugador().setValue(100);
		combatePanel.getBarVidaCpu().setValue(100);
 
		combatePanel.getLblRonda().setText(String.valueOf(partida.getRonda() + 1));
 
		combatePanel.getLblKO().setForeground(EstilosVista.AMARILLO);
 
		combatePanel.getBarVidaJugador().setForeground(EstilosVista.AMARILLO);
		combatePanel.getBarVidaCpu().setForeground(EstilosVista.AMARILLO);
		combatePanel.getBarCansancioJugador().setForeground(EstilosVista.BLANCO);
		combatePanel.getBarCansancioCpu().setForeground(EstilosVista.BLANCO);
 
		combatePanel.getBtnAtacar().setEnabled(true);
		combatePanel.getBtnDefender().setEnabled(true);
		combatePanel.getBtnDescansar().setEnabled(true);
 
		combatePanel.requestFocusInWindow();
	}
 
	public CombatePanel getCombatePanel() {
		return combatePanel;
	}
 
	public void setCombatePanel(CombatePanel combatePanel) {
		this.combatePanel = combatePanel;
	}
 
	public Partida getPartida() {
		return partida;
	}
 
	public void setPartida(Partida partida) {
		this.partida = partida;
	}
 
	public Combate getCombate() {
		return combate;
	}
 
	public void setCombate(Combate combate) {
		this.combate = combate;
	}
 
	public void setVentana(VentanaPrincipal ventana) {
		this.ventana = ventana;
	}
 
	@Override
	public void actionPerformed(ActionEvent e) {
		if (e.getSource() == combatePanel) {
			if (combatePanel.isShowing()) {
				if (e.getActionCommand().equals("ATACAR")) {
					combatePanel.getBtnAtacar().doClick();
				} else if (e.getActionCommand().equals("DEFENDER")) {
					combatePanel.getBtnDefender().doClick();
				} else if (e.getActionCommand().equals("DESCANSAR")) {
					combatePanel.getBtnDescansar().doClick();
				}
			}
			return;
		}
 
		if (e.getSource() == timer) {
			LuchadorEnCombate jugador = combate.getJugador();
			LuchadorEnCombate cpu = combate.getCpu();
			boolean vidaJugador = moverBarra(combatePanel.getBarVidaJugador(), combatePanel.getLblVidaJugador(),
					Math.max(0, jugador.getVida()), EstilosVista.AMARILLO);
			boolean vidaCpu = moverBarra(combatePanel.getBarVidaCpu(), combatePanel.getLblVidaCpu(),
					Math.max(0, cpu.getVida()), EstilosVista.AMARILLO);
			boolean cansancioJugador = moverBarra(combatePanel.getBarCansancioJugador(),
					combatePanel.getLblCansancioJugador(), jugador.getCansancio(), EstilosVista.BLANCO);
			boolean cansancioCpu = moverBarra(combatePanel.getBarCansancioCpu(), combatePanel.getLblCansancioCpu(),
					cpu.getCansancio(), EstilosVista.BLANCO);
			if (!vidaJugador && !vidaCpu && !cansancioJugador && !cansancioCpu) {
				timer.stop();
				if (combate.haTerminado()) {
					mostrarResultado();
				} else {
					combatePanel.getBtnAtacar().setEnabled(true);
					combatePanel.getBtnDefender().setEnabled(true);
					combatePanel.getBtnDescansar().setEnabled(true);
				}
			}
			return;
		}
 
		if (e.getSource() == resultadoPanel.getBtnContinuar()) {
			resultadoPanel.setVisible(false);
			sonido.reproducirMusica("/sonidos/menu.wav");
			if (partida.isModoHistoria()) {
				if (!partida.haTerminado()) {
					rutaControlador.avanzarRuta();
					ventana.cambiarPantalla("RUTA");
				} else {
					if (partida.getRonda() == 0) {
						ventana.cambiarPantalla("MENU");
					} else {
						if (partida.isHayPremio()) {
							try {
								BDDConnection.getInstance().insertarDesbloqueo(partida.getPremio().getId_Luchador(), ventana.getUsuario().getIdUsuario());
								ventana.getUsuario().getDesbloqueados().add(partida.getPremio());
							} catch (Exception e1) {
								e1.printStackTrace();
							}
						}
						victoriaControlador.prepararVictoria();
						ventana.cambiarPantalla("VICTORIA");
					}
				}
 
			} else {
				ventana.cambiarPantalla("MENU");
			}
			return;
		}
 
		if (e.getSource() == combatePanel.getBtnVolver()) {
			timer.stop();
			confirmarSalidaPanel.setVisible(true);
			combatePanel.getBtnAtacar().setEnabled(false);
			combatePanel.getBtnDefender().setEnabled(false);
			combatePanel.getBtnDescansar().setEnabled(false);
			return;
		}
 
		if (e.getSource() == confirmarSalidaPanel.getBtnNo()) {
			confirmarSalidaPanel.setVisible(false);
			if (!resultadoPanel.isVisible()) {
				timer.start();
			}
			combatePanel.requestFocusInWindow();
			return;
		}
 
		if (e.getSource() == confirmarSalidaPanel.getBtnSi()) {
			confirmarSalidaPanel.setVisible(false);
			resultadoPanel.setVisible(false);
			sonido.reproducirMusica("/sonidos/menu.wav");
			ventana.setPartida(null);
			ventana.cambiarPantalla("MENU");
			return;
		}
 
		if (e.getSource() == combatePanel.getBtnAtacar()) {
			String accionJugador = Combate.ATAQUE;
			String accionCpu = combate.elegirAccionCpu();
			combate.hacerTurno(accionJugador, accionCpu);
			actualizarPanel(accionJugador, accionCpu);
			return;
		}
 
		if (e.getSource() == combatePanel.getBtnDefender()) {
			String accionJugador = Combate.DEFENSA;
			String accionCpu = combate.elegirAccionCpu();
			combate.hacerTurno(accionJugador, accionCpu);
			actualizarPanel(accionJugador, accionCpu);
			return;
		}
 
		if (e.getSource() == combatePanel.getBtnDescansar()) {
			String accionJugador = Combate.DESCANSO;
			String accionCpu = combate.elegirAccionCpu();
			combate.hacerTurno(accionJugador, accionCpu);
			actualizarPanel(accionJugador, accionCpu);
			return;
		}
		
		if(e.getSource()== combatePanel.getBtnSonido()) {
			sonido.alternarSilencio();
			combatePanel.actualizarIconoSonido(sonido.isSilenciado());
			ventana.getMenuPanel().actualizarIconoSonido(sonido.isSilenciado());
			combatePanel.requestFocusInWindow();
			return;
			
		}
		
	}
 
	private void mostrarResultado() {
		LuchadorEnCombate jugador = combate.getJugador();
		LuchadorEnCombate cpu = combate.getCpu();
		String nombreJugador = jugador.getLuchador().getNombre();
		String nombreCpu = cpu.getLuchador().getNombre();
 
		if (combate.ganaJugador()) {
			partida.registrarVictoria();
			menuControlador.recargarMenu();
			resultadoPanel.getLblResultado().setText("¡VICTORIA!");
			resultadoPanel.getLblResultado().setForeground(EstilosVista.AMARILLO);
			resultadoPanel.getLblSubtitulo()
					.setText(nombreJugador + " derrota a " + nombreCpu + " en " + combate.getTurno() + " turnos");
		} else {
			partida.registrarDerrota();
			menuControlador.recargarMenu();
			resultadoPanel.getLblResultado().setText("DERROTA");
			resultadoPanel.getLblResultado().setForeground(EstilosVista.ROJO_ERROR);
			resultadoPanel.getLblSubtitulo()
					.setText(nombreCpu + " derrota a " + nombreJugador + " en " + combate.getTurno() + " turnos");
		}
 
		resultadoPanel.getLblNombreJugador().setText(nombreJugador);
		resultadoPanel.getLblNombreCpu().setText(nombreCpu);
 
		int[] datosJugador = { Math.max(0, jugador.getVida()), jugador.getDanioTotal(), jugador.getDanioRepelido(),
				jugador.getAtaquesAcertados(), jugador.getAtaquesFallidos(), jugador.getDefensasAcertadas(),
				jugador.getDefensasFallidas(), jugador.getDescansos() };
		int[] datosCpu = { Math.max(0, cpu.getVida()), cpu.getDanioTotal(), cpu.getDanioRepelido(),
				cpu.getAtaquesAcertados(), cpu.getAtaquesFallidos(), cpu.getDefensasAcertadas(),
				cpu.getDefensasFallidas(), cpu.getDescansos() };
 
		JLabel[] valoresJugador = resultadoPanel.getLblValoresJugador();
		JLabel[] valoresCpu = resultadoPanel.getLblValoresCpu();
		for (int i = 0; i < valoresJugador.length; i++) {
			valoresJugador[i].setText(String.valueOf(datosJugador[i]));
			valoresCpu[i].setText(String.valueOf(datosCpu[i]));
			valoresJugador[i].setForeground(EstilosVista.BLANCO);
			valoresCpu[i].setForeground(EstilosVista.BLANCO);
 
			if (i != 7 && datosJugador[i] != datosCpu[i]) {
				boolean mejorJugador = datosJugador[i] > datosCpu[i];
				if (i == 4 || i == 6) {
					mejorJugador = !mejorJugador;
				}
				if (mejorJugador) {
					valoresJugador[i].setForeground(EstilosVista.VERDE);
				} else {
					valoresCpu[i].setForeground(EstilosVista.VERDE);
				}
			}
		}
 
		combatePanel.getBtnVolver().setEnabled(false);
		resultadoPanel.setVisible(true);
		resultadoPanel.getBtnContinuar().requestFocusInWindow();
	}
 
	private boolean moverBarra(JProgressBar barra, JLabel etiqueta, int objetivo, Color colorNormal) {
		int valor = barra.getValue();
		if (valor < objetivo) {
			valor++;
		} else if (valor > objetivo) {
			valor--;
		}
		barra.setValue(valor);
		etiqueta.setText(String.valueOf(valor));
		if (valor < 30) {
			barra.setForeground(EstilosVista.NARANJA);
		} else {
			barra.setForeground(colorNormal);
		}
		return valor != objetivo;
	}
 
	private void actualizarPanel(String accionJugador, String accionCpu) {
		LuchadorEnCombate jugador = combate.getJugador();
		LuchadorEnCombate cpu = combate.getCpu();
 
		combatePanel.getBtnAtacar().setEnabled(false);
		combatePanel.getBtnDefender().setEnabled(false);
		combatePanel.getBtnDescansar().setEnabled(false);
 
		String gifJugador = "inicio";
		String mensajeJugador = "";
		if (jugador.getVida() <= 0) {
			gifJugador = "muerte";
			mensajeJugador = "HA MUERTO!!!";
		} else if (!jugador.isHaFallado()) {
			if (accionJugador.equals(Combate.ATAQUE)) {
				gifJugador = "ataque";
				mensajeJugador = "ATACA!";
			} else if (accionJugador.equals(Combate.DEFENSA)) {
				gifJugador = "defensa";
				mensajeJugador = "SE CUBRE!";
			} else if (accionJugador.equals(Combate.DESCANSO)) {
				gifJugador = "descanso";
				mensajeJugador = "Descansa!";
			}
		} else {
			gifJugador = "fallo";
			mensajeJugador = "ESTÁ SIN FUERZAS!";
		}
 
		String gifCpu = "inicio";
		String mensajeCpu = "";
		if (cpu.getVida() <= 0) {
			gifCpu = "muerte";
			mensajeCpu = "HA MUERTO!!!";
		} else if (!cpu.isHaFallado()) {
			if (accionCpu.equals(Combate.ATAQUE)) {
				gifCpu = "ataque";
				mensajeCpu = "ATACA!";
			} else if (accionCpu.equals(Combate.DEFENSA)) {
				gifCpu = "defensa";
				mensajeCpu = "SE CUBRE!";
			} else if (accionCpu.equals(Combate.DESCANSO)) {
				gifCpu = "descanso";
				mensajeCpu = "Descansa!";
			}
		} else {
			gifCpu = "fallo";
			mensajeCpu = "ESTÁ SIN FUERZAS!";
		}
 
		if (jugador.getVida() > 0 && cpu.getVida() <= 0) {
			gifJugador = "victoria";
		}
		if (cpu.getVida() > 0 && jugador.getVida() <= 0) {
			gifCpu = "victoria";
		}
 
		String nombreJugador = jugador.getLuchador().getNombre();
		String nombreCpu = cpu.getLuchador().getNombre();
		combatePanel.getLblImagenJugador()
				.setIcon(new ImageIcon(getClass().getResource("/gif/" + nombreJugador + "/" + gifJugador + ".gif")));
		combatePanel.getLblAccionJugador().setText(nombreJugador + " " + mensajeJugador);
 
		combatePanel.getLblImagenCpu()
				.setIcon(new ImageIcon(getClass().getResource("/gif/" + nombreCpu + "/" + gifCpu + ".gif")));
		combatePanel.getLblAccionCpu().setText(nombreCpu + " " + mensajeCpu);
 
		if (!combate.haTerminado()) {
			combatePanel.getLblRonda().setText(String.valueOf(combate.getTurno() + 1));
		}
 
		timer.start();
	}
 
	public RutaControlador getRutaControlador() {
		return rutaControlador;
	}
 
	public void setRutaControlador(RutaControlador rutaControlador) {
		this.rutaControlador = rutaControlador;
	}
 
	public VictoriaControlador getVictoriaControlador() {
		return victoriaControlador;
	}
 
	public void setVictoriaControlador(VictoriaControlador victoriaControlador) {
		this.victoriaControlador = victoriaControlador;
	}

	public MenuControlador getMenuControlador() {
		return menuControlador;
	}

	public void setMenuControlador(MenuControlador menuControlador) {
		this.menuControlador = menuControlador;
	}
	
	
 
 
}
 