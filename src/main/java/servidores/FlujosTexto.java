package servidores;

import java.io.BufferedReader;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.URL;

public class FlujosTexto {
	
	public static void main (String args[]) {
		
	 try {
		 
		 URL descarga = new URL ("");
		 
		 // InputStream solo maneja bytes. 
		 InputStream entrada = descarga.openStream();
         FileOutputStream out = new FileOutputStream("miImagen.jpg"); 
		 
		 // Como queremos manejar carácteres convertimos el inputStream en un inputStreamReader. 
		 InputStreamReader reader = new InputStreamReader(entrada);
		 // para poder ir leyendo linea por linea usamos el BufferedReader que tiene el método readlLine()
		 BufferedReader buffer = new BufferedReader(reader);
				 
		 // lo mismo con PrintWriter (para poder manejar flujo de texto)
		 PrintWriter writer = new PrintWriter(out);
		 
		 String texto;
		 
		 while ((texto=buffer.readLine())!=null) {
			 
			 if(texto.contains("<h2></h2>")) {
			texto=texto.replace("<h2></h2>", "<h2>Hola</h2>"); // permite sustituir una cadena de String antigua por otra nueva
			 }
			 writer.println(texto);
			 writer.flush(); // no es necesario hacer esto si luego hacemos un close!
		 }
		 
		 writer.close();
		 buffer.close();
		 
	 } catch (IOException e) {
		 
	 }
		
	}

}
