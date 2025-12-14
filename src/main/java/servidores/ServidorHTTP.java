package servidores;

import java.io.IOException;
import java.io.OutputStream;
import java.io.PrintWriter;
import java.net.ServerSocket;
import java.net.Socket;

public class ServidorHTTP {
	
	public static void main (String args[]) {
		
		ServerSocket servidor;
		try {
			servidor = new ServerSocket(1234);
			// el servidor se levanta cuando el cliente establece conexión.
			Socket cliente = servidor.accept();
			
			// el servidor va a responder a la petición (luego abrimos un flujo de bytes en esa dirección)
	
			OutputStream out = cliente.getOutputStream();
			
			// convertimos el flujo de bytes en un flujo de Strings
			
			PrintWriter writer = new PrintWriter(out);
			
			writer.println("HTTP/1.0 200 OK");
			writer.println("Content-Type: text/html");
			writer.println(""); // dejamos una linea en blanco porque así nos lo dicen.
			writer.println("<H1>Ola ke ase!</H1>"); // nuestro mensaje
			
			writer.close();
			cliente.close();
			
			
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		

	}

}
