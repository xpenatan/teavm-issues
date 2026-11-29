package repro;

import org.junit.Test;
import org.junit.runner.RunWith;
import org.teavm.junit.TeaVMTestRunner;

import static org.junit.Assert.assertEquals;

@RunWith(TeaVMTestRunner.class)
public class CatchRetryTest {
    private int attempts;

    private void tryOnce() {
        if (++attempts == 1) throw new IllegalStateException();
    }

    private void retry(boolean enabled) {
        if (enabled) {
            while (true) {
                try {
                    tryOnce();
                    break;
                } catch (IllegalStateException firstAttemptFailed) {
                    // Try the same operation again.
                }
            }
        }
    }

    @Test
    public void retriesOnce() {
        try {
            retry(attempts == 0);
        } finally {
            System.out.println("Expected 2 attempts, got " + attempts);
            assertEquals("attempts", 2, attempts);
        }
    }
}
