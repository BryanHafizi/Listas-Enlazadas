package com.mycompany.listaenlazadajava;

import java.util.Scanner;

/**
 * Clase principal con batería de pruebas y menú interactivo para listaDoble.
 * @author bryan
 */
public class main {

    public static void main(String[] args) {
        // =========================================================================
        // PARTE 1: BATERÍA DE PRUEBAS AUTOMÁTICA (Para capturas de evidencia)
        // =========================================================================
        System.out.println("=== BATERÍA DE PRUEBAS: LISTA DOBLEMENTE ENLAZADA ===");
        ListaDoble prueba = new ListaDoble();

        // 1. Prueba de insertarOrdenado (inicio, medio, final y duplicados)
        System.out.println("\n1) Probando insertarOrdenado(85, 70, 95, 80, 70):");
        prueba.insertarOrdenado(85);
        prueba.insertarOrdenado(70);
        prueba.insertarOrdenado(95);
        prueba.insertarOrdenado(80);
        prueba.insertarOrdenado(70);
        System.out.println("Adelante (cabeza->cola): " + prueba.toString());
        System.out.println("Reversa  (cola->cabeza): " + prueba.toStringInverso());
        System.out.println("Tamaño actual: " + prueba.getTamano());

        // 2. Prueba de insertarEnPosicion
        System.out.println("\n2) Probando insertarEnPosicion:");
        prueba.insertarEnPosicion(0, 60);  // Al inicio
        prueba.insertarEnPosicion(3, 82);  // En medio
        prueba.insertarEnPosicion(prueba.getTamano(), 100); // Al final
        System.out.println("Tras insertar 60(pos 0), 82(pos 3), 100(final): " + prueba.toString());
        System.out.println("Verificando enlaces inversos: " + prueba.toStringInverso());

        // 3. Prueba de eliminarPorValor
        System.out.println("\n3) Probando eliminarPorValor:");
        System.out.println("¿Se eliminó el 82 (intermedio)? " + prueba.eliminarPorValor(82));
        System.out.println("¿Se eliminó el 60 (cabeza)?     " + prueba.eliminarPorValor(60));
        System.out.println("¿Se eliminó el 999 (inexistente)? " + prueba.eliminarPorValor(999));
        System.out.println("Estado actual: " + prueba.toString());

        // 4. Prueba de eliminarEnPosicion
        System.out.println("\n4) Probando eliminarEnPosicion(2):");
        int eliminadoPos = prueba.eliminarEnPosicion(2);
        System.out.println("Elemento eliminado en pos 2: " + eliminadoPos);
        System.out.println("Estado actual: " + prueba.toString());

        // 5. Prueba de eliminarUltimo
        System.out.println("\n5) Probando eliminarUltimo:");
        System.out.println("¿Se eliminó el último? " + prueba.eliminarUltimo());
        System.out.println("Adelante: " + prueba.toString());
        System.out.println("Reversa : " + prueba.toStringInverso());
        System.out.println("Tamaño final: " + prueba.getTamano());

        // 6. Prueba de validación fuera de rango
        System.out.println("\n6) Probando control de índice fuera de rango:");
        try {
            prueba.eliminarEnPosicion(50);
        } catch (IndexOutOfBoundsException e) {
            System.out.println("Excepción controlada correctamente -> " + e.getMessage());
        }
    }
}