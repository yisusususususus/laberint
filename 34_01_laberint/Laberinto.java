/*codi de la primera simulacio del exercici del laberint*/

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;

public class Laberinto{
	public static final char CORNER_UL = '┌';
	public static final char CORNER_DL = '└';
	public static final char CORNER_UR = '┐';
	public static final char CORNER_DR = '┘';
	public static final char LIMIT_V = '│';
	public static final char LIMIT_H = '─';
	public static final char ARROW_UP = '↑';
	public static final char ARROW_DOWN = '↓';
	public static final char ARROW_LEFT = '←';
	public static final char ARROW_RIGHT = '→';
	public static final char WALL = '■';
	public static final char EMPTY = '·';
	public char avatar = '→';
	private char[][] laberinto;
	int filaAvatar;
	int columnaAvatar;
    	
    	public static void main (String[] args) throws IOException{
    		String archivoRecord = "record.txt";
    		System.out.println("Joc del laberint");
    		System.out.println("================");
    		System.out.println("");
    		System.out.println("H: mostra ajuda");
    		System.out.println("\nLaberint: laberint01");
    		System.out.println("Rècord actual: " + record(archivoRecord));
    		
    		int intentos = 1;
    		String nombreArchivo = args[0];
		Laberinto laberinto = new Laberinto(nombreArchivo);
		char[][] laberintito = laberintazo(nombreArchivo);
		char[][] primerLaberintito = laberintito;
    		
    		while (true){
	    		int vez = 1;
	    		System.out.println("");
	    		System.out.println("Intents actuals: "+intentos);
	    		System.out.println("");
	    		laberinto.mostrarLaberinto();
	    		mostrarLaberinto2(primerLaberintito,laberintito,vez);
	    		System.out.println("");
	    		char entrada = Entrada.readLine().charAt(0);
	    		
	    		if (entrada=='h' || entrada=='H'){
	    			mostraAjuda();
	    		}else if (entrada=='q' || entrada=='Q'){
	    			System.out.println("Adéu CAGUETA!");
	    			break;
	    		}else if (entrada=='F' || entrada=='f'){
	    			if (laberinto.avatar == '→'){
					
					laberinto.columnaAvatar++;
				} 
				else if (laberinto.avatar == '↓'){
					
					laberinto.filaAvatar++;
				}
				else if (laberinto.avatar == '←'){
					
					laberinto.columnaAvatar--;
				}
				else if (laberinto.avatar == '↑'){
					
					laberinto.filaAvatar--;
				}
	    		}else if (entrada=='R' || entrada=='r'){
	    			
	    			if (laberinto.avatar == '→'){
					laberinto.avatar = '↓';
					laberinto.filaAvatar++;
				} 
				else if (laberinto.avatar == '↓'){
					laberinto.avatar = '←';
					laberinto.columnaAvatar--;
				}
				else if (laberinto.avatar == '←'){
					laberinto.avatar = '↑';
					laberinto.filaAvatar--;
				}
				else if (laberinto.avatar == '↑'){
					laberinto.avatar = '→';
					laberinto.columnaAvatar++;
				}
				
				
				
			}
	    		else if (entrada=='L' || entrada=='l'){
	    			if (laberinto.avatar == '→'){
					laberinto.avatar = '↑';
					laberinto.filaAvatar--;
				} 
				else if (laberinto.avatar == '↓'){
					laberinto.avatar = '→';
					laberinto.columnaAvatar++;
				}
				else if (laberinto.avatar == '←'){
					laberinto.avatar = '↓';
					laberinto.filaAvatar++;
				}
				else if (laberinto.avatar == '↑'){
					laberinto.avatar = '←';
					laberinto.columnaAvatar--;
				}
	    		}
	    		if (laberintito[laberinto.filaAvatar][laberinto.columnaAvatar]=='X'){
				System.out.println("XOC!");
				laberinto.avatar = '→';
				laberinto.filaAvatar=3;
				laberinto.columnaAvatar=0;
				intentos++;
				vez=1;
			}else if (laberintito[laberinto.filaAvatar][laberinto.columnaAvatar]=='G'){
				System.out.println("Como te llamas?");
				String nombre = Entrada.readLine();
				nuevoRecord(archivoRecord, nombre,intentos);
				System.out.println("FELICIDADES!");
	    		}
	    	}
    	
    	}
    	public Laberinto(String archivoLaberinto) throws IOException {
    		cargarLaberinto(archivoLaberinto);
    		iniciarAvatar();
  	}   	
    	public static void mostraAjuda(){
	    	System.out.println("Les opcions disponibles són:");
		System.out.println("H: Mostra aquest text d'ajuda");
		System.out.println("L: gira a l'esquerra");
		System.out.println("R: gira a la dreta");
		System.out.println("F: mou una passa endavant");
		System.out.println("nF: mou n passes endavant");
		System.out.println("Q: Sortir");
	}
	
	public static char[][] laberintazo(String archivo) throws IOException {
    		BufferedReader br = new BufferedReader(new FileReader(archivo));
	    	String linea = br.readLine();
	    	if (linea == null) {
			return null;
	    	}
	    	
		int filas = Character.getNumericValue(linea.charAt(0));
		int columnas = Character.getNumericValue(linea.charAt(2));

		char[][] laberinto = new char[filas][columnas];

		String lineaLaberinto;
		int fila = 0;
    		while ((lineaLaberinto = br.readLine()) != null) {
        		for (int c = 0; c < columnas; c++) {
            			laberinto[fila][c] = lineaLaberinto.charAt(c);
        		}
        		fila++;
    		}

    		br.close(); 
    		return laberinto;
	}
  	
  	

	public void mostrarLaberinto() {
		for (int i = 0; i < laberinto.length; i++) {
			for (int j = 0; j < laberinto[0].length; j++) {
				if (i == 0 && j == 0) {
					System.out.print("┌");
				} else if (i == 0 && j == laberinto[0].length - 1) {
					System.out.print("┐");
				} else if (i == laberinto.length - 1 && j == 0) {
					System.out.print("└");
				} else if (i == laberinto.length - 1 && j == laberinto[0].length - 1) {
					System.out.print("┘");
				}else if (i==0 && j!=0 && j!=laberinto.length ){
					System.out.print("─");
				}else if (i==laberinto.length - 1 && j!=0 && j!=laberinto.length ){
					System.out.print("─");
				}else if (i == filaAvatar && j == columnaAvatar) {
					System.out.print(avatar);
				}else if(j==0 && i!=0 && i!=laberinto.length){
					System.out.print("│");
				}else if (i == filaAvatar && (j == laberinto.length || j == laberinto.length -1)) {
					System.out.print(" ");
				}else if(j==laberinto.length && i!=0 && i!=laberinto.length){
					System.out.print("│");
				}else {
					System.out.print("·");
				}
			} 
			System.out.println();
		}
			
	}
	
	public static void mostrarLaberinto2(char[][] lab,char[][] labe, int vez){
		if (vez>1){
			for (int i = 0 ; i < lab.length ; i++){
				for (int j = 0 ; j < lab[0].length ; j++){
			    		if (lab[i][j]=='X' && (i==0 || j==0 || i== lab.length-1 ||j==lab[0].length-1)){
						System.out.print('M');
			    		}
			    		else if ((lab[i][j]=='X' || lab[i][j]=='.' )&& (i!=0 || j!=0)){
						System.out.print('·');
			    		}
			    		else if (lab[i][j]=='E'){
						System.out.print('A');
			    		}
			    		else if (lab[i][j]=='G'){
						System.out.print(' ');
			    		}
			    		else if (lab[i][j]=='O'){
			    			System.out.print('K');			    		
			    		}
		    		}
		    		System.out.println();
			}
		}else{
		for (int i = 0 ; i < lab.length ; i++){
				for (int j = 0 ; j < lab[0].length ; j++){
			    		if (lab[i][j]=='X' && (i==0 || j==0 || i== lab.length-1 ||j==lab[0].length-1)){
						System.out.print('M');
			    		}
			    		else if ((lab[i][j]=='X' || lab[i][j]=='.' )&& (i!=0 || j!=0)){
						System.out.print('·');
			    		}
			    		else if (lab[i][j]=='E'){
						System.out.print('A');
			    		}
			    		else if (lab[i][j]=='G'){
						System.out.print(' ');
			    		}
			    		else if (lab[i][j]=='O'){
			    			System.out.print('K');			    		
			    		}
		    		}
		    		System.out.println();
			}
	}
	}
	
	private void cargarLaberinto(String archivoLaberinto) throws IOException {
		BufferedReader br = new BufferedReader(new FileReader(archivoLaberinto));
		String linea = br.readLine();
		String[] cosa = linea.split("x");
		int filas = Integer.parseInt(cosa[0]);
		int columnas = Integer.parseInt(cosa[1]);

		laberinto = new char[filas][columnas];

		for (int i = 0; i < filas; i++) {
			linea = br.readLine();
			for (int j = 0; j < columnas; j++) {
				laberinto[i][j] = linea.charAt(j);
			}
		}
		br.close();
	}

	private void iniciarAvatar() {
		for (int i = 0; i < laberinto.length; i++) {
			for (int j = 0; j < laberinto[0].length; j++) {
				if (laberinto[i][j] == 'E') {
					filaAvatar = i;
					columnaAvatar = j;
				return;
				}
			}
		}		
	}
	
    	
	
	public static String record(String archivin) throws IOException {
    		BufferedReader br = new BufferedReader(new FileReader(archivin));

    		String linea = br.readLine();
    		br.close();

    		if (linea == null) {
        		return "Encara no resolt";
    		}

    		String[] valores = linea.split(",");
    		if (valores.length < 2) {
        		throw new IOException("Formato de archivo de record incorrecto");
    		}

    		String recordNombre = valores[0];
    		int recordInt = Integer.parseInt(valores[1]);
    		String frase = (recordNombre + " en " + recordInt + " intents");
	 	return frase;
	}
	
	public static void nuevoRecord(String archi,String nombre, int intentos) throws IOException {
		BufferedWriter bw = new BufferedWriter(new FileWriter(archi));
		bw.write(nombre + "," + intentos);
		bw.close();
	}
	
	
}	                    
