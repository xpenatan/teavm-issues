package repro;

public class CatchRetry {
    private static final int MAX_ATTEMPTS = 2;
    private static int attempts;
    private static int value;

    public static void main(String[] args) {
        try {
            retry(attempts == 0);
        } finally {
            String result = attempts == 2 && value == 7 ? "PASS" : "FAIL";
            System.out.println(result + " Expected attempts=2, value=7 | got attempts="
                + attempts + ", value=" + value);
        }
    }

    private static void retry(boolean enabled) {
        if (enabled) {
            IllegalStateException lastFailure;
            do {
                try {
                    value = lookup();
                    break;
                } catch (IllegalStateException missing) {
                    lastFailure = missing;
                }
            } while (retryOrThrow(lastFailure));
        }
    }

    private static int lookup() {
        attempts++;
        if (attempts == 1) throw new IllegalStateException("First lookup missed");
        return 7;
    }

    private static boolean retryOrThrow(IllegalStateException lastFailure) {
        if (attempts < MAX_ATTEMPTS) return true;
        throw lastFailure;
    }
}
