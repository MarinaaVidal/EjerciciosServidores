package servidores;

import java.io.IOException;
import java.io.OutputStream;
import java.io.PrintWriter;
import java.net.ServerSocket;
import java.net.Socket;

public class DespiertaServidor {
	
	public static void main (String args[]) {
		
		try {
			ServerSocket servidor = new ServerSocket (1234);
			
			//se establece la conexión y se levanta:
			Socket cliente = servidor.accept();
			
			// abrimos el flujo para que el servidor pueda enviar al cliente
			
			OutputStream out = cliente.getOutputStream();
			
			// el servidor envía un String (tenemos que convertir el flujo de bytes en un flujo de texto).
			
			PrintWriter writer = new PrintWriter(out);
			writer.print("ola ke ase");
			
			writer.close();
			cliente.close();
			
		}
		catch(IOException e) {
			System.out.println("no he podido levantar al servidor");
			
		}
	}

}
