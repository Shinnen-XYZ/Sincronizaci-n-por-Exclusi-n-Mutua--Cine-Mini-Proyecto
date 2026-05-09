/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Cine_Mini_Proyecto;
//importa la clase Thread para usar los hilos
import java.lang.Thread;
//importa ArrayList para guardar los que no lograron asientos.
import java.util.ArrayList;
//importa random para dar numeros aleatorios
import java.util.Random;
/**
 *
 * @author Jefer
 */
//se usa el extends Thread para convertirla en hilo
public class Reservacion_Asientos extends Thread {

    // se crean los 20 asientos
    static Integer asientos[] = new Integer[20];

    // lista de usuarios sin asiento
    static ArrayList<Integer> usuariosSinAsiento = new ArrayList<>();

    // este es el objeto que se usa para la sincronizacion
    static Object lock = new Object();

    int usuario;

    // constructor
    public Reservacion_Asientos(int usuario) {

        this.usuario = usuario;
    }

    // metodo run
    @Override
    public void run() {

        Random random = new Random();

        int intentos = 0;

        // seguira intentando
        while (true) {

            intentos++;

            // asiento random
            int asiento = random.nextInt(20);

            // zona critica
            synchronized (lock) {

                int libres = 0;

                // contar asientos libres
                for (int i = 0; i < asientos.length; i++) {

                    if (asientos[i] == null) {

                        libres++;
                    }
                }

                // si ya no hay asientos
                if (libres == 0) {

                    System.out.println("Usuario " + usuario
                            + " no encontro asiento.");

                    usuariosSinAsiento.add(usuario);

                    break;
                }

                // si el asiento esta libre
                if (asientos[asiento] == null) {

                    asientos[asiento] = usuario;

                    System.out.println("Usuario " + usuario
                            + " reservo el asiento "
                            + (asiento + 1)
                            + " en el intento #" + intentos);

                    break;

                } else {

                    System.out.println("Usuario " + usuario
                            + " intento reservar el asiento "
                            + (asiento + 1)
                            + " pero estaba ocupado.");
                }
            }

            // pausa
            try {

                Thread.sleep(500);

            } catch (InterruptedException e) {

                Thread.currentThread().interrupt();
            }
        }
    }

    public static void main(String[] args) {

        // 25 usuarios
        Reservacion_Asientos usuarios[] = new Reservacion_Asientos[25];

        // iniciar hilos
        for (int i = 0; i < usuarios.length; i++) {

            usuarios[i] = new Reservacion_Asientos(i + 1);

            usuarios[i].start();
        }

        // esperar hilos
        for (int i = 0; i < usuarios.length; i++) {

            try {

                usuarios[i].join();

            } catch (InterruptedException e) {

                Thread.currentThread().interrupt();
            }
        }

        // mostrar asientos
        System.out.println("\nEstado final:");

        for (int i = 0; i < asientos.length; i++) {

            if (asientos[i] != null) {

                System.out.println("Asiento "
                        + (i + 1)
                        + " reservado por usuario "
                        + asientos[i]);

            } else {

                System.out.println("Asiento "
                        + (i + 1)
                        + " libre");
            }
        }

        // mostrar usuarios sin asiento
        System.out.println("\nUsuarios sin asiento:");

        for (int usuario : usuariosSinAsiento) {

            System.out.println("Usuario " + usuario);
        }

        System.out.println("\nPrograma finalizado.");
    }
}