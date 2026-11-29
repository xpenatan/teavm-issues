package repro;

public class CatchRetry {
    private static int attempts;

    public static void main(String[] args) {
        try {
            retry(attempts == 0);
        } finally {
            System.out.println("Expected 2 attempts, got " + attempts);
        }
    }

    private static void retry(boolean enabled) {
        if (enabled) {
            for (int attempt = 0; attempt < 2; attempt++) {
                try {
                    tryOnce();
                    break;
                } catch (IllegalStateException firstAttemptFailed) {
                    // Retry on the next loop iteration.
                }
            }
        }
    }

    private static void tryOnce() {
        attempts++;
        if (attempts == 1) {
            throw new IllegalStateException();
        }
    }
}
