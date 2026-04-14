public class BankStatementBatchProcessor {

    // FIX: processedCount++ is not atomic and causes race condition in multithreading.
    // Multiple threads update value simultaneously leading to incorrect count.
    // Replaced with AtomicInteger for thread-safe increment.
    private AtomicInteger processedCount = new AtomicInteger(0);

    public void process(List<StatementRecord> records) {
        ExecutorService executor = Executors.newFixedThreadPool(10);

        for (StatementRecord record : records) {
            executor.submit(() -> {
                processRecord(record);
                processedCount.incrementAndGet();  // FIX
            });
        }

        executor.shutdown();
        executor.awaitTermination(5, TimeUnit.MINUTES);
    }

    public int getProcessedCount() {
        return processedCount.get(); // FIX
    }
}