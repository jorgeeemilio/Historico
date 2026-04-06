package es.studium.Historico;

import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class Modelo
{
	public String formato(String texto)
	{
		LocalDateTime ahora = LocalDateTime.now();
		DateTimeFormatter formato = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm:ss");
		String cadenaFormateada = "[" + ahora.format(formato) + "] " + texto;
		return cadenaFormateada;
	}

	public void guardarFichero(String cadena)
	{
		try
		{
			// Destino de los datos
			FileWriter fichero = new FileWriter("historico.txt", true);
			BufferedWriter buffer = new BufferedWriter(fichero);
			// Escribir datos MANTENIENDO el contenido del fichero
			PrintWriter pw = new PrintWriter(buffer);
			pw.println(cadena);
			// Cerrar los objetos de escritura, en orden inverso a su creación
			pw.close();
			buffer.close();
			fichero.close();
		}
		catch(IOException e)
		{
			System.err.println("Error al escribir el fichero");
		}
	}
}