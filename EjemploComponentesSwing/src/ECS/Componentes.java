package ECS;

import javax.swing.JFrame;
import javax.swing.JMenu;
import javax.swing.JMenuBar;
import javax.swing.JMenuItem;

public class Componentes extends JFrame{
	private static final long serialVersionUID = 1L;
	
	public Componentes() {
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setTitle("Ejemplo Componentes");
		setSize (640,480);
		setLocationRelativeTo(null);
		
		JMenuBar barraMenu = new JMenuBar();
		setJMenuBar(barraMenu);
		
		JMenu menuFichero = new JMenu("Fichero");
		barraMenu.add(menuFichero);
		
		JMenuItem itemMostrar = new JMenuItem("Mostrar");
		menuFichero.add(itemMostrar);
		
		JMenuItem itemLimpiar = new JMenuItem("Limpiar");
		menuFichero.add(itemLimpiar);
		
		JMenuItem itemSalir = new JMenuItem("Salir");
		menuFichero.add(itemSalir);
		
		setVisible(true);
	}
	
	public static void main(String[] args) {
		new Componentes();
	}
}

