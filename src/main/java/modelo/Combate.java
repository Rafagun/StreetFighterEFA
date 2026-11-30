package modelo;

import java.util.Random;

public class Combate {

	private LuchadorEnCombate jugador;
	private LuchadorEnCombate cpu;
	private int turno;
	private static final String ATAQUE = "ATAQUE";
	private static final String DEFENSA = "DEFENSA";
	private static final String DESCANSO = "DESCANSO";

	public Combate(LuchadorEnCombate jugador, LuchadorEnCombate cpu) {
		this.jugador = jugador;
		this.cpu = cpu;
		this.turno = 0;
	}
	
	public void hacerTurno(String accionJugador, String accionCpu) {
	    turno++;
	    prepararAccion(jugador, accionJugador);
	    prepararAccion(cpu, accionCpu);
	    resolverGolpe(jugador, cpu);
	    resolverGolpe(cpu, jugador);
	}

	private void prepararAccion(LuchadorEnCombate luchador, String accion) {
	    Luchador datos = luchador.getLuchador();
	    int valor;
	    int coste;
	    if (accion.equals("ATACAR")) {
	        valor = aleatorio(datos.getPotencia());
	        coste = valor;
	    } else if (accion.equals("DEFENDER")) {
	        valor = aleatorio(datos.getVelocidad());
	        coste = (valor + 1) / 2;
	    } else {
	        valor = aleatorio(datos.getFisico());
	        coste = -valor;
	    }
	    luchador.setUltimaAccion(accion);
	    luchador.setUltimoGolpe(valor);
	    luchador.setUltimoDanioRecibido(0);
	    luchador.setHaFallado(coste > luchador.getCansancio());
	    if (luchador.isHaFallado()) {
	        if (accion.equals("ATACAR")) {
	            luchador.setAtaquesFallidos(luchador.getAtaquesFallidos() + 1);
	        } else {
	            luchador.setDefensasFallidas(luchador.getDefensasFallidas() + 1);
	        }
	    } else {
	        luchador.setCansancio(Math.min(100, luchador.getCansancio() - coste));
	        if (accion.equals("DESCANSAR")) {
	            luchador.setDescansos(luchador.getDescansos() + 1);
	        }
	    }
	}

	private void resolverGolpe(LuchadorEnCombate atacante, LuchadorEnCombate defensor) {
	    if (!atacante.getUltimaAccion().equals("ATACAR") || atacante.isHaFallado()) {
	        return;
	    }
	    int danio = atacante.getUltimoGolpe();
	    if (defensor.getUltimaAccion().equals("DEFENDER") && !defensor.isHaFallado()) {
	        danio = Math.max(0, danio - defensor.getUltimoGolpe());
	        defensor.setDanioRepelido(defensor.getDanioRepelido() + atacante.getUltimoGolpe() - danio);
	        defensor.setDefensas(defensor.getDefensas() + 1);
	    }
	    if (danio > 0) {
	        atacante.setAtaques(atacante.getAtaques() + 1);
	    } else {
	        atacante.setAtaquesFallidos(atacante.getAtaquesFallidos() + 1);
	    }
	    defensor.setVida(defensor.getVida() - danio);
	    defensor.setUltimoDanioRecibido(danio);
	    atacante.setDanioTotal(atacante.getDanioTotal() + danio);
	}

	private int aleatorio(int atributo) {
		Random random = new Random();
	    int minimo = (atributo + 1) / 2;
	    int posibilidades = random.nextInt(atributo - minimo + 1);
	    return minimo + posibilidades;
	}

	public boolean haTerminado() {
	    return jugador.getVida() <= 0 || cpu.getVida() <= 0;
	}

	public boolean ganaJugador() {
		boolean gana = false;
	    if (jugador.getVida() <= 0 && cpu.getVida() <= 0) {
	    	if (jugador.getVida() > cpu.getVida()) {
	    		gana = true;
	    	} 
	    } else if  (jugador.getVida() > cpu.getVida()) {
	    		gana = true;
	    	}
	    return gana;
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
