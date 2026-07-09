import edu.princeton.cs.algs4.Out;
import edu.princeton.cs.algs4.StopwatchCPU;
import java.util.ArrayList;

public class Experimento {
    public static void main(String[] args) {
        int[] sizes = {1024, 2048, 4096, 8192, 16384, 32768};

        for (int n : sizes) {
            ejecutarExperimento1(n);
            ejecutarExperimento2(n);
        }
    }

    // Experimento 1. Ordenar
    private static void ejecutarExperimento1(int n) {
        Out out = new Out("sort_" + n + ".csv");
        out.println("instancia,insertionSort,selectionSort,mergeSort,quickSort");
        for (int i = 0; i < 100; i++) {
            long seed = n + i;
            ArrayList<Song> baseData = DataGenerator.generateDataBase(n, seed);

            // 1. Insertion Sort
            ArrayList<Song> copia1 = new ArrayList<>(baseData);
            SongDatabase db1 = new SongDatabase(copia1);
            StopwatchCPU s1 = new StopwatchCPU();
            db1.ordenarPorAlgoritmo("insertionSort", "plays");
            double timeInsertion = s1.elapsedTime();

            // 2. Selection Sort
            ArrayList<Song> copia2 = new ArrayList<>(baseData);
            SongDatabase db2 = new SongDatabase(copia2);
            StopwatchCPU s2 = new StopwatchCPU();
            db2.ordenarPorAlgoritmo("selectionSort", "plays");
            double timeSelection = s2.elapsedTime();

            // 3. Merge Sort
            ArrayList<Song> copia3 = new ArrayList<>(baseData);
            SongDatabase db3 = new SongDatabase(copia3);
            StopwatchCPU s3 = new StopwatchCPU();
            db3.ordenarPorAlgoritmo("mergeSort", "plays");
            double timeMerge = s3.elapsedTime();

            // 4. Quick Sort
            ArrayList<Song> copia4 = new ArrayList<>(baseData);
            SongDatabase db4 = new SongDatabase(copia4);
            StopwatchCPU s4 = new StopwatchCPU();
            db4.ordenarPorAlgoritmo("quickSort", "plays");
            double timeQuick = s4.elapsedTime();

            out.println(i + "," + timeInsertion + "," + timeSelection + "," + timeMerge + "," + timeQuick);
        }
        out.close();
    }

    // Experimento 2. Búsqueda
    private static void ejecutarExperimento2(int n) {
        Out out = new Out("search_" + n + ".csv");
        out.println("instancia,artista,t_lineal,t_binaria");

        int numArtists = Math.max(1, n / 50);
        // 0, n/200, n/100, 3n/200, n/50
        int[] artistIndices = {
                0,
                numArtists / 4,
                numArtists / 2,
                (3 * numArtists) / 4,
                numArtists - 1
        };

        for (int i = 0; i < 100; i++) {
            long seed = n + i;
            ArrayList<Song> baseData = DataGenerator.generateDataBase(n, seed);
            SongDatabase dbDesordenada = new SongDatabase(baseData);

            for (int j: artistIndices) {
                String targetArtist = "Artista_" + j;

                // Búsqueda Lineal
                StopwatchCPU swLineal = new StopwatchCPU();
                for (int rep = 0; rep < 1000; rep++) {
                    dbDesordenada.sequentialSearch(targetArtist);
                }
                double tLineal = swLineal.elapsedTime();

                // Búsqueda Binaria
                ArrayList<Song> copy = new ArrayList<>(baseData);
                SongDatabase dbBinaria = new SongDatabase(copy);
                // Ordenar por artista
                dbBinaria.ordenarPorAlgoritmo("quickSort", "artist");

                StopwatchCPU swBinaria = new StopwatchCPU();
                for (int rep = 0; rep < 1000; rep++) {
                    dbBinaria.binarySearch(targetArtist);
                }
                double tBinaria = swBinaria.elapsedTime();

                out.println(i + "," + targetArtist + "," + tLineal + "," + tBinaria);
            }
        }
        out.close();
    }
}
