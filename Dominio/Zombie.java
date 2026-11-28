package Dominio;



import App.Mordedor;
import App.Regenerable;

import App.calculoCarreraCementerio;
import App.miniJuego;

public class Zombie  extends Monstrous implements Regenerable, Mordedor{
	private int FuerzaMordida;
	private boolean Morder;
	private boolean Regenerarse;

	public Zombie(String tipo, int vida, int velocidad, int fuerza, int resistencia, int fuerzaMordida) {
		super(tipo, vida, velocidad, fuerza, resistencia);
		this.FuerzaMordida = fuerzaMordida;
		this.Morder=false;
		this.Regenerarse=false;
	}
	

	public int getFuerzaMordida() {
		return FuerzaMordida;
	}


	@Override
	public String toString() {
		return "Zombie [=" + super.toString() + ",Fuerza de mordida =" + this.FuerzaMordida + "]";
	}


	

	@Override
	public boolean Mordedor() {
		// preguntar de que si ya ha sido usado
		if(this.Morder ==false) {
			this.Morder =true;
			activadoMorder();
			return true;
		}else {
			usadoMorder();		
		}
		return false;
	}


	public String usadoMorder() {
		// Dice que ha se ha usado
		return "Ya ha sido usado ateriormente.No se puede usar el multiplicxador.";
		
	}


	public String activadoMorder() {
		// Se notifica que se ha activado
		return "Activada habilidad de la Zombie: Morder";
		
	}


	@Override
	public boolean Regenerarse() {
		// preguntar de que si ya ha sido usado
		if(this.Regenerarse ==false) {
			Regenerarse =true;
			activadoRegenerar();
			return true;
		}else {
			usadoRegenerar();
		}
		return false;
	}


	public String usadoRegenerar() {
		// Se notifica que se ha activado
		return "Activada habilidad de la Zombie: Regenerar";
		
	}


	public String activadoRegenerar() {
		// Dice que ha se ha usado
		return "Ya ha sido usado ateriormente.No se puede usar el multiplicxador.";
		
	}


	@Override
	public void accept(miniJuego visitor) {
		// TODO Auto-generated method stub
		visitor.miniJuego(this);
	}


	@Override
	public double potencialSobrevivirAmanecer() {
		double potencial= this.getResistencia() * this.getVida() /100;
		return potencial;
	}


	@Override
	public double potencialLanzamientoLapidas() {
		double puntaje=this.getFuerza() * this.getResistencia() / 100;
		return puntaje;
	}


	@Override
	public double potencialCazaCalabazas() {
		double potencial=(this.getFuerzaMordida() * this.getVida())/100 + (this.getResistencia()/2);
		return potencial;
	}


	@Override
	public double potencialCarreraCementerio() {
		double potencial=this.getVelocidad() * this.getResistencia()/100;
		return potencial;
	}


	

	
}
