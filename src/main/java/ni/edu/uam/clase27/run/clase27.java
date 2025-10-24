package ni.edu.uam.clase27.run;

import org.openxava.util.*;

/**
 * Ejecuta esta clase para arrancar la aplicación.
 *
 * Con OpenXava Studio/Eclipse: Botón derecho del ratón > Run As > Java Application
 */

public class clase27 {

	public static void main(String[] args) throws Exception {
		DBServer.start("clase27-db"); // Para usar tu propia base de datos comenta esta línea y configura src/main/webapp/META-INF/context.xml
		AppServer.run("clase27"); // Usa AppServer.run("") para funcionar en el contexto raíz
	}

}
