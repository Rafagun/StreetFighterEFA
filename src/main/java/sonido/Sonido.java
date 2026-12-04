package sonido;

import java.net.URL;

import javax.sound.sampled.AudioInputStream;
import javax.sound.sampled.AudioSystem;
import javax.sound.sampled.Clip;

public class Sonido {

	private Clip musica;
	private boolean silenciado;

	public Sonido() {
		musica = null;
		silenciado = false;
	}

	public void reproducirMusica(String ruta) {
		pararMusica();
		try {
			URL url = getClass().getResource(ruta);
			AudioInputStream audio = AudioSystem.getAudioInputStream(url);
			musica = AudioSystem.getClip();
			musica.open(audio);
			if (!silenciado) {
				musica.loop(Clip.LOOP_CONTINUOUSLY);
			}
		} catch (Exception e) {
			System.out.println("No se pudo reproducir " + ruta);
		}
	}

	public void pararMusica() {
		if (musica != null) {
			musica.stop();
			musica.close();
			musica = null;
		}
	}

	public void alternarSilencio() {
		silenciado = !silenciado;
		if (musica != null) {
			if (silenciado) {
				musica.stop();
			} else {
				musica.loop(Clip.LOOP_CONTINUOUSLY);
			}
		}
	}

	public boolean isSilenciado() {
		return silenciado;
	}
}