/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package semana15;
import java.util.HashMap;
import java.util.Scanner;
/**
 *
 * @author sebas
 */
public class Semana15 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        HashMap<String, String> contactos = new HashMap<>();
        Scanner sc = new Scanner(System.in);

        int opcion;

        do {
            System.out.println("\n--- AGENDA ---");
            System.out.println("1. Agregar contacto");
            System.out.println("2. Mostrar contactos");
            System.out.println("3. Buscar contacto");
            System.out.println("4. Eliminar contacto");
            System.out.println("5. Salir");
            System.out.print("Elige una opción: ");
            opcion = sc.nextInt();
            sc.nextLine();

            switch (opcion) {
                case 1:
                    System.out.print("Nombre: ");
                    String nombre = sc.nextLine();
                    System.out.print("Teléfono: ");
                    String telefono = sc.nextLine();
                    contactos.put(nombre, telefono);
                    System.out.println("Contacto agregado ✔");
                    break;

                case 2:
                    System.out.println("\nLista de contactos:");
                    for (String key : contactos.keySet()) {
                        System.out.println(key + " - " + contactos.get(key));
                    }
                    break;

                case 3:
                    System.out.print("Nombre a buscar: ");
                    String buscar = sc.nextLine();
                    if (contactos.containsKey(buscar)) {
                        System.out.println("Teléfono: " + contactos.get(buscar));
                    } else {
                        System.out.println("No encontrado ❌");
                    }
                    break;

                case 4:
                    System.out.print("Nombre a eliminar: ");
                    String eliminar = sc.nextLine();
                    contactos.remove(eliminar);
                    System.out.println("Eliminado ✔");
                    break;
            }

        } while (opcion != 5);

        sc.close();
    }
    
}
