
package App;
//Valentina Castillo rut=15.166.692-2   Carrera:ITI

import java.io.BufferedWriter;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.util.Iterator;
import java.util.Scanner;

import Dominio.Jugador;
import Dominio.MiniJuego;
import Dominio.Momia;
import Dominio.Monstrous;
import Dominio.Zombie;
import Dominio.hombreLobo;

import Dominio.vampiro;


public class Main {
	static String jugadorActual=""; 
	static boolean jugoAlgo=false;
	static interfaceImple interf=null;
	static calculoCarreraCementerio cement=new calculoCarreraCementerio();
	static Scanner s=new Scanner(System.in);
	static Jugador jugador=null;
	static MiniJuego carreracementerio=new MiniJuego(jugador,false,0);;	
	static MiniJuego cazaCalab=new MiniJuego(jugador,false,0);
	static MiniJuego lanLap=new MiniJuego(jugador,false,0);
	static MiniJuego sobAmna=new MiniJuego(jugador,false,0);
	static int option=0;
	
	
	
	public static void main(String[] args) throws IOException {
		if(interf == null) {
			interf= new interfaceImple();
			
		}
		
		
		File archivo=new File("Registros.txt");
		leerArchivosRegistro(archivo);
		
		File arch=new File("Monstruos.txt");
		
		leerArchivoMonstruos(arch);
		menu();
		menuMiniJuego(jugador);
	
	}

	public static void menuMiniJuego(Jugador jugador2) {
		// Se presenta el minijuego
		String opc="";
		int o=0;
		while(!opc.equalsIgnoreCase("6")) {
		System.out.println(""
				+ "1) Jugar un minijuego\r\n"
				+ "2) Ver catálogo de monstruos\r\n"
				+ "3) Ver historial de la sesión\r\n"
				+ "4) Ver ranking de jugadores\r\n"
				+ "5) Terminar sesión\r\n"
				+ "6) Salir");
	
		System.out.println("Ingrese la opción que desee:");
		try {
			System.out.println();
			opc=s.nextLine();
			o=Integer.parseInt(opc);
		}catch(NumberFormatException e) {
			System.out.println("Error al ingresar el valor.");
		}
		while(1>o || o>6) {
			
			System.out.println("Valores fuera del Rango permitido");
			try {
				System.out.print("Escoja el juego que desee usar:");
				System.out.println();
				opc=s.nextLine();
				o=Integer.parseInt(opc);
			}catch(NumberFormatException e) {
				System.out.println("Error al ingresar el valor.");
			}
		}
		
		switch(o) {
		case 1:
			jugarMiniJuego(false,jugador2);
			break;
		case 2:
			catalogoMounstros();
			
			break;
		case 3:
			historialSesion();
			break;
		case 4:
			rankingJugadores();
			break;
		case 5:
			terminarSesion();
			break;
		case 6:
			salir();
			break;
		}
		
		}
	}

	public static void salir() {
		// sALIR DE SESIÓN.
		System.out.println("Adios...");
		
	}

	public static void terminarSesion() {
		// Se muestra el puntaje total de la sesión primero.
		int puntuacionMax=0;
		boolean existe=false;
		boolean mismaPuntuacion=false;
		System.out.println("Puntaje total de la sesión:");
		System.out.println(""
				+ " Minijuegos");
		System.out.println();
		System.out.println(
				"1) Carrera del Cementerio:"+carreracementerio.getpuntajeObt()+"\r\n"+//Recorre el cementerio de punta a punta antes de que el sepulturero te vea.
				"2) Caza de Calabazas:"+ cazaCalab.getpuntajeObt() +" \r\n"+//Muerde la mayor cantidad de calabazas del huerto en 60 segundos.
				"3) Lanzamiento de Lápidas:" + lanLap.getpuntajeObt() + " \r\n"+//Lanza una lápida lo más lejos posible.
				"4) Sobrevivir al Amanecer:"+sobAmna.getpuntajeObt()+"\r\n");
		System.out.println();
		System.out.println("Guardando partida...");
		
		if(jugoAlgo =true) {
			existe=interf.esNuevo(jugadorActual);
		}
		if (existe == true) {
			guardarPartida();
		}else {
			mismaPuntuacion=interf.mismaPuntuacion(jugadorActual,puntuacionMax);
			if(mismaPuntuacion == true) {
				guardarPartida();
			}else {
				guardarPartida();
			}
		}
		
		
	}

	public static void guardarPartida() {
		// Se llama a los comandos para guardar/sobreescribir documento
		try {
			FileWriter sobreEscribir= new FileWriter("Registros.txt");
			BufferedWriter escritor= new BufferedWriter(sobreEscribir);
			System.out.println(interf.guardarPartidajugNuevo(escritor));
			escritor.close();
			
		}catch(Exception e) {
			System.out.println("Error al sobreescribir el archivo.");
		}
		menu();
	}

	public static void rankingJugadores() {
		// Ordenarlos de mayor a menor.
		interf.ordenarRegistros();
		int cantJugadores=interf.cantJugadores();
		
		for (int i = 0; i < cantJugadores; i++) {
			System.out.println(interf.imprimJugadores(i));
			
		}
		
		
	}

	public static void historialSesion() {
		// TODO Auto-generated method stub
		
	}

	public static void catalogoMounstros() {
		// Muestra los mounstros.
		System.out.println("Monstrar monstruos disponibles: ");
		int largoTotal=buscarTamañoMo();
		int largoUsado=largoUsado();
		for (int i = 0; i < largoTotal; i++) {
			System.out.println(interf.mostrarListaTotal(i));		
		}
		System.out.println();
		System.out.println("Monstruos usados");
		for (int i = 0; i < largoTotal; i++) {
			System.out.println(interf.mostrarListaUsados(i));			
		}
		
	}

	public static int largoUsado() {
		// Obtener la cantidad de mosnturos usados.
		return interf.largoUsa();
	}

	public static void jugarMiniJuego(boolean revisar,Jugador jugador2) {
		boolean inicioSesión=true;
		
		// Escoger las el juego que quiera jugar;
		if(revisar == false) {
		while(inicioSesión) {

		System.out.println(""
				+ " Minijuegos");
		System.out.println();
		System.out.println(
				  "1) Carrera del Cementerio:"+completado(carreracementerio)+"\r\n"+//Recorre el cementerio de punta a punta antes de que el sepulturero te vea.
				  "2) Caza de Calabazas:"+ completado(cazaCalab) +" \r\n"+//Muerde la mayor cantidad de calabazas del huerto en 60 segundos.
				  "3) Lanzamiento de Lápidas:" + completado(lanLap) + " \r\n"+//Lanza una lápida lo más lejos posible.
				  "4) Sobrevivir al Amanecer:"+completado(sobAmna)+"\r\n"+
				  "5) Terminar sesión \r\n"+
				  "6)  Salir");//Aguanta en pie cuando salgan los primeros rayos de sol.
		System.out.println();
		try {
			System.out.print("Escoja el juego que desee usar:");
			System.out.println();
			option=s.nextInt();
		}catch(Exception e) {
			System.out.println("Error al ingresar el valor.");
		}

		while(0>option || option>7) {
		System.out.println("Valor fuera de rango, escoja alguna opción correcta.");
		try {
			System.out.print("Escoja el juego que desee usar:");
			System.out.println();
			option=s.nextInt();
		}catch(Exception e) {
			System.out.println("Error al ingresar el valor.");
			}
		}


		switch(option) {
		case 1://No se como hacer que se puede imprimir los presenter
			if(carreracementerio.isJuado() == false) {
				carreraCementerio(jugador,carreracementerio);
			}else {
				System.out.println("Este juego ya se a jugado.En esta sesión ya no se puede Jugar");
				System.out.println("El puntaje es "+carreracementerio.getpuntajeObt());
			}

			break;
		case 2:
			if(cazaCalab.isJuado() == false) {
				cazaCalabaza(jugador,cazaCalab);
			}else {
				System.out.println("Este juego ya se a jugado.En esta sesión ya no se puede Jugar");
				System.out.println("El puntaje es "+cazaCalab.getpuntajeObt());
			}
			break;

		case 3:
			if(lanLap.isJuado() == false) {
				lanzamientoLapidas(jugador,lanLap);
			}else {
				System.out.println("Este juego ya se a jugado.En esta sesión ya no se puede Jugar");
				System.out.println("El puntaje es "+lanLap.getpuntajeObt());
			}
			break;

		case 4:
			if(sobAmna.isJuado() == false) {
				SobrevivirAmanecer(jugador,sobAmna);
			}else {
				System.out.println("Este juego ya se a jugado.En esta sesión ya no se puede Jugar");
				System.out.println("El puntaje es "+sobAmna.getpuntajeObt());
			}
			break;

		}
		if(carreracementerio.isJuado() == true && cazaCalab.isJuado() == true && lanLap.isJuado() == true && sobAmna.isJuado() == true) {
			jugoAlgo = true;
			revisar =true;
			}
		}
	}
	}


	
		

public static void SobrevivirAmanecer(Jugador jugador2, MiniJuego sobAmna2) {
		// TODO Auto-generated method stub
	int lugar=-1;
	int cantMonstruos=0;
	cantMonstruos=buscarTamañoMo();
	System.out.println(cantMonstruos);
	Monstrous escogido=null; 
	int puntaje1=sobAmna2.getpuntajeObt();
	System.out.println("Monstruos disponibles:");
	for (int i = 0; i < cantMonstruos; i++) {
		System.out.print(i+")");
		System.out.println(interf.escogerMonstruos(i));
	}
	while(lugar<=-1) {
	try {
		System.out.println("Escoja el Mounstruo para la carrera en el cementerio:");
		
		lugar=s.nextInt();
	}catch(Exception e) {
		System.out.println("Número no ingresable.");
		}
	}
	escogido=interf.obtenerMonstruo(lugar);
	
	
	if(escogido == null) {
		System.out.println("No quedan monsturos disponibles. No se puede escoger");
		System.out.println("Volviendo al menú principal");
		
	}else {
		System.out.println("Se ha escogido"+escogido.getTipo());
		System.out.println(escogido.toString());
		calculoSobrevivirAmanecer(escogido,puntaje1);
		sobAmna2.setJuado(true);
	}
	
	}

	public static void calculoSobrevivirAmanecer(Monstrous escogido, int puntaje4) {
		// Para escoger  con cual monstruo.
		String tipo=escogido.getTipo();
		boolean act=false;
		int puntaje=0;
		double pot=0;
		String opciones="";
		
		
		while(!opciones.equalsIgnoreCase("Si") ||!opciones.equalsIgnoreCase("No")) {
		if(escogido instanceof  Regenerable) {
			System.out.println("Desea activar habilidad volador?");
			System.out.println("Si/No");
			try {
				opciones=s.nextLine();
			}catch(Exception e) {
				System.out.println("Error al ingresar De nuevo");
			}
			
				
			}
				
			
		}
		if(opciones.equalsIgnoreCase("Si")) {
			pot=escogido.potencialCarreraCementerio();
			cement.calcularPuntaje(pot, 1.5);
		}else {
			cement.calcularPuntaje(pot, 1.0);
		}
		
		
	}

	public static void lanzamientoLapidas(Jugador jugador2, MiniJuego lanLap2) {
		// Lanza una lápida lo más lejos posible.
		int lugar=-1;
		int cantMonstruos=0;
		cantMonstruos=buscarTamañoMo();
		Monstrous escogido=null; 
		System.out.println("Monstruos disponibles: ");
		for (int i = 0; i < cantMonstruos; i++) {
			System.out.print(i+")");
			System.out.println(interf.escogerMonstruos(i));
		}
		//Muerde la mayor  cantidad de calabazas del huerto en 60 seg.
		while(lugar<=-1) {
			try {
				System.out.println("Escoja el Mounstruo para la caza de calabazas.");
				lugar=s.nextInt();
			}catch(Exception e) {
				System.out.println("Número no ingresable.");
				}
			}
			escogido=interf.obtenerMonstruo(lugar);
			int puntaje=lanLap2.getpuntajeObt();
			if(escogido == null) {
				System.out.println("No quedan monsturos disponibles. No se puede escoger");
				System.out.println("Volviendo al menú principal");
				lanLap2.setJuado(false);
			}else {
				System.out.println("Se ha escogido"+escogido.getTipo());
				System.out.println(escogido.toString());
				calculolanzaLapidas(escogido,puntaje);
				lanLap2.setJuado(true);
			}
		
		
	}

	public static void calculolanzaLapidas(Monstrous escogido, int puntaje3) {//Furioso
		// TODO Auto-generated method stub
		String tipo=escogido.getTipo();
		boolean act=false;
		int puntaje=0;
		double pot=0;
		String opciones="";
		
		
		while(!opciones.equalsIgnoreCase("Si") ||!opciones.equalsIgnoreCase("No")) {
		if(escogido instanceof  Furioso) {
			System.out.println("Desea activar habilidad volador?");
			System.out.println("Si/No");
			try {
				opciones=s.nextLine();
			}catch(Exception e) {
				System.out.println("Error al ingresar De nuevo");
			}
			
				
			}
				
			
		}
		if(opciones.equalsIgnoreCase("Si")) {
			pot=escogido.potencialCarreraCementerio();
			cement.calcularPuntaje(pot, 1.5);
		}else {
			cement.calcularPuntaje(pot, 1.0);
		}
		
	}

	public static void cazaCalabaza(Jugador jugador2, MiniJuego cazaCalab2) {
		//Se procede a presentar las opciones de Caza Calabazas.
		//Primero Se tiene que escoger el monstruo
		int lugar=-1;
		int cantMonstruos=0;
		cantMonstruos=buscarTamañoMo();
		Monstrous escogido=null; 
		System.out.println("Monstruos disponibles: ");
		for (int i = 0; i < cantMonstruos; i++) {
			System.out.print(i+")");
			System.out.println(interf.escogerMonstruos(i));
		}
		//Muerde la mayor  cantidad de calabazas del huerto en 60 seg.
		while(lugar<=-1) {
			try {
				System.out.println("Escoja el Mounstruo para la caza de calabazas.");
				lugar=s.nextInt();
			}catch(Exception e) {
				System.out.println("Número no ingresable.");
				}
			}
			escogido=interf.obtenerMonstruo(lugar);
			int puntaje=cazaCalab2.getpuntajeObt();
			if(escogido == null) {
				System.out.println("No quedan monsturos disponibles. No se puede escoger");
				System.out.println("Volviendo al menú principal");
				cazaCalab2.setJuado(false);
			}else {
				System.out.println("Se ha escogido"+escogido.getTipo());
				System.out.println(escogido.toString());
				calculocazaCalabazas(escogido,puntaje);
				cazaCalab2.setJuado(true);
			}
			
		
	}
	//Preguntar si es que se tiene que entregar las habilidades que pueden usar aunque no sea efectivo
	public static void calculocazaCalabazas(Monstrous escogido, double puntaje2) {//Zombi, Vampiro, HombreLobo, son los que tienen la habilidad mordedor
		// Escogido el monstruo, se escoge la fórmula dependinedo del tipo de monstruo escogido.
		String tipo=escogido.getTipo();
		boolean act=false;
		int puntaje=0;
		double pot=0;
		String opciones="";
		
		
		while(!opciones.equalsIgnoreCase("Si") ||!opciones.equalsIgnoreCase("No")) {
		if(escogido instanceof  Mordedor) {
			System.out.println("Desea activar habilidad volador?");
			System.out.println("Si/No");
			try {
				opciones=s.nextLine();
			}catch(Exception e) {
				System.out.println("Error al ingresar De nuevo");
			}
			
				
			}
				
			
		}
		if(opciones.equalsIgnoreCase("Si")) {
			pot=escogido.potencialCarreraCementerio();
			cement.calcularPuntaje(pot, 1.5);
		}else {
			cement.calcularPuntaje(pot, 1.0);
		}
	}

	public static void carreraCementerio(Jugador jugador, MiniJuego carreraCementerio2) {
		// Una vez llamdo se muestran los monstruos
		int opces=0;
		int lugar=-1;
		int cantMonstruos=0;
		cantMonstruos=buscarTamañoMo();
		System.out.println(cantMonstruos);
		Monstrous escogido=null; 
		int puntaje1=carreraCementerio2.getpuntajeObt();
		System.out.println("Monstruos disponibles:");
		for (int i = 0; i < cantMonstruos; i++) {
			opces =opces +1;
			System.out.print(opces+")");
			System.out.println(interf.escogerMonstruos(i));
			
		}
		System.out.println("0)volver al menu");
		while(lugar<=-1) {
		try {
			System.out.println("Escoja el Mounstruo para la carrera en el cementerio:");
			
			lugar=s.nextInt();
		}catch(Exception e) {
			System.out.println("Número no ingresable.");
			}
		}
		if(lugar == 0) {
			return;
		}
		escogido=interf.obtenerMonstruo(lugar);
		
		
		if(escogido == null) {
			System.out.println("No quedan monsturos disponibles. No se puede escoger");
			System.out.println("Volviendo al menú principal");
			
		}else {
			System.out.println("Se ha escogido"+escogido.getTipo());
			System.out.println(escogido.toString());
			calculoCarreraCementerio(escogido,puntaje1);
			carreraCementerio2.setJuado(true);
		}
		
	}

	public static void calculoCarreraCementerio(Monstrous escogido, double puntaje1) {
		// Dependiendo el tipo de monstruo se escoge
		String tipo=escogido.getTipo();
		boolean act=false;
		int puntaje=0;
		double pot=0;
		String opciones="";
		
		
		while(!opciones.equalsIgnoreCase("Si") ||!opciones.equalsIgnoreCase("No")) {
		if(escogido instanceof  Volador) {
			System.out.println("Desea activar habilidad volador?");
			System.out.println("Si/No");
			try {
				opciones=s.nextLine();
			}catch(Exception e) {
				System.out.println("Error al ingresar De nuevo");
			}
			
				
			}
				
			
		}
		if(opciones.equalsIgnoreCase("Si")) {
			pot=escogido.potencialCarreraCementerio();
			cement.calcularPuntaje(pot, 1.5);
		}else {
			cement.calcularPuntaje(pot, 1.0);
		}
		
	}

	
	public static int buscarTamañoMo() {
		// Buscar el tamaño de la lista
		return interf.obtTamañoMons();
	}

	public static void leerArchivoMonstruos(File arch) throws IOException {
		
		if(interf.existeRecorrido(arch)) {
			
			Scanner scanner=null;
			
			try {
				scanner=new Scanner(arch);
			}catch(Exception e) {
				
				System.out.println("Error al leer el archivo");
			}
			while(scanner.hasNextLine()){
				String linea=scanner.nextLine();
				crearMonstruos(linea);
				}
		}else {
			System.out.println("Termino carga");	
			}
			
	}

	public static void menu() {
		// Se empieza en menu de usuario luego de leer los archivos y que exista el archivo monstruo.txt
		String nombreIngresado="";
		System.out.println("=========================================\r\n"
				+ "             SPOOKY SEASON\r\n"
				+ "=========================================");
		
		System.out.println();
		try {
		boolean sigue=false;
		System.out.print("Ingrese su nombre de usuario:");
		nombreIngresado=s.nextLine().trim();   
		while(nombreIngresado.isBlank()) {
			System.out.println("No se pueden ingresar datos vacios ni Datos invalidos.\r\n"
					+ " Ingrese un valor válido");
			nombreIngresado=s.nextLine().trim();
			
			}
		while(!sigue) {
			sigue=corroborarEspacioS(nombreIngresado,sigue);
			if(!sigue) {
				System.out.println("Ingrese nuevo nombre");
				nombreIngresado=s.nextLine().trim();
			}
			
			}
		
		
		}catch(NumberFormatException e) {
			System.out.println("Formato no válido");
		}
		
		nombreisExiste(nombreIngresado);
	}

	public static void nombreisExiste(String nombreIngresado) {
		// Comparar este nombre, con los ya ingresados
		boolean esta=interf.buscarNombre(nombreIngresado);
		if(esta ==true) {
			System.out.println("El jugador se llama: "+nombreIngresado);
			jugador=new Jugador(nombreIngresado,0);
			interf.buscarPuntaje(jugador);
			
		}else {
			System.out.println( "El jugador no había estado ingresado. Se guarda en el registro");
			jugador=new Jugador(nombreIngresado,0);
		}
		
	}

	public static boolean corroborarEspacioS(String nombreIngresado, boolean sigue) {
		// Una vez que sabemos que el nombre no está en blanco,
		//Se corrobora que no hay espacios entre ellos:
		boolean linea;
		linea = interf.corroborarEspacioS(nombreIngresado);
		System.out.println();
		
		if(linea) {
			sigue =true;
			System.out.println("Se termino de comprobar, correcto");
			return sigue;
		}
		
		return sigue;
		
	}     

	public static void leerArchivosRegistro(File archivo ) throws IOException {
		if(interf.existeRecorrido(archivo)) {
			
			Scanner scanner=null;
			
			try {
				scanner=new Scanner(archivo);
			}catch(Exception e) {
				
				System.out.println("Error al leer el archivo");
			}
			while(scanner.hasNextLine()){
				String linea=scanner.nextLine();
				crearRegistro(linea);
					}
			System.out.println("Lord");
		}else {
			System.out.println("Archivo no existe, se creará al guardar las nuevas puntaciones.");
			archivo.createNewFile();//Se crea el archivo si no existe
			//FileWriter write =new FileWriter("Registros.txt");, guardar para sobreescribir
		}
	}

	public static void crearMonstruos(String Linea) {
		
		System.out.println(interf.leerMonstruo(Linea));
	}
	

	public static void crearRegistro(String linea) {
		System.out.println(interf.leerRegistro(linea));
		
	
	}
	public static String completado(MiniJuego carreraCementerio2) {
		// TODO Auto-generated method stub
		if(carreraCementerio2.isJuado()== true) {
			int puntaje=buscarpuntaje(carreraCementerio2);
			return "[JUGADO-"+puntaje+"]";
		}
		return "";
	}

	public static int buscarpuntaje(MiniJuego carreraCementerio2) {
		// TODO Auto-generated method stub
		return carreraCementerio2.getpuntajeObt();
	}

	
}

