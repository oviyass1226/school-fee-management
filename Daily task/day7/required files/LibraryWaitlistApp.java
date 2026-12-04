import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Deque;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.LinkedList;
import java.util.List;
import java.util.PriorityQueue;
import java.util.Set;

/**
 * Day 7 - Collections Framework:
 * Library Waitlist demonstrating ArrayList, LinkedHashSet, ArrayDeque,
 * PriorityQueue (faculty-first), Iterator.remove(), and ArrayList vs LinkedList timings.
 */
public class LibraryWaitlistApp {

    record BookRequest(String requester, boolean faculty, String isbn, int daysOverdue) {}

    public static void main(String[] args) {
        // 1. ArrayList catalogue
        List<String> catalogue = new ArrayList<>(List.of(
                "Effective Java", "Clean Code", "Design Patterns", "Effective Java", "Java Concurrency"
        ));
        System.out.println("1. ArrayList catalogue (with duplicate): " + catalogue);

        // 2. LinkedHashSet de-duplication preserving insertion order
        Set<String> uniqueCatalogue = new LinkedHashSet<>(catalogue);
        System.out.println("2. LinkedHashSet de-duplicated        : " + uniqueCatalogue);

        // 3. ArrayDeque FIFO waitlist
        Deque<String> fifoWaitlist = new ArrayDeque<>();
        fifoWaitlist.offerLast("Student-Aarav");
        fifoWaitlist.offerLast("Student-Diya");
        fifoWaitlist.offerLast("Student-Karthik");
        System.out.println("3. ArrayDeque FIFO next served        : " + fifoWaitlist.pollFirst()
                + " | remaining: " + fifoWaitlist);

        // 4. PriorityQueue for faculty-first requests
        PriorityQueue<BookRequest> priorityQueue = new PriorityQueue<>(
                Comparator.comparing(BookRequest::faculty).reversed()
                        .thenComparing(BookRequest::requester)
        );
        priorityQueue.add(new BookRequest("Student-Rohan", false, "ISBN-101", 0));
        priorityQueue.add(new BookRequest("Prof. Iyer", true, "ISBN-101", 0));
        priorityQueue.add(new BookRequest("Student-Meera", false, "ISBN-101", 0));
        priorityQueue.add(new BookRequest("Dr. Nair", true, "ISBN-101", 0));

        System.out.println("4. PriorityQueue (faculty-first) order:");
        while (!priorityQueue.isEmpty()) {
            BookRequest req = priorityQueue.poll();
            System.out.println("   - " + req.requester() + " (faculty=" + req.faculty() + ")");
        }

        // 5. Iterator.remove() for overdue items
        List<BookRequest> activeLoans = new ArrayList<>(List.of(
                new BookRequest("Aarav", false, "ISBN-201", 0),
                new BookRequest("Vikram", false, "ISBN-202", 12),
                new BookRequest("Sneha", true, "ISBN-203", 5),
                new BookRequest("Pooja", false, "ISBN-204", 0)
        ));
        Iterator<BookRequest> it = activeLoans.iterator();
        while (it.hasNext()) {
            if (it.next().daysOverdue() > 0) {
                it.remove();
            }
        }
        System.out.println("5. After Iterator.remove() (on-time loans): "
                + activeLoans.stream().map(BookRequest::requester).toList());

        // 6. Timing benchmark: ArrayList vs LinkedList (inserts & get(i))
        benchmarkLists(20_000);
    }

    private static void benchmarkLists(int count) {
        List<Integer> arrayList = new ArrayList<>();
        List<Integer> linkedList = new LinkedList<>();

        long t1 = System.nanoTime();
        for (int i = 0; i < count; i++) {
            arrayList.add(0, i);
        }
        long arrayHeadInsertMs = (System.nanoTime() - t1) / 1_000_000;

        long t2 = System.nanoTime();
        for (int i = 0; i < count; i++) {
            linkedList.add(0, i);
        }
        long linkedHeadInsertMs = (System.nanoTime() - t2) / 1_000_000;

        long sum1 = 0;
        long t3 = System.nanoTime();
        for (int i = 0; i < count; i++) {
            sum1 += arrayList.get(i);
        }
        long arrayGetMs = (System.nanoTime() - t3) / 1_000_000;

        long sum2 = 0;
        long t4 = System.nanoTime();
        for (int i = 0; i < count; i++) {
            sum2 += linkedList.get(i);
        }
        long linkedGetMs = (System.nanoTime() - t4) / 1_000_000;

        System.out.printf("%n6. Benchmark (%d elements, checksum=%d/%d):%n", count, sum1, sum2);
        System.out.printf("   Head insert add(0, i) -> ArrayList: %d ms | LinkedList: %d ms%n",
                arrayHeadInsertMs, linkedHeadInsertMs);
        System.out.printf("   Random access get(i)  -> ArrayList: %d ms | LinkedList: %d ms%n",
                arrayGetMs, linkedGetMs);
    }
}
