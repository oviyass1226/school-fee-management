import java.util.ArrayList;
import java.util.List;

/**
 * Day 10 - Memory Management Lab:
 * Modes: stack | oom | strings | integercache
 */
public class MemoryLab {

    private static int depth = 0;

    private static void recurse() {
        depth++;
        recurse();
    }

    public static void main(String[] args) {
        String mode = args.length > 0 ? args[0] : "all";
        switch (mode) {
            case "stack" -> {
                try {
                    recurse();
                } catch (StackOverflowError e) {
                    System.out.println("StackOverflowError caught at depth = " + depth);
                }
            }
            case "oom" -> {
                List<byte[]> chunks = new ArrayList<>();
                try {
                    while (true) {
                        chunks.add(new byte[1024 * 1024]); // 1 MB chunks
                    }
                } catch (OutOfMemoryError e) {
                    System.out.println("OutOfMemoryError caught after allocating " + chunks.size() + " MB");
                }
            }
            case "strings" -> {
                int n = 20_000;
                long t1 = System.nanoTime();
                String s = "";
                for (int i = 0; i < n; i++) {
                    s += "a";
                }
                long plusMs = (System.nanoTime() - t1) / 1_000_000;

                long t2 = System.nanoTime();
                StringBuilder sb = new StringBuilder();
                for (int i = 0; i < n; i++) {
                    sb.append("a");
                }
                long sbMs = (System.nanoTime() - t2) / 1_000_000;

                System.out.printf("String += (%d chars, len=%d): %d ms%n", n, s.length(), plusMs);
                System.out.printf("StringBuilder (%d chars, len=%d): %d ms%n", n, sb.length(), sbMs);
            }
            case "integercache" -> {
                Integer a = 127, b = 127;
                Integer x = 128, y = 128;
                System.out.println("Integer 127 == 127 : " + (a == b) + " (cached in [-128..127])");
                System.out.println("Integer 128 == 128 : " + (x == y) + " (outside cache -> distinct objects)");
                System.out.println("Integer 128 equals : " + x.equals(y));
            }
            default -> System.out.println("Usage: MemoryLab <stack|oom|strings|integercache>");
        }
    }
}
