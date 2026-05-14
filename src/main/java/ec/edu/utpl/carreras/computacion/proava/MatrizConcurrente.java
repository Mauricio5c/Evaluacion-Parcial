package ec.edu.utpl.carreras.computacion.proava;

import java.util.concurrent.*;
import java.util.*;

public class MatrizConcurrente {

    static class BuscadorFila implements Callable<Integer> {
        private final String[] fila;
        private final String termino;
        private final int numeroFila;

        public BuscadorFila(String[] fila, String termino, int numeroFila) {
            this.fila = fila;
            this.termino = termino;
            this.numeroFila = numeroFila;
        }

        @Override
        public Integer call() throws Exception {
            int contador = 0;
            for (String celda : fila) {
                if (celda != null && celda.equalsIgnoreCase(termino)) {
                    contador++;
                }
            }
            System.out.println("Hilo-" + numeroFila + " finalizado. Encontrados: " + contador);
            return contador;
        }
    }

    public static void main(String[] args) {

        String[][] matriz = {
                {"Java",   "Python", "Java"},
                {"C++",    "Java",   "Go"},
                {"Java",   "Rust",   "Java"}
        };

        String termino = "Java";
        int totalFilas = matriz.length;

        System.out.println("Iniciando busqueda concurrente del termino: \"" + termino + "\"");

        ExecutorService executor = Executors.newFixedThreadPool(totalFilas);
        List<Future<Integer>> futuros = new ArrayList<>();

        try {
            for (int i = 0; i < totalFilas; i++) {
                Future<Integer> futuro = executor.submit(new BuscadorFila(matriz[i], termino, i));
                futuros.add(futuro);
            }

            int total = 0;
            for (Future<Integer> futuro : futuros) {
                total += futuro.get();
            }

            System.out.println("----------------------------------------------");
            System.out.println("Resultado Total: La palabra \"" + termino + "\" aparece " + total + " veces.");

        } catch (InterruptedException e) {
            System.err.println("Hilo principal interrumpido: " + e.getMessage());
            Thread.currentThread().interrupt();
        } catch (ExecutionException e) {
            System.err.println("Error en un hilo: " + e.getCause().getMessage());
        } finally {
            executor.shutdown();
        }
    }
}