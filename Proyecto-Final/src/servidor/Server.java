package servidor;

import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.net.ServerSocket;
import java.net.Socket;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

public class Server extends Thread
{

	public static void main(String[] args)
	{
		ServerSocket ss = null;

		try
		{
			ss = new ServerSocket(8000);
			System.out.println("Servidor abierto en el puerto 8000");
		} 
		catch (IOException e)
		{
			System.out.println("CONEXION RECHAZADA " + e );
			System.exit(1);
		}

		while(true) 
		{
			try
			{
				Socket sk = ss.accept();
				DateTimeFormatter formato = DateTimeFormatter.ofPattern("dd_MM_yyyy");
				String dia = LocalDate.now().format(formato);

				System.out.println("CONEXION EXITOSA CON: " + sk.getInetAddress());
				DataInputStream leer = new DataInputStream(sk.getInputStream());
				DataOutputStream escribir = new DataOutputStream(new FileOutputStream(new File("Orange_Backup_" + dia + ".dat")));
				int elByte;

				try
				{
					while((elByte = leer.read()) != -1) 
					{
						escribir.write(elByte);
					}
					System.out.println("¡Archivo Guardado correctamente!");
				}
				catch (IOException e)
				{
					System.out.println("Error leyendo o escribiendo el archivo: " + e.getMessage());
				}
				
				leer.close();
				escribir.close();
				sk.close();
			} 
			catch (IOException e)
			{
				e.printStackTrace();
			}
		}

	}

}
