/**
 * Day 1 - Java Platform Basics:
 * Prints JVM, OS, CPU processor count, and heap memory metrics.
 */
public class PlatformInfo {

    private static final double BYTES_PER_MB = 1024.0 * 1024.0;

    public static void main(String[] args) {
        Runtime runtime = Runtime.getRuntime();

        String javaVersion = System.getProperty("java.version");
        String javaVendor = System.getProperty("java.vendor");
        String vmName = System.getProperty("java.vm.name");
        String osName = System.getProperty("os.name");
        String osArch = System.getProperty("os.arch");
        int processors = runtime.availableProcessors();

        long maxHeapBytes = runtime.maxMemory();
        long totalHeapBytes = runtime.totalMemory();
        long freeHeapBytes = runtime.freeMemory();

        System.out.println("=== Java Platform Information ===");
        System.out.println("java.version : " + javaVersion);
        System.out.println("java.vendor  : " + javaVendor);
        System.out.println("java.vm.name : " + vmName);
        System.out.println("os.name      : " + osName);
        System.out.println("os.arch      : " + osArch);
        System.out.println("processors   : " + processors);
        System.out.printf("max heap     : %d bytes (%.2f MB)%n", maxHeapBytes, maxHeapBytes / BYTES_PER_MB);
        System.out.printf("total heap   : %d bytes (%.2f MB)%n", totalHeapBytes, totalHeapBytes / BYTES_PER_MB);
        System.out.printf("free heap    : %d bytes (%.2f MB)%n", freeHeapBytes, freeHeapBytes / BYTES_PER_MB);
    }
}
