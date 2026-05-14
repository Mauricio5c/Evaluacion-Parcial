package ec.edu.utpl.carreras.computacion.proava;

public class MatrizConcurrente {

    static int[] resultados;

    static class BuscadorFila implements Runnable {
        private String[] fila;
        private String termino;
        private int indice;

        public BuscadorFila(String[] fila, String termino, int indice) {
            this.fila = fila;
            this.termino = termino;
            this.indice = indice;
        }

        @Override
        public void run() {
            int contador = 0;
            for (String celda : fila) {
                if (celda.equals(termino)) {
                    contador++;
                }
            }
            resultados[indice] = contador;
            System.out.println("Hilo-" + indice + " finalizado. Encontrados: " + contador);
        }
    }

    public static void main(String[] args) throws InterruptedException {

        String[][] matriz = {
                {"Java", "Python", "Java"},
                {"C++",  "Java",   "Go"},
                {"Java", "Rust",   "Java"}
        };

        String termino = "Java";
        int totalFilas = matriz.length;
        resultados = new int[totalFilas];

        System.out.println("Iniciando busqueda concurrente del termino: \"" + termino + "\"");

        Thread[] hilos = new Thread[totalFilas];
        for (int i = 0; i < totalFilas; i++) {
            hilos[i] = new Thread(new BuscadorFila(matriz[i], termino, i));
            hilos[i].start();
        }

        for (int i = 0; i < totalFilas; i++) {
            hilos[i].join();
        }

        int total = 0;
        for (int r : resultados) {
            total += r;
        }

        System.out.println("----------------------------------------------");
        System.out.println("Resultado Total: La palabra \"" + termino + "\" aparece " + total + " veces.");
    }
}