public class MiniJuego {
	private Jugador actual;
	private boolean juado;
	private int puntajeObt;
	public MiniJuego(Jugador actual, boolean juado, int PuntajeObt) {
		
		this.actual = actual;
		this.juado = juado;
		this.puntajeObt = PuntajeObt;
	}
	public Jugador getActual() {
		return actual;
	}
	public boolean isJuado() {
		return juado;
	}
	public int getpuntajeObt() {
		return puntajeObt;
	}
	
	public void setJuado(boolean juado) {
		this.juado = juado;
	}
	public void setPuntajeObt(int puntajeObt) {
		this.puntajeObt = puntajeObt;
	}
	
	
	
	
}
