package es.studium.Historico;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;

public class Controlador extends WindowAdapter implements ActionListener
{
	Modelo modelo;
	Vista vista;
	
	// Constructor del controlador
	public Controlador(Modelo m, Vista v)
	{
		this.modelo = m;
		this.vista = v;
		
		this.vista.ventana.addWindowListener(this);
		this.vista.btnAgregar.addActionListener(this);
	}
	
	@Override
	public void windowClosing(WindowEvent evento)
	{
		System.exit(0);
	}

	@Override
	public void actionPerformed(ActionEvent e)
	{
		// Validación simple: no agregar texto vacío
		String texto = vista.txtTexto.getText().trim();
		if (!texto.isEmpty())
		{
			String cadena = modelo.formato(texto);
			modelo.guardarFichero(cadena);
			// Agregar el texto al histórico
			String historicoActual = vista.txtHistorico.getText();
			vista.txtHistorico.setText(historicoActual + cadena + "\n");
			vista.txtTexto.setText(""); // Limpiar el campo de texto
			vista.txtTexto.requestFocus(); // Volver a enfocar el campo de texto
		}
	}
}
