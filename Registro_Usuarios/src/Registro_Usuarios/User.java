package Registro_Usuarios;
import java.util.Scanner;

public class User {
	String name;
	public User() {
		
	}
	public User(String name) {
		 this.name = name;
    }

    public String info() {
        return "Nombre: " + name;
    }


	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);

        System.out.print("Usuario: ");
        String user = sc.nextLine();

        System.out.print("Password: ");
        String pass = sc.nextLine();

        if (!user.equals("admin") || !pass.equals("admin123")) {
            System.out.println("Acceso denegado");
            return;
        }

        System.out.print("Numero de personas: ");
        int n = sc.nextInt();
        sc.nextLine();

        User[] users = new User[n];
        int cont = 0;

        char op;

        do {
            System.out.println("\n--- MENU ---");
            System.out.println("r. Registrar");
            System.out.println("n. Listar");
            System.out.println("s. Buscar");
            System.out.println("u. Actualizar");
            System.out.println("x. Salir");
            System.out.print("Opcion: ");

            op = sc.nextLine().charAt(0);

            switch (op) {

                case 'r':
                    if (cont < n) {
                        System.out.print("Nombre: ");
                        String nom = sc.nextLine();
                        users[cont] = new User(nom);
                        cont++;
                    } else {
                        System.out.println("Lleno");
                    }
                    break;

                case 'n':
                    for (int i = 0; i < cont; i++) {
                        System.out.println(users[i].info());
                    }
                    break;

                case 's':
                    System.out.print("Buscar: ");
                    String b = sc.nextLine();

                    for (int i = 0; i < cont; i++) {
                        if (users[i].name.equalsIgnoreCase(b)) {
                            System.out.println("Encontrado");
                        }
                    }
                    break;

                case 'u':
                    System.out.print("Nombre a actualizar: ");
                    String a = sc.nextLine();

                    for (int i = 0; i < cont; i++) {
                        if (users[i].name.equalsIgnoreCase(a)) {
                            System.out.print("Nuevo nombre: ");
                            users[i].name = sc.nextLine();
                        }
                    }
                    break;

                case 'x':
                    System.out.println("Saliendo...");
                    break;

                default:
                    System.out.println("Opcion invalida");
            }

        } while (op != 'x');

        sc.close();
    }

	}

