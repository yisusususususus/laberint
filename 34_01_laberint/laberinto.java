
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
	public int filaAvatar;
	public int columnaAvatar;
	public int pFilaAvatar;
	public int pColumnaAvatar;
	public char getAv(){
		return avatar;
	}
	public void setAv(char avatar){
		this.avatar=avatar;
	}
	public void setC(int c){
		columnaAvatar=c;
	}
    	public void setF(int f){
		filaAvatar=f;
	}
	public void primF(int f){
		pFilaAvatar=f;
	}
	public void primC(int c){
		pColumnaAvatar=c;
	}
    	public static void main (String[] args) throws IOException{
    		String archivoRecord = "record.txt";
    		System.out.println("Joc del laberint");
    		System.out.println("================");
    		System.out.println("");
    		System.out.println("H: mostra ajuda");
    		System.out.println("\nLaberint: " + args[0]);
    		System.out.println("Rècord actual: " + record(archivoRecord));
    		
    		int intentos = 1;
    		String nombreArchivo = args[0];
		Laberinto laberinto = new Laberinto(nombreArchivo);
		char[][] laberintito = laberintazo(nombreArchivo);
		char[][] primerLaberintito = laberintazo(nombreArchivo);
    		int vez = 1;
    		boolean seguir = true;
    		while (seguir){	    		
	    		System.out.println("");
	    		System.out.println("Intents actuals: "+intentos);
	    		System.out.println("");
	    		mostrarLaberinto2(primerLaberintito,laberintito,vez,laberinto);
	    		System.out.println("");
	    		
	    		String entradita = Entrada.readLine();
	    		
	    		if (entradita.length()==1 && entradaGuay(entradita)){
	    		
	    		char entrada = entradita.charAt(0);	    		
	    		if (entrada=='h' || entrada=='H'){
	    			mostraAjuda();
	    		}else if (entrada=='q' || entrada=='Q'){
	    			System.out.println("Adéu CAGUETA!");
	    			break;
	    		}
	    		else if (entrada=='F' || entrada=='f'){
	    			if (laberinto.getAv() == '→'){					
					laberinto.columnaAvatar++;
					if (laberintito[laberinto.filaAvatar][laberinto.columnaAvatar]!='X' && laberintito[laberinto.filaAvatar][laberinto.columnaAvatar]!='O'&&laberintito[laberinto.filaAvatar][laberinto.columnaAvatar]!='G'){
						laberintito[laberinto.filaAvatar][laberinto.columnaAvatar]='E';
					}else if (laberintito[laberinto.filaAvatar][laberinto.columnaAvatar]=='X'){
						
						primerLaberintito[laberinto.filaAvatar][laberinto.columnaAvatar]='O';
					}
				} 
				else if (laberinto.getAv() == '↓'){					
					laberinto.filaAvatar++;
					if (laberintito[laberinto.filaAvatar][laberinto.columnaAvatar]!='X'&&laberintito[laberinto.filaAvatar][laberinto.columnaAvatar]!='O'&&laberintito[laberinto.filaAvatar][laberinto.columnaAvatar]!='G'){
						laberintito[laberinto.filaAvatar][laberinto.columnaAvatar]='E';
					}else if (laberintito[laberinto.filaAvatar][laberinto.columnaAvatar]=='X'){
						
						primerLaberintito[laberinto.filaAvatar][laberinto.columnaAvatar]='O';
					}
				}
				else if (laberinto.getAv() == '←'){
					
					laberinto.columnaAvatar--;
					if (laberintito[laberinto.filaAvatar][laberinto.columnaAvatar]!='X' && laberintito[laberinto.filaAvatar][laberinto.columnaAvatar]!='O'&&laberintito[laberinto.filaAvatar][laberinto.columnaAvatar]!='G'){
						laberintito[laberinto.filaAvatar][laberinto.columnaAvatar]='E';
					}else if (laberintito[laberinto.filaAvatar][laberinto.columnaAvatar]=='X'){
						
						primerLaberintito[laberinto.filaAvatar][laberinto.columnaAvatar]='O';
					}
				}
				else if (laberinto.getAv() == '↑'){
					
					laberinto.filaAvatar--;
					if (laberintito[laberinto.filaAvatar][laberinto.columnaAvatar]!='X' && laberintito[laberinto.filaAvatar][laberinto.columnaAvatar]!='O' && laberintito[laberinto.filaAvatar][laberinto.columnaAvatar]!='G'){
						laberintito[laberinto.filaAvatar][laberinto.columnaAvatar]='E';
					}else if (laberintito[laberinto.filaAvatar][laberinto.columnaAvatar]=='X'){
						
						primerLaberintito[laberinto.filaAvatar][laberinto.columnaAvatar]='O';
					}
				}
	    		}else if (entrada=='R' || entrada=='r'){
	    			
	    			if (laberinto.getAv() == '→'){
					laberinto.setAv('↓');
					laberinto.filaAvatar++;
					if (laberintito[laberinto.filaAvatar][laberinto.columnaAvatar]!='X' && laberintito[laberinto.filaAvatar][laberinto.columnaAvatar]!='O' && laberintito[laberinto.filaAvatar][laberinto.columnaAvatar]!='G'){
						laberintito[laberinto.filaAvatar][laberinto.columnaAvatar]='E';
					}else if (laberintito[laberinto.filaAvatar][laberinto.columnaAvatar]=='X'){
						
						primerLaberintito[laberinto.filaAvatar][laberinto.columnaAvatar]='O';
					}
				} 
				else if (laberinto.getAv() == '↓'){
					laberinto.setAv('←');
					laberinto.columnaAvatar--;
					if (laberintito[laberinto.filaAvatar][laberinto.columnaAvatar]!='X' && laberintito[laberinto.filaAvatar][laberinto.columnaAvatar]!='O' && laberintito[laberinto.filaAvatar][laberinto.columnaAvatar]!='G'){
						laberintito[laberinto.filaAvatar][laberinto.columnaAvatar]='E';
					}else if (laberintito[laberinto.filaAvatar][laberinto.columnaAvatar]=='X'){
						
						primerLaberintito[laberinto.filaAvatar][laberinto.columnaAvatar]='O';
					}
				}
				else if (laberinto.getAv() == '←'){
					laberinto.setAv('↑');
					laberinto.filaAvatar--;
					if (laberintito[laberinto.filaAvatar][laberinto.columnaAvatar]!='X' && laberintito[laberinto.filaAvatar][laberinto.columnaAvatar]!='O' && laberintito[laberinto.filaAvatar][laberinto.columnaAvatar]!='G'){
						laberintito[laberinto.filaAvatar][laberinto.columnaAvatar]='E';
					}else if (laberintito[laberinto.filaAvatar][laberinto.columnaAvatar]=='X'){
						
						primerLaberintito[laberinto.filaAvatar][laberinto.columnaAvatar]='O';
					}
				}
				else if (laberinto.getAv() == '↑'){
					laberinto.setAv('→');
					laberinto.columnaAvatar++;
					if (laberintito[laberinto.filaAvatar][laberinto.columnaAvatar]!='X' && laberintito[laberinto.filaAvatar][laberinto.columnaAvatar]!='O'&& laberintito[laberinto.filaAvatar][laberinto.columnaAvatar]!='G'){
						laberintito[laberinto.filaAvatar][laberinto.columnaAvatar]='E';
					}else if (laberintito[laberinto.filaAvatar][laberinto.columnaAvatar]=='X'){
						
						primerLaberintito[laberinto.filaAvatar][laberinto.columnaAvatar]='O';
					}
				}
				
				
				
			}
	    		else if (entrada=='L' || entrada=='l'){
	    			if (laberinto.getAv() == '→'){
					laberinto.setAv('↑');
					laberinto.filaAvatar--;
					if (laberintito[laberinto.filaAvatar][laberinto.columnaAvatar]!='X' && laberintito[laberinto.filaAvatar][laberinto.columnaAvatar]!='O' && laberintito[laberinto.filaAvatar][laberinto.columnaAvatar]!='G'){
						laberintito[laberinto.filaAvatar][laberinto.columnaAvatar]='E';
					}else if (laberintito[laberinto.filaAvatar][laberinto.columnaAvatar]=='X'){
						
						primerLaberintito[laberinto.filaAvatar][laberinto.columnaAvatar]='O';
					}
				} 
				else if (laberinto.getAv() == '↓'){
					laberinto.setAv('→');
					laberinto.columnaAvatar++;
					if (laberintito[laberinto.filaAvatar][laberinto.columnaAvatar]!='X' && laberintito[laberinto.filaAvatar][laberinto.columnaAvatar]!='O' && laberintito[laberinto.filaAvatar][laberinto.columnaAvatar]!='G'){
						laberintito[laberinto.filaAvatar][laberinto.columnaAvatar]='E';
					}else if (laberintito[laberinto.filaAvatar][laberinto.columnaAvatar]=='X'){
						
						primerLaberintito[laberinto.filaAvatar][laberinto.columnaAvatar]='O';
					}
				}
				else if (laberinto.getAv() == '←'){
					laberinto.setAv('↓');
					laberinto.filaAvatar++;
					if (laberintito[laberinto.filaAvatar][laberinto.columnaAvatar]!='X' && laberintito[laberinto.filaAvatar][laberinto.columnaAvatar]!='O' && laberintito[laberinto.filaAvatar][laberinto.columnaAvatar]!='G'){
						laberintito[laberinto.filaAvatar][laberinto.columnaAvatar]='E';
					}else if (laberintito[laberinto.filaAvatar][laberinto.columnaAvatar]=='X'){
						
						primerLaberintito[laberinto.filaAvatar][laberinto.columnaAvatar]='O';
					}
				}
				else if (laberinto.getAv() == '↑'){
					laberinto.setAv('←');
					laberinto.columnaAvatar--;
					if (laberintito[laberinto.filaAvatar][laberinto.columnaAvatar]!='X' && laberintito[laberinto.filaAvatar][laberinto.columnaAvatar]!='O' && laberintito[laberinto.filaAvatar][laberinto.columnaAvatar]!='G'){
						laberintito[laberinto.filaAvatar][laberinto.columnaAvatar]='E';
					}else if (laberintito[laberinto.filaAvatar][laberinto.columnaAvatar]=='X'){
						
						primerLaberintito[laberinto.filaAvatar][laberinto.columnaAvatar]='O';
					}
				}
	    		}
	    		if (laberintito[laberinto.filaAvatar][laberinto.columnaAvatar]=='X' || laberintito[laberinto.filaAvatar][laberinto.columnaAvatar]=='O'){
				laberintito = laberintazo(nombreArchivo);
				System.out.println("XOC!");
				laberinto.avatar = '→';
				intentos++;
				vez=0;
			}else if (laberintito[laberinto.filaAvatar][laberinto.columnaAvatar]=='G'){
				System.out.println("HAS LLEGADO! \nComo te llamas?");
				String nombre = Entrada.readLine();
				System.out.println(superar(archivoRecord,intentos));
				if (superado(archivoRecord,intentos)){
					nuevoRecord(archivoRecord,nombre,intentos);
				}
				seguir=false;
	    		}
	    		vez++;
	    	}
	    	else if(entradita.length()>1 && entradaGuay(entradita) && entradita.length()<8){
	    		char entrada;
	    		for (int i = 0; i < entradita.length() ; i++){
	    			entrada = entradita.charAt(i);
	    			if (Character.toUpperCase(entrada) == 'F' || Character.toUpperCase(entrada) == 'L' || Character.toUpperCase(entrada) == 'R' ){
	    				if (entrada=='F' || entrada=='f'){
			    			if (laberinto.getAv() == '→'){					
							laberinto.columnaAvatar++;
							if (laberintito[laberinto.filaAvatar][laberinto.columnaAvatar]!='X' && laberintito[laberinto.filaAvatar][laberinto.columnaAvatar]!='O'&&laberintito[laberinto.filaAvatar][laberinto.columnaAvatar]!='G'){
								laberintito[laberinto.filaAvatar][laberinto.columnaAvatar]='E';
							}else if (laberintito[laberinto.filaAvatar][laberinto.columnaAvatar]=='X'){
								
								primerLaberintito[laberinto.filaAvatar][laberinto.columnaAvatar]='O';
							}
						} 
						else if (laberinto.getAv() == '↓'){					
							laberinto.filaAvatar++;
							if (laberintito[laberinto.filaAvatar][laberinto.columnaAvatar]!='X'&&laberintito[laberinto.filaAvatar][laberinto.columnaAvatar]!='O'&&laberintito[laberinto.filaAvatar][laberinto.columnaAvatar]!='G'){
								laberintito[laberinto.filaAvatar][laberinto.columnaAvatar]='E';
							}else if (laberintito[laberinto.filaAvatar][laberinto.columnaAvatar]=='X'){
								
								primerLaberintito[laberinto.filaAvatar][laberinto.columnaAvatar]='O';
							}
						}
						else if (laberinto.getAv() == '←'){
							
							laberinto.columnaAvatar--;
							if (laberintito[laberinto.filaAvatar][laberinto.columnaAvatar]!='X' && laberintito[laberinto.filaAvatar][laberinto.columnaAvatar]!='O'&&laberintito[laberinto.filaAvatar][laberinto.columnaAvatar]!='G'){
								laberintito[laberinto.filaAvatar][laberinto.columnaAvatar]='E';
							}else if (laberintito[laberinto.filaAvatar][laberinto.columnaAvatar]=='X'){
								
								primerLaberintito[laberinto.filaAvatar][laberinto.columnaAvatar]='O';
							}
						}
						else if (laberinto.getAv() == '↑'){
							
							laberinto.filaAvatar--;
							if (laberintito[laberinto.filaAvatar][laberinto.columnaAvatar]!='X' && laberintito[laberinto.filaAvatar][laberinto.columnaAvatar]!='O' && laberintito[laberinto.filaAvatar][laberinto.columnaAvatar]!='G'){
								laberintito[laberinto.filaAvatar][laberinto.columnaAvatar]='E';
							}else if (laberintito[laberinto.filaAvatar][laberinto.columnaAvatar]=='X'){
								
								primerLaberintito[laberinto.filaAvatar][laberinto.columnaAvatar]='O';
							}
						}
		    		}else if (entrada=='R' || entrada=='r'){			    			
			    			if (laberinto.getAv() == '→'){
							laberinto.setAv('↓');
							laberinto.filaAvatar++;
							if (laberintito[laberinto.filaAvatar][laberinto.columnaAvatar]!='X' && laberintito[laberinto.filaAvatar][laberinto.columnaAvatar]!='O' && laberintito[laberinto.filaAvatar][laberinto.columnaAvatar]!='G'){
								laberintito[laberinto.filaAvatar][laberinto.columnaAvatar]='E';
							}else if (laberintito[laberinto.filaAvatar][laberinto.columnaAvatar]=='X'){
								
								primerLaberintito[laberinto.filaAvatar][laberinto.columnaAvatar]='O';
							}
						} 
						else if (laberinto.getAv() == '↓'){
							laberinto.setAv('←');
							laberinto.columnaAvatar--;
							if (laberintito[laberinto.filaAvatar][laberinto.columnaAvatar]!='X' && laberintito[laberinto.filaAvatar][laberinto.columnaAvatar]!='O' && laberintito[laberinto.filaAvatar][laberinto.columnaAvatar]!='G'){
								laberintito[laberinto.filaAvatar][laberinto.columnaAvatar]='E';
							}else if (laberintito[laberinto.filaAvatar][laberinto.columnaAvatar]=='X'){
								
								primerLaberintito[laberinto.filaAvatar][laberinto.columnaAvatar]='O';
							}
						}
						else if (laberinto.getAv() == '←'){
							laberinto.setAv('↑');
							laberinto.filaAvatar--;
							if (laberintito[laberinto.filaAvatar][laberinto.columnaAvatar]!='X' && laberintito[laberinto.filaAvatar][laberinto.columnaAvatar]!='O' && laberintito[laberinto.filaAvatar][laberinto.columnaAvatar]!='G'){
								laberintito[laberinto.filaAvatar][laberinto.columnaAvatar]='E';
							}else if (laberintito[laberinto.filaAvatar][laberinto.columnaAvatar]=='X'){
								
								primerLaberintito[laberinto.filaAvatar][laberinto.columnaAvatar]='O';
							}
						}
						else if (laberinto.getAv() == '↑'){
							laberinto.setAv('→');
							laberinto.columnaAvatar++;
							if (laberintito[laberinto.filaAvatar][laberinto.columnaAvatar]!='X' && laberintito[laberinto.filaAvatar][laberinto.columnaAvatar]!='O'&& laberintito[laberinto.filaAvatar][laberinto.columnaAvatar]!='G'){
								laberintito[laberinto.filaAvatar][laberinto.columnaAvatar]='E';
							}else if (laberintito[laberinto.filaAvatar][laberinto.columnaAvatar]=='X'){
								
								primerLaberintito[laberinto.filaAvatar][laberinto.columnaAvatar]='O';
							}
						}	
					}
		    		else if (entrada=='L' || entrada=='l'){
			    			if (laberinto.getAv() == '→'){
							laberinto.setAv('↑');
							laberinto.filaAvatar--;
							if (laberintito[laberinto.filaAvatar][laberinto.columnaAvatar]!='X' && laberintito[laberinto.filaAvatar][laberinto.columnaAvatar]!='O' && laberintito[laberinto.filaAvatar][laberinto.columnaAvatar]!='G'){
								laberintito[laberinto.filaAvatar][laberinto.columnaAvatar]='E';
							}else if (laberintito[laberinto.filaAvatar][laberinto.columnaAvatar]=='X'){
								
								primerLaberintito[laberinto.filaAvatar][laberinto.columnaAvatar]='O';
							}
						} 
						else if (laberinto.getAv() == '↓'){
							laberinto.setAv('→');
							laberinto.columnaAvatar++;
							if (laberintito[laberinto.filaAvatar][laberinto.columnaAvatar]!='X' && laberintito[laberinto.filaAvatar][laberinto.columnaAvatar]!='O' && laberintito[laberinto.filaAvatar][laberinto.columnaAvatar]!='G'){
								laberintito[laberinto.filaAvatar][laberinto.columnaAvatar]='E';
							}else if (laberintito[laberinto.filaAvatar][laberinto.columnaAvatar]=='X'){
								
								primerLaberintito[laberinto.filaAvatar][laberinto.columnaAvatar]='O';
							}
						}
						else if (laberinto.getAv() == '←'){
							laberinto.setAv('↓');
							laberinto.filaAvatar++;
							if (laberintito[laberinto.filaAvatar][laberinto.columnaAvatar]!='X' && laberintito[laberinto.filaAvatar][laberinto.columnaAvatar]!='O' && laberintito[laberinto.filaAvatar][laberinto.columnaAvatar]!='G'){
								laberintito[laberinto.filaAvatar][laberinto.columnaAvatar]='E';
							}else if (laberintito[laberinto.filaAvatar][laberinto.columnaAvatar]=='X'){
								
								primerLaberintito[laberinto.filaAvatar][laberinto.columnaAvatar]='O';
							}
						}
						else if (laberinto.getAv() == '↑'){
							laberinto.setAv('←');
							laberinto.columnaAvatar--;
							if (laberintito[laberinto.filaAvatar][laberinto.columnaAvatar]!='X' && laberintito[laberinto.filaAvatar][laberinto.columnaAvatar]!='O' && laberintito[laberinto.filaAvatar][laberinto.columnaAvatar]!='G'){
								laberintito[laberinto.filaAvatar][laberinto.columnaAvatar]='E';
							}else if (laberintito[laberinto.filaAvatar][laberinto.columnaAvatar]=='X'){
								
								primerLaberintito[laberinto.filaAvatar][laberinto.columnaAvatar]='O';
							}
						}
							
			    		}
		    			if (laberintito[laberinto.filaAvatar][laberinto.columnaAvatar]=='X' || laberintito[laberinto.filaAvatar][laberinto.columnaAvatar]=='O'){
						laberintito = laberintazo(nombreArchivo);
						System.out.println("XOC!");
						laberinto.avatar = '→';
						intentos++;
						vez=1;
						break;
					}else if (laberintito[laberinto.filaAvatar][laberinto.columnaAvatar]=='G'){
						System.out.println("HAS LLEGADO! \nComo te llamas?");
						String nombre = Entrada.readLine();
						System.out.println(superar(archivoRecord,intentos));
						if (superado(archivoRecord,intentos)){
							nuevoRecord(archivoRecord,nombre,intentos);
						}
						seguir=false;
			    		}
			    	vez++;
	    		
	    		
	    	}else if (Character.isDigit(entrada)){
	    		int n1 = Character.getNumericValue(entrada);
	    		if(n1>0){
	    			for (int k = 0; k < n1 ; k++){
	    				if(entradita.charAt(i+1)=='f'||entradita.charAt(i+1)=='F'){
					if (laberinto.getAv() == '→'){					
						laberinto.columnaAvatar++;
						if (laberintito[laberinto.filaAvatar][laberinto.columnaAvatar]!='X' && laberintito[laberinto.filaAvatar][laberinto.columnaAvatar]!='O' && laberintito[laberinto.filaAvatar][laberinto.columnaAvatar]!='G'){
							laberintito[laberinto.filaAvatar][laberinto.columnaAvatar]='E';
						}else if (laberintito[laberinto.filaAvatar][laberinto.columnaAvatar]=='X'){
							
							primerLaberintito[laberinto.filaAvatar][laberinto.columnaAvatar]='O';
						}
					} 
					else if (laberinto.getAv() == '↓'){					
						laberinto.filaAvatar++;
						if (laberintito[laberinto.filaAvatar][laberinto.columnaAvatar]!='X' && laberintito[laberinto.filaAvatar][laberinto.columnaAvatar]!='O' && laberintito[laberinto.filaAvatar][laberinto.columnaAvatar]!='G'){
							laberintito[laberinto.filaAvatar][laberinto.columnaAvatar]='E';
						}else if (laberintito[laberinto.filaAvatar][laberinto.columnaAvatar]=='X'){
							
							primerLaberintito[laberinto.filaAvatar][laberinto.columnaAvatar]='O';
						}
					}
					else if (laberinto.getAv() == '←'){
						
						laberinto.columnaAvatar--;
						if (laberintito[laberinto.filaAvatar][laberinto.columnaAvatar]!='X' && laberintito[laberinto.filaAvatar][laberinto.columnaAvatar]!='O' && laberintito[laberinto.filaAvatar][laberinto.columnaAvatar]!='G'){
							laberintito[laberinto.filaAvatar][laberinto.columnaAvatar]='E';
						}else if (laberintito[laberinto.filaAvatar][laberinto.columnaAvatar]=='X'){
							
							primerLaberintito[laberinto.filaAvatar][laberinto.columnaAvatar]='O';
						}
					}
		    			}else if (entradita.charAt(i+1)=='r'||entradita.charAt(i+1)=='R'){			    			
			    			if (laberinto.getAv() == '→'){
							laberinto.setAv('↓');
							laberinto.filaAvatar++;
							if (laberintito[laberinto.filaAvatar][laberinto.columnaAvatar]!='X' && laberintito[laberinto.filaAvatar][laberinto.columnaAvatar]!='O' && laberintito[laberinto.filaAvatar][laberinto.columnaAvatar]!='G'){
								laberintito[laberinto.filaAvatar][laberinto.columnaAvatar]='E';
							}else if (laberintito[laberinto.filaAvatar][laberinto.columnaAvatar]=='X'){
								
								primerLaberintito[laberinto.filaAvatar][laberinto.columnaAvatar]='O';
							}
						} 
						else if (laberinto.getAv() == '↓'){
							laberinto.setAv('←');
							laberinto.columnaAvatar--;
							if (laberintito[laberinto.filaAvatar][laberinto.columnaAvatar]!='X' && laberintito[laberinto.filaAvatar][laberinto.columnaAvatar]!='O' && laberintito[laberinto.filaAvatar][laberinto.columnaAvatar]!='G'){
								laberintito[laberinto.filaAvatar][laberinto.columnaAvatar]='E';
							}else if (laberintito[laberinto.filaAvatar][laberinto.columnaAvatar]=='X'){
								
								primerLaberintito[laberinto.filaAvatar][laberinto.columnaAvatar]='O';
							}
						}
						else if (laberinto.getAv() == '←'){
							laberinto.setAv('↑');
							laberinto.filaAvatar--;
							if (laberintito[laberinto.filaAvatar][laberinto.columnaAvatar]!='X' && laberintito[laberinto.filaAvatar][laberinto.columnaAvatar]!='O' && laberintito[laberinto.filaAvatar][laberinto.columnaAvatar]!='G'){
								laberintito[laberinto.filaAvatar][laberinto.columnaAvatar]='E';
							}else if (laberintito[laberinto.filaAvatar][laberinto.columnaAvatar]=='X'){
								
								primerLaberintito[laberinto.filaAvatar][laberinto.columnaAvatar]='O';
							}
						}
						else if (laberinto.getAv() == '↑'){
							laberinto.setAv('→');
							laberinto.columnaAvatar++;
							if (laberintito[laberinto.filaAvatar][laberinto.columnaAvatar]!='X' && laberintito[laberinto.filaAvatar][laberinto.columnaAvatar]!='O'&& laberintito[laberinto.filaAvatar][laberinto.columnaAvatar]!='G'){
								laberintito[laberinto.filaAvatar][laberinto.columnaAvatar]='E';
							}else if (laberintito[laberinto.filaAvatar][laberinto.columnaAvatar]=='X'){
								
								primerLaberintito[laberinto.filaAvatar][laberinto.columnaAvatar]='O';
							}
						}	
					}
		    		else if (entradita.charAt(i+1)=='l'||entradita.charAt(i+1)=='L'){
			    			if (laberinto.getAv() == '→'){
							laberinto.setAv('↑');
							laberinto.filaAvatar--;
							if (laberintito[laberinto.filaAvatar][laberinto.columnaAvatar]!='X' && laberintito[laberinto.filaAvatar][laberinto.columnaAvatar]!='O' && laberintito[laberinto.filaAvatar][laberinto.columnaAvatar]!='G'){
								laberintito[laberinto.filaAvatar][laberinto.columnaAvatar]='E';
							}else if (laberintito[laberinto.filaAvatar][laberinto.columnaAvatar]=='X'){
								
								primerLaberintito[laberinto.filaAvatar][laberinto.columnaAvatar]='O';
							}
						} 
						else if (laberinto.getAv() == '↓'){
							laberinto.setAv('→');
							laberinto.columnaAvatar++;
							if (laberintito[laberinto.filaAvatar][laberinto.columnaAvatar]!='X' && laberintito[laberinto.filaAvatar][laberinto.columnaAvatar]!='O' && laberintito[laberinto.filaAvatar][laberinto.columnaAvatar]!='G'){
								laberintito[laberinto.filaAvatar][laberinto.columnaAvatar]='E';
							}else if (laberintito[laberinto.filaAvatar][laberinto.columnaAvatar]=='X'){
								
								primerLaberintito[laberinto.filaAvatar][laberinto.columnaAvatar]='O';
							}
						}
						else if (laberinto.getAv() == '←'){
							laberinto.setAv('↓');
							laberinto.filaAvatar++;
							if (laberintito[laberinto.filaAvatar][laberinto.columnaAvatar]!='X' && laberintito[laberinto.filaAvatar][laberinto.columnaAvatar]!='O' && laberintito[laberinto.filaAvatar][laberinto.columnaAvatar]!='G'){
								laberintito[laberinto.filaAvatar][laberinto.columnaAvatar]='E';
							}else if (laberintito[laberinto.filaAvatar][laberinto.columnaAvatar]=='X'){
								
								primerLaberintito[laberinto.filaAvatar][laberinto.columnaAvatar]='O';
							}
						}
						else if (laberinto.getAv() == '↑'){
							laberinto.setAv('←');
							laberinto.columnaAvatar--;
							if (laberintito[laberinto.filaAvatar][laberinto.columnaAvatar]!='X' && laberintito[laberinto.filaAvatar][laberinto.columnaAvatar]!='O' && laberintito[laberinto.filaAvatar][laberinto.columnaAvatar]!='G'){
								laberintito[laberinto.filaAvatar][laberinto.columnaAvatar]='E';
							}else if (laberintito[laberinto.filaAvatar][laberinto.columnaAvatar]=='X'){
								
								primerLaberintito[laberinto.filaAvatar][laberinto.columnaAvatar]='O';
							}
						}
							
			    		}
		    			if (laberintito[laberinto.filaAvatar][laberinto.columnaAvatar]=='X' || laberintito[laberinto.filaAvatar][laberinto.columnaAvatar]=='O'){
						laberintito = laberintazo(nombreArchivo);
						System.out.println("XOC!");
						laberinto.avatar = '→';
						intentos++;
						vez=1;
						break;
					}else if (laberintito[laberinto.filaAvatar][laberinto.columnaAvatar]=='G'){
						System.out.println("HAS LLEGADO! \nComo te llamas?");
						String nombre = Entrada.readLine();
						System.out.println(superar(archivoRecord,intentos));
						if (superado(archivoRecord,intentos)){
							nuevoRecord(archivoRecord,nombre,intentos);
						}
						seguir=false;
			    		}
			    	vez++;
	    		}	    		    	
	    	}
	    	i++;
	        }
	        }
	        }
	        else{
	        	System.out.println("aquesta entrada es incorrecta!");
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
	
	public static void mostrarLaberinto2(char[][] lab,char[][] labe, int vez, Laberinto laberinto){
		if (vez==1){
			for (int i = 0 ; i < lab.length ; i++){
				for (int j = 0 ; j < lab[0].length ; j++){
			    		if (i==0 && j==0){
			    			System.out.print('┌');
			    		}
			    		else if (i==0 && j==lab[0].length-1){
			    			System.out.print('┐');
			    		}
			    		else if (i==lab.length-1 && j==0){
			    			System.out.print('└');
			    		}
			    		else if (i==lab.length-1 && j==lab[0].length-1){
			    			System.out.print('┘');
			    		}
			    		else if (lab[i][j]=='X' && (i==0 || i== lab.length-1)){
						System.out.print('─');
			    		}
			    		else if (lab[i][j]=='X' && (j==0 ||j==lab[0].length-1)){
						System.out.print('│');
			    		}
			    		else if ((lab[i][j]=='X' || lab[i][j]=='.' )&& (i!=0 || j!=0)){
						System.out.print('·');
			    		}
			    		else if (lab[i][j]=='E'){
			    			laberinto.setC(j);
			    			laberinto.setF(i);
			    			laberinto.primC(j);
			    			laberinto.primF(i);
						System.out.print(laberinto.getAv());
			    		}
			    		else if (lab[i][j]=='G'){
						System.out.print(' ');
			    		}
			    		else if (lab[i][j]=='O'){
			    			labe[i][j]='O';
			    			System.out.print('■');			    		
			    		}
		    		}
		    		System.out.println();
			}
		}else{
		for (int i = 0 ; i < labe.length ; i++){
				for (int j = 0 ; j < labe[0].length ; j++){
			    		if (i==0 && j==0){
			    			System.out.print('┌');
			    		}
			    		else if (i==0 && j==labe[0].length-1){
			    			System.out.print('┐');
			    		}
			    		else if (i==labe.length-1 && j==0){
			    			System.out.print('└');
			    		}
			    		else if (i==labe.length-1 && j==labe[0].length-1){
			    			System.out.print('┘');
			    		}
			    		else if (labe[i][j]=='X' && (i==0 || i== labe.length-1)){
						System.out.print('─');
			    		}
			    		else if (labe[i][j]=='X' && (j==0 ||j==labe[0].length-1)){
						System.out.print('│');
			    		}
			    		else if ((labe[i][j]=='X' || labe[i][j]=='.' )&& (i!=0 || j!=0)){
						System.out.print('·');
			    		}
			    		else if (labe[i][j]=='E'){
						System.out.print(laberinto.getAv());
			    		}
			    		else if (labe[i][j]=='G'){
						System.out.print(' ');
			    		}
			    		else if (labe[i][j]=='O'){
			    			System.out.print('■');			    		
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
	
	public static String superar(String archivin, int recordOrg) throws IOException {
		BufferedReader br = new BufferedReader(new FileReader(archivin));
    		String linea = br.readLine();
    		br.close();
    		String[] valores = linea.split(",");
		String recordNombre = valores[0];
    		int recordInt = Integer.parseInt(valores[1]);
    		String frase= "";
    		if (recordInt > recordOrg){
    			frase = ("Has superado el record de " + recordNombre);
    		}else{
    			frase = ("No has superado el record :C \na la proxima sera!!");
    		}
	 	return frase;
	}
	public static boolean superado(String archivin, int intentos) throws IOException {
		BufferedReader br = new BufferedReader(new FileReader(archivin));
    		String linea = br.readLine();
    		br.close();
    		String[] valores = linea.split(",");
		String recordNombre = valores[0];
    		int recordInt = Integer.parseInt(valores[1]);
    		String frase= "";
    		if (recordInt <= intentos){
    			return false;
    		}else{
    			return true;
    		}
	 	
	}
	
	public static void nuevoRecord(String archi,String nombre, int intentos) throws IOException {
		BufferedWriter bw = new BufferedWriter(new FileWriter(archi));
		bw.write(nombre + "," + intentos);
		bw.close();
	}
	
	public static char[][] copiaLaberintito(char[][] laberinto){
		return laberinto;
	}
	public static boolean entradaGuay(String entrada){
		if (entrada.length()==1){
			entrada=entrada.toUpperCase();
			if (entrada.charAt(0)=='H'||entrada.charAt(0)=='Q'||entrada.charAt(0)=='F'||entrada.charAt(0)=='L'||entrada.charAt(0)=='R'){
				return true;
			}
		}else if (entrada.length()>1){
			char n;
			for (int i=0 ; i<entrada.length() ; i++){
				n = entrada.charAt(i);
				if (Character.isLetter(n)){
					n = Character.toUpperCase(n);
				}
				if (n=='R' || n=='L'|| n=='F'){
				
				}
				else if(Character.isDigit(n)){
					if(Character.toUpperCase(entrada.charAt(i+1))=='R'||Character.toUpperCase(entrada.charAt(i+1))=='L'||Character.toUpperCase(entrada.charAt(i+1))=='F'){
						
					}else{
						return false;
					}
				}
				else{
					return false;
				}
			
			}
			return true;
		}
		return false;
	}
}
	                    
