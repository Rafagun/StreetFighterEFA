package modelo;

public class LuchadorEnCombate {

	private Luchador luchador;
	private int vida;
	private int cansancio;
	private String ultimaAccion;
	private int ultimoGolpe;
	private int ultimoDanioRecibido;
	private boolean haFallado;
	private int danioTotal, danioRepelido;
	private int ataquesAcertados, defensasAcertadas, descansos, ataquesFallidos, defensasFallidas;

	public LuchadorEnCombate(Luchador luchador) {

		this.luchador = luchador;
		this.vida = 100;
		this.cansancio = 100;
		this.ultimaAccion = "";
		this.ultimoGolpe = 0;
		this.ultimoDanioRecibido = 0;
		this.haFallado = false;
		this.danioTotal = 0;
		this.ataquesAcertados = 0;
		this.defensasAcertadas = 0;
		this.descansos = 0;
		this.ataquesFallidos = 0;
		this.defensasFallidas = 0;
		this.danioRepelido = 0;

	}

	public Luchador getLuchador() {
		return luchador;
	}

	public void setLuchador(Luchador luchador) {
		this.luchador = luchador;
	}

	public int getVida() {
		return vida;
	}

	public void setVida(int vida) {
		this.vida = vida;
	}

	public int getCansancio() {
		return cansancio;
	}

	public void setCansancio(int cansancio) {
		this.cansancio = cansancio;
	}

	public String getUltimaAccion() {
		return ultimaAccion;
	}

	public void setUltimaAccion(String ultimaAccion) {
		this.ultimaAccion = ultimaAccion;
	}

	public int getUltimoGolpe() {
		return ultimoGolpe;
	}

	public void setUltimoGolpe(int ultimoGolpe) {
		this.ultimoGolpe = ultimoGolpe;
	}

	public int getUltimoDanioRecibido() {
		return ultimoDanioRecibido;
	}

	public void setUltimoDanioRecibido(int ultimoDanioRecibido) {
		this.ultimoDanioRecibido = ultimoDanioRecibido;
	}

	public boolean isHaFallado() {
		return haFallado;
	}

	public void setHaFallado(boolean haFallado) {
		this.haFallado = haFallado;
	}

	public int getDanioTotal() {
		return danioTotal;
	}

	public void setDanioTotal(int danioTotal) {
		this.danioTotal = danioTotal;
	}
	
	public int getAtaques() {
		return ataquesAcertados;
	}

	public void setAtaques(int ataques) {
		this.ataquesAcertados = ataques;
	}

	public int getDefensas() {
		return defensasAcertadas;
	}

	public void setDefensas(int defensas) {
		this.defensasAcertadas = defensas;
	}

	public int getDescansos() {
		return descansos;
	}

	public void setDescansos(int descansos) {
		this.descansos = descansos;
	}

	public int getAtaquesFallidos() {
		return ataquesFallidos;
	}

	public void setAtaquesFallidos(int ataquesFallidos) {
		this.ataquesFallidos = ataquesFallidos;
	}

	public int getDefensasFallidas() {
		return defensasFallidas;
	}

	public void setDefensasFallidas(int defensasFallidas) {
		this.defensasFallidas = defensasFallidas;
	}
	
	
	

	public int getDanioRepelido() {
		return danioRepelido;
	}

	public void setDanioRepelido(int danioRepelido) {
		this.danioRepelido = danioRepelido;
	}

	public int getAtaquesAcertados() {
		return ataquesAcertados;
	}

	public void setAtaquesAcertados(int ataquesAcertados) {
		this.ataquesAcertados = ataquesAcertados;
	}

	public int getDefensasAcertadas() {
		return defensasAcertadas;
	}

	public void setDefensasAcertadas(int defensasAcertadas) {
		this.defensasAcertadas = defensasAcertadas;
	}

	public void resetValores() {

		this.vida = 100;
		this.cansancio = 100;
		this.ultimaAccion = "";
		this.ultimoGolpe = 0;
		this.ultimoDanioRecibido = 0;
		this.haFallado = false;
		this.danioTotal = 0;
		this.ataquesAcertados = 0;
		this.defensasAcertadas = 0;
		this.descansos = 0;
		this.ataquesFallidos = 0;
		this.defensasFallidas = 0;
		this.danioRepelido = 0;

	}

	
	

}
