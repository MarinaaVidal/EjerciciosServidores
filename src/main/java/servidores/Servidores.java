package servidores;
import java.io.InputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.net.MalformedURLException;
import java.net.URL;

public class Servidores {
	
	public static void main (String args[]) {
		
		
		try {
			// guardamos el url de nuestra imagen en imagen. 
			// si quisiésemos descargar una página html meteríamos otro url y ya. 

			URL imagen = new URL ("https://upload.wikimedia.org/wikipedia/commons/9/9d/JPEG_example_flower.jpg");
		   
			// abrimos el flujo de bytes usando openStream() y se nos crea un objeto del tipo InputStream. 
			// tenemos que crearlo tmb dentro del try catch porque sino al estar creado imagen aquí dentro no nos lo reconocería. 
			
			InputStream entrada = imagen.openStream(); 
			
            FileOutputStream out = new FileOutputStream("miImagen.jpg"); // creamos el fichero al que queremos que vaya la imagen descargada. 

             
			// ahora que tenemos nuestra tubería (flujo de bytes) podemos ir leyendo. 
		
            byte [] buffer = new byte[4096];
            
            // entrada.read(buffer) devuelve un entero con el número exacto de bits que se leen. Se van leyendo de 4KB en 4KB. 
			// los buffers actúan como contenedores temporales. Una vez se ha llenado se ecriben en out y pueden empezar a leer los siguiente 4KB.
            
            while((entrada.read(buffer)) !=-1) { // le pasamos como parámetro el buffer (se van leyendo los datos de entrada y guardando en buffer).
				out.write(buffer);
	            out.flush();
			}
            
            entrada.close();
            out.close();
		
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
		
	}

}
