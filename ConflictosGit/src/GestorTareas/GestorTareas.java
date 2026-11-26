package GestorTareas;

public class GestorTareas {
	 public static String obtenerEstado(int tareasPendientes) {
		if(tareasPendientes == 0)
			return "No hay tareas pendientes";
		else
			if(tareasPendientes > 0 && tareasPendientes <= 10)
			 return "Pendientes: " + tareasPendientes + " tareas";
		 else
			 return "ATENCIÓN acumulación de tareas";
	 }
	 public static void main(String[] args) {
		 System.out.println(obtenerEstado(5));
	 }
	}
