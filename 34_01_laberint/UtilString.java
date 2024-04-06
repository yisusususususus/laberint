/*modul UtilString que servira per comprovar si es correcta la entrada jeje*/
public class UtilString{

	public static String nomesLletres (String text){
		String nomesLletres="";
		
		for (int i=0 ; i < text.length() ; i++){
			if (Character.isLetter(text.charAt(i))){
		 		nomesLletres=nomesLletres + text.charAt(i);
		 	}
		 }
		 return nomesLletres;
	}
	
	public static String lletresSeparades (String nomesLletres){
		String separades = "";
		for (int i=0 ; i<nomesLletres.length() ; i++){
			if (i==0){
				separades = (separades + nomesLletres.charAt(0));
			}
			else{
				separades = (separades + ", " + nomesLletres.charAt(i));
			}
		}
		return separades;
	}
		

	public static String intervalString(String text, int inici, int fin){
		
		String interval = "";
		
		if (inici < 0) {
            		inici = 0;
        	}
        	if (inici >= text.length()) {
            		inici = (text.length()-1);
        	}
        	if (fin < 0) {
            		fin = 0;
        	}
        	if (fin>=text.length()) {
           		fin = (text.length()-1);
        	}
            
        
        	if (inici < fin) {
                       
            		for (int i = inici; i <= fin; i ++) {
                		interval = interval + text.charAt(i); 
            		}


        	}else if (inici >= fin) {
           
            		for (int n = inici; n >= fin; n --) {
               			interval = interval + text.charAt(n);
            		}
        	}
        return interval;
    	}
    	
    	public static boolean esEnter(String nombre){
    		boolean esEnter = true;
		
		if(nombre.isEmpty()){
			return false;
		}else{
		for (int i = 0; i < nombre.length(); i++) {
			char comprovar = nombre.charAt(i);
			if ((!Character.isDigit(comprovar)) && comprovar!='-' && comprovar!='+') {
                   		esEnter = false;
                       		break;
                        }
                    	if (nombre.length()>1 && i<nombre.length()-1){
                   		char siguiente = nombre.charAt(i+1);
                    		if (siguiente=='+' || siguiente=='-'){
                    			esEnter = false;
                       			break;
                      		}
                    	}else{
                    		break;		
                	}	
                }
                }
                if (esEnter) {
                    	return true;
                } else {
                    	return false;
		}
	}
		
			
}
