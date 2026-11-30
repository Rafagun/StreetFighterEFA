package modelo;

public class Combate {

	private LuchadorEnCombate jugador;
	private LuchadorEnCombate cpu;
	private int turno;

	public Combate(LuchadorEnCombate jugador, LuchadorEnCombate cpu) {

		this.jugador = jugador;
		this.cpu = cpu;
		this.turno = 0;
	}

	public LuchadorEnCombate getJugador() {
		return jugador;
	}

	public void setJugador(LuchadorEnCombate jugador) {
		this.jugador = jugador;
	}

	public LuchadorEnCombate getCpu() {
		return cpu;
	}

	public void setCpu(LuchadorEnCombate cpu) {
		this.cpu = cpu;
	}

	public int getTurno() {
		return turno;
	}

	public void setTurno(int turno) {
		this.turno = turno;
	}

}
