
package servidores;
import java.net.*;
import java.io.IOException;

public class ClienteServidor {
	
	// VER QUÉ PUERTOS ESTÁN ABIERTOS Y SE PUEDE ESTABLECER CONEXIÓN
	
	public static void main (String args[]) {
		
		
		for(int i=0; i<1024; i++) { // vamos recorriendo intentando crear conexiones con los diferentes puertos. 
			
			try {
			Socket cliente = new Socket ("localhost", i); // como i son los diferentes puertos, los que no salte interrupción será por que está abierto y por tanto se puede establecer conexión.
			System.out.println("el puerto " + i + "está abierto");
		}
			catch(IOException e) {
				System.out.println("no se ha podido establecer conexión con el puerto:" + i);
			}
		
	}

}
}
