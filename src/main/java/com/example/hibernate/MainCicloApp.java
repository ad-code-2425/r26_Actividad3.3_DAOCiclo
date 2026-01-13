package com.example.hibernate;

import java.util.List;
import java.util.Scanner;

import org.hibernate.SessionFactory;

import com.example.hibernate.model.Ciclo;
import com.example.hibernate.model.dao.CicloDAOHibernateImpl;
import com.example.hibernate.model.dao.ICicloDAO;
import com.example.hibernate.util.HibernateUtil;

public class MainCicloApp {

    private static Scanner scanner = new Scanner(System.in);
    private static ICicloDAO cicloDAO;

    public static void main(String[] args) {

        // Inicializar SessionFactory y DAO
        SessionFactory sessionFactory = HibernateUtil.getInstance().getSessionFactory();
        cicloDAO = new CicloDAOHibernateImpl(sessionFactory);

        boolean salir = false;

        while (!salir) {
            mostrarMenu();
            int opcion = leerEntero("Elige una opción: ");

            switch (opcion) {
                case 1:
                    listarCiclos();
                    break;
                case 2:
                    crearCiclo();
                    break;
                case 3:
                    actualizarCiclo();
                    break;
                case 4:
                    eliminarCiclo();
                    break;
                case 5:
                    consultarCicloPorId();
                    break;
                case 0:
                    salir = true;
                    System.out.println("Saliendo de la aplicación...");
                    break;
                default:
                    System.out.println("Opción no válida.");
            }
        }

        scanner.close();
        sessionFactory.close();
    }

    // =========================
    // MENÚ
    // =========================

    private static void mostrarMenu() {
        System.out.println("\n==============================");
        System.out.println(" GESTIÓN DE CICLOS (Hibernate)");
        System.out.println("==============================");
        System.out.println("1. Listar ciclos");
        System.out.println("2. Crear ciclo");
        System.out.println("3. Actualizar ciclo por ID");
        System.out.println("4. Eliminar ciclo por ID");
        System.out.println("5. Consultar ciclo por ID");
        System.out.println("0. Salir");
        System.out.println("==============================");
    }

    // =========================
    // OPERACIONES
    // =========================

    private static void listarCiclos() {
        System.out.println("\n--- LISTADO DE CICLOS ---");
        List<Ciclo> ciclos = cicloDAO.findAll();
        if (ciclos.isEmpty()) {
            System.out.println("No hay ciclos registrados.");
        } else {
            for (Ciclo c : ciclos) {
                mostrarCiclo(c);
            }
        }
    }

    private static void crearCiclo() {
        System.out.println("\n--- CREAR CICLO ---");
        String nombre = leerTexto("Nombre del ciclo: ");
        int horas = leerEntero("Horas del ciclo: ");

        Ciclo ciclo = new Ciclo();
        ciclo.setNombre(nombre);
        ciclo.setHoras(horas);

        cicloDAO.save(ciclo);
        System.out.println("Ciclo creado correctamente con ID: " + ciclo.getIdCiclo());
    }

    private static void actualizarCiclo() {
        System.out.println("\n--- ACTUALIZAR CICLO ---");
        int id = leerEntero("Introduce el ID del ciclo a actualizar: ");

        Ciclo ciclo = cicloDAO.findById(id);
        if (ciclo == null) {
            System.out.println("No existe un ciclo con ID " + id);
            return;
        }

        System.out.println("Ciclo actual:");
        mostrarCiclo(ciclo);

        String nuevoNombre = leerTexto("Nuevo nombre (dejar vacío para no cambiar): ");
        if (!nuevoNombre.isEmpty()) {
            ciclo.setNombre(nuevoNombre);
        }

        String horasStr = leerTexto("Nuevas horas (dejar vacío para no cambiar): ");
        if (!horasStr.isEmpty()) {
            try {
                int nuevasHoras = Integer.parseInt(horasStr);
                ciclo.setHoras(nuevasHoras);
            } catch (NumberFormatException e) {
                System.out.println("Formato de horas inválido. No se modifica.");
            }
        }

        cicloDAO.update(ciclo);
        System.out.println("Ciclo actualizado correctamente.");
    }

    private static void eliminarCiclo() {
        System.out.println("\n--- ELIMINAR CICLO ---");
        int id = leerEntero("Introduce el ID del ciclo a eliminar: ");

        Ciclo ciclo = cicloDAO.findById(id);
        if (ciclo == null) {
            System.out.println("No existe un ciclo con ID " + id);
            return;
        }

        mostrarCiclo(ciclo);
        String confirmacion = leerTexto("¿Seguro que deseas eliminarlo? (s/n): ");
        if (confirmacion.equalsIgnoreCase("s")) {
            cicloDAO.delete(ciclo);
            System.out.println("Ciclo eliminado correctamente.");
        } else {
            System.out.println("Eliminación cancelada.");
        }
    }

    private static void consultarCicloPorId() {
        System.out.println("\n--- CONSULTAR CICLO POR ID ---");
        int id = leerEntero("Introduce el ID del ciclo: ");

        Ciclo ciclo = cicloDAO.findById(id);
        if (ciclo == null) {
            System.out.println("No existe un ciclo con ID " + id);
        } else {
            mostrarCiclo(ciclo);
        }
    }

    // =========================
    // MÉTODOS AUXILIARES
    // =========================

    private static void mostrarCiclo(Ciclo c) {
        System.out.println("ID: " + c.getIdCiclo() +
                " | Nombre: " + c.getNombre() +
                " | Horas: " + c.getHoras());
    }

    private static int leerEntero(String mensaje) {
        int valor = -1;
        boolean valido = false;
        while (!valido) {
            try {
                System.out.print(mensaje);
                valor = Integer.parseInt(scanner.nextLine());
                valido = true;
            } catch (NumberFormatException e) {
                System.out.println("Por favor, introduce un número válido.");
            }
        }
        return valor;
    }

    private static String leerTexto(String mensaje) {
        System.out.print(mensaje);
        return scanner.nextLine().trim();
    }
}
