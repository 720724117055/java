import java.util.Arrays;
public class Workerpool{
    public static void initWorkerIds(String[] workerIds, String prefix) {
        if (workerIds.length >= 10000) {
            Arrays.parallelSetAll(workerIds, i ->
                prefix + String.format("%03d", i)
            );
        } else {
            Arrays.setAll(workerIds, i ->
                prefix + String.format("%03d", i)
            );
        }
    }
    public static void main(String[] args) {
        int poolSize = 5;
        String[] workerIds = new String[poolSize];
        initWorkerIds(workerIds, "worker-");
        System.out.println("Worker IDs:");
        for (int i = 0; i < workerIds.length; i++) {
            System.out.println(workerIds[i]);
        }
    }
}
