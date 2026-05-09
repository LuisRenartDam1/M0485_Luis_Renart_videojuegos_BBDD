/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controlador;

import java.util.ArrayList;
import modelo.Videojuego;
import modelo.VideojuegoException;
import persistencia.FicheroVideojuegos;

/**
 *
 * @author Luis
 */
public class VideojuegosControlador {

    private static ArrayList<Videojuego> inventario = new ArrayList<Videojuego>();
    public static FicheroVideojuegos fv = new FicheroVideojuegos();

    public static void guardar() {
        fv.guardar(inventario);
    }

    public static void cargar() {
        fv.crearFichero();
        inventario = fv.cargar();
    }

    public static void anadir(Videojuego v) throws VideojuegoException {
        Videojuego vj = buscarPorCodigo(v.getCodigo());

        if (vj != null) {
            throw new VideojuegoException("El videojueog con el codigo (" + v.getCodigo() + ") ya existe");
        }

        inventario.add(v);
    }

    public static Videojuego buscarPorCodigo(String codigo) {
        for (Videojuego videojuego : inventario) {
            if (videojuego.getCodigo().equalsIgnoreCase(codigo)) {
                return videojuego;
            }
        }
        return null;
    }

    public static void eliminarPorCodigo(String codigo) throws VideojuegoException {
        Videojuego vj = buscarPorCodigo(codigo);
        if (vj == null) {
            throw new VideojuegoException("El videojuego con el codigo (" + codigo + ") no existe");
        }

        inventario.remove(vj);
    }

    public static ArrayList<Videojuego> listarVideojuegos() {
        return inventario;
    }
}
