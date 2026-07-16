
public class Metrics {
	long comparisons = 0;
    long swaps = 0;
    long executionTimeNs = 0;

    public void reset() {
        comparisons = 0;
        swaps = 0;
        executionTimeNs = 0;
    }

    public void print() {
        System.out.println("\n=== METRICAS DE EXECUÇÃO ===");
        System.out.println("Comparações: " + comparisons);
        System.out.println("Trocas/Atribuições: " + swaps);
        System.out.printf("Tempo de execução: %.6f ms\n", executionTimeNs / 1_000_000.0);
        System.out.println("=============================");
    }
}
