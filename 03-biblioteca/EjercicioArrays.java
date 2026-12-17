import java.util.Scanner;

public class EjercicioArrays {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
    	int opcion;
    	String[] titulos = new String[50];
    	String[] autores = new String[50];
    	boolean[] disponibles = new boolean[50];
    	int cantidad = 0;
    	
    	do 
        {
        	System.out.println("\n--- MENU PRINCIPAL ---");
        	System.out.println("1. Agregar un libro");
        	System.out.println("2. Listar los libros");
        	System.out.println("3. Buscar por título");
        	System.out.println("4. Prestar un libro");
        	System.out.println("5. Devolverlo");
        	System.out.println("6. Contar libros prestados");
        	System.out.println("7. Salir");
        	System.out.print("Elige una opcion: ");
        	opcion = sc.nextInt();
        	sc.nextLine(); //limpia el enter que deja el nextint
        	
        switch (opcion) {
           case 1:
        	    if (cantidad < titulos.length) {
        	        System.out.print("Título: ");
        	        titulos[cantidad] = sc.nextLine();
        	        System.out.print("Autor: ");
        	        autores[cantidad] = sc.nextLine();
        	        disponibles[cantidad] = true;
        	        cantidad++;
        	    } else {
        	        System.out.println("La biblioteca está llena.");
        	    }
        	    break;
           case 2:
        		if (cantidad ==0) {
        			System.out.println("no hay libros actualmente.");
        		}
        		for (int i = 0; i<cantidad; i++) {
        			String estado = disponibles[i] ? "disponible" : "prestado";
        			System.out.println((i + 1) + ". " + titulos[i] + "-" + autores[i] + " (" + estado + ")");
        		}
        		break;
           case 3:
        		System.out.println("titulo a buscar: ");
        		String buscado = sc.nextLine();
        		boolean encontrado = false;
        		for (int i = 0; i < cantidad; i++) {
        			if (titulos[i].equalsIgnoreCase(buscado)) {
        				String estado = disponibles[i] ? "disponible" : "prestado";
        				System.out.println(titulos[i] + " - " + autores[i] + " (" + estado + ")");
        				encontrado = true;
        			}
        		}
        		if (!encontrado) {
        	        System.out.println("No se encontró el libro.");
        	    }
        	    break;
           case 4:
        		System.out.println("titulo a prestar: ");
        		String aPrestar = sc.nextLine();
        		boolean existe = false;
        		for (int i = 0; i< cantidad; i++) {
        			if (titulos[i].equalsIgnoreCase(aPrestar)) {
        				existe = true;
        				if (disponibles[i]) {
        					disponibles[i] = false;
        					System.out.println("libro prestado.");
        				}else {
        					System.out.println("ese libro ya esta prestado.");
        				}
        		break;
        			}
        		}
        		if (!existe) {
        			System.out.println("no se encontro el libro.");
        		}
        		 break;
           case 5:
        	    System.out.print("¿Qué título desea devolver?: ");
        	    String aDevolver = sc.nextLine();
        	    System.out.print("¿De qué autor es?: ");
        	    String autorDevolver = sc.nextLine();
        	    boolean hallado = false;
        	    for (int i = 0; i < cantidad; i++) {
        	        if (titulos[i].equalsIgnoreCase(aDevolver) && autores[i].equalsIgnoreCase(autorDevolver)) {
        	            hallado = true;
        	            if (!disponibles[i]) {
        	                disponibles[i] = true; // vuelve a estar disponible
        	                System.out.println("Libro devuelto.");
        	            } else {
        	                System.out.println("Ese libro no estaba prestado.");
        	            }
        	            break;
        	        }
        	    }
        	    if (!hallado) {
        	        System.out.println("No se encontró el libro.");
        	    }
        	    break;
            case 6:
            	int prestados = 0;
            	for (int i = 0; i < cantidad; i++) {
            		if(!disponibles[i]) {
            			prestados++;
            		}
            	}
            	System.out.println("Libros prestados: " + prestados + " de " + cantidad);
                break;
        	case 7:
        		System.out.println("hasta luego!");
        		break;
        	default:
        		System.out.println("opcion no disponible todavia");
        	}
        	
        } while (opcion != 7);
        
        
}}


//Agregar un libro
//Listar los libros
//Buscar por título
//Prestar un libro
//Devolverlo
//Salir