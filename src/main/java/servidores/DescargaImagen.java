package servidores;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.net.URL;

public class DescargaImagen {
	
	public static void main (String args[]) {
		
		try {
		
			URL imagen = new URL ("\"http://web.dit.upm.es/~social/ditupm.gif\"");
		
			// creamos el flujo de entrada de bytes:
			
			InputStream entrada = imagen.openStream();
			
			// creamos el fichero al que queremos que vaya la imagen descargada. 
			
            FileOutputStream out = new FileOutputStream("miImagen.jpg"); 
            
            int b;
            
            while((b=entrada.read())!=-1) {
            	out.write(b);
            	out.flush(); // nos aseguramos de que se hayan escrito todos los bytes. 
            }
            
          entrada.close();
          out.close();
            
		}
		catch (IOException e) {
			System.out.println("no se ha podido descargar la imagen");
		}
	}

	
}
