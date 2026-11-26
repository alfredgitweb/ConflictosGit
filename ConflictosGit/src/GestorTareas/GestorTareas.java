package GestorTareas;

public class GestorTareas {
	 public static String obtenerEstado(int tareasPendientes) {
		 if(tareasPendientes > 0)
			 return "Pendientes: " + tareasPendientes + " tareas";
		 else
			 return "No hay tareas pendientes";
	 }
	 public static void main(String[] args) {
	 System.out.println(obtenerEstado(5));
	 }
	}
