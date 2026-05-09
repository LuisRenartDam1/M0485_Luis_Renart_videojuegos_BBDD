/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package persistencia;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import modelo.Videojuego;

/**
 *
 * @author Luis
 */
public class FicheroVideojuegos {

    private static String rutaArchivo = System.getProperty("user.dir");
    public static String sepa = File.separator;
    public static File carpeta = new File(rutaArchivo + sepa + "data");
    public static File archivo = new File(rutaArchivo + sepa + "data" + sepa + "Videojuegos.txt");

    public static void crearFichero() {
        try {
            if (!carpeta.exists()) {
                carpeta.mkdir();
            }

            if (!archivo.exists()) {
                archivo.createNewFile();
            }

        } catch (IOException e) {
            System.out.println("Error al crear: " + e.getMessage());
        }
    }

    public static void guardar(ArrayList<Videojuego> Videojuegos) {
        try {
            FileWriter fw = new FileWriter(archivo, false);
            BufferedWriter bw = new BufferedWriter(fw);

            for (Videojuego videojuego : Videojuegos) {
                bw.write(videojuego.toString());
                bw.newLine();
                bw.flush();
            }
            bw.close();
        } catch (IOException e) {
            System.out.println("Error al guardar: " + e.getMessage());
        }
    }

    public static ArrayList<Videojuego> cargar() {
        ArrayList<Videojuego> videojuegos = new ArrayList<Videojuego>();

        try {
            FileReader fr = new FileReader(archivo);
            BufferedReader br = new BufferedReader(fr);
            String linea;

            while ((linea = br.readLine()) != null) {
                String[] juegos = linea.split(";");
                videojuegos.add(new Videojuego(juegos[0], juegos[1], juegos[2], Double.parseDouble(juegos[3])));
            }
            br.close();
        } catch (IOException e) {
            System.out.println("Error al leer: " + e.getMessage());
        }
        return videojuegos;
    }
}
