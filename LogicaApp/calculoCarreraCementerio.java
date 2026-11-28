package App;
import App.miniJuego;
import Dominio.Momia;
import Dominio.Monstrous;
import Dominio.Zombie;
import Dominio.hombreLobo;
import Dominio.vampiro;


public class calculoCarreraCementerio implements miniJuego {

	

	

	@Override
	public int calcularPuntaje(double potencial, double potenciador) {
		// TODO Auto-generated method stub
		int puntaje=0;
		puntaje = (int) Math.round(potencial * 10 * potenciador);
		return puntaje;
	}

	@Override
	public void miniJuego(Monstrous m) {
		// TODO Auto-generated method stub
		
	}
	
	

	
		
	}

	
	
	

	
	
