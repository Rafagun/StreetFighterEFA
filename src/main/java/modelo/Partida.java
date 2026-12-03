 package modelo;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

import basededatos.BDDConnection;

public class Partida {

	private Usuario usuario;
	private boolean modoHistoria;
	private boolean hayPremio;
	private Luchador jugador;
	private List<Luchador> todosLuchadores;
	private List<Luchador> rivales;

	private int ronda;
	private Combate combate;

	public Partida(Usuario usuario, boolean modoHistoria, List<Luchador> todosLuchadores) {

		this.usuario = usuario;
		this.modoHistoria = modoHistoria;
		this.todosLuchadores = todosLuchadores;
		this.jugador = null;
		this.rivales = new ArrayList<>();
		this.ronda = 0;
		this.hayPremio = false;
		this.combate = null;
	}

	public void seleccionarRivales() {
		rivales.clear();
		Luchador bison = todosLuchadores.get(14);

		List<Luchador> candidatos = new ArrayList<Luchador>(todosLuchadores);
		candidatos.remove(jugador);
		candidatos.remove(bison);

		List<Luchador> premios = new ArrayList<>();
		for (Luchador candidato : candidatos) {
			if (!usuario.getDesbloqueados().contains(candidato)) {
				premios.add(candidato);
			}
		}

		Luchador luchadorPremio = null;
		if (premios.isEmpty()) {
			hayPremio = false;
		} else {
			Collections.shuffle(premios);
			luchadorPremio = premios.get(0);
			candidatos.remove(luchadorPremio);
			hayPremio = true;
		}

		Collections.shuffle(candidatos);
		int numRivales;
		if (hayPremio) {
			numRivales = 4;
		} else {
			numRivales = 5;
		}

		for (int i = 0; i < numRivales; i++) {
			rivales.add(candidatos.get(i));
		}
		if (hayPremio) {
			rivales.add(luchadorPremio);
		}

		rivales.add(bison);
		ronda = 0;
	}

	public void iniciarCombate() {
		LuchadorEnCombate jugadorCombate = new LuchadorEnCombate(this.jugador);
		LuchadorEnCombate cpuCombate = new LuchadorEnCombate(rivalActual());
		this.combate = new Combate(jugadorCombate, cpuCombate);

	}

	public Luchador getPremio() {

		if (hayPremio) {

			Luchador premio = rivales.get(4);
			return premio;
		}

		return null;
	}

	public Luchador rivalActual() {
		Luchador rival = rivales.get(ronda);
		return rival;
	}


	public void registrarVictoria() {
		usuario.setVictorias(usuario.getVictorias() + 1);
		ronda++;
		try {
			BDDConnection.getInstance().actualizarVictorias(usuario);
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}

	}

	public void registrarDerrota() {
		usuario.setDerrotas(usuario.getDerrotas() + 1);
		try {
			BDDConnection.getInstance().actualizarDerrotas(usuario);
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		ronda = 0;

	}

	public boolean haTerminado() {

		if (ronda == rivales.size()) {
			return true;

		}

		return false;

	}

	
	public boolean estaDisponible(Luchador luchador) {

		if (!modoHistoria) {
			return true;
		}

		if (this.usuario.getDesbloqueados().contains(luchador)) {
			return true;
		}

		return false;

	}

	public void elegirRivalEnfrentamiento(Luchador rival) {
		rivales.clear();
		ronda = 0;
		rivales.add(rival);
	}

	public Usuario getUsuario() {
		return usuario;
	}

	public void setUsuario(Usuario usuario) {
		this.usuario = usuario;
	}

	public boolean isModoHistoria() {
		return modoHistoria;
	}

	public void setModoHistoria(boolean modoHistoria) {
		this.modoHistoria = modoHistoria;
	}

	public boolean isHayPremio() {
		return hayPremio;
	}

	public void setHayPremio(boolean hayPremio) {
		this.hayPremio = hayPremio;
	}

	public Luchador getJugador() {
		return jugador;
	}

	public void setJugador(Luchador jugador) {
		this.jugador = jugador;
	}

	public List<Luchador> getTodosLuchadores() {
		return todosLuchadores;
	}

	public void setTodosLuchadores(List<Luchador> todosLuchadores) {
		this.todosLuchadores = todosLuchadores;
	}

	public List<Luchador> getRivales() {
		return rivales;
	}

	public void setRivales(List<Luchador> rivales) {
		this.rivales = rivales;
	}

	public int getRonda() {
		return ronda;
	}

	public void setRonda(int ronda) {
		this.ronda = ronda;
	}

	public Combate getCombate() {
		return combate;
	}

	public void setCombate(Combate combate) {
		this.combate = combate;
	}

}
