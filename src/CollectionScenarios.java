import java.util.*;

public class CollectionScenarios {

    public static void main(String[] args) {

        // 1. Attendance List
        Set<String> attendance = new LinkedHashSet<>();
        attendance.add("Aman");
        attendance.add("Riya");
        attendance.add("Aman");
        System.out.println("Attendance List: " + attendance);

        // 2. Remove duplicate exam submissions
        Set<String> submissions = new HashSet<>();
        submissions.add("Roll101");
        submissions.add("Roll102");
        submissions.add("Roll101");
        System.out.println("Unique Submissions: " + submissions);

        // 3. College timetable sorted by time
        Map<String, String> timetable = new TreeMap<>();
        timetable.put("09:00", "Maths");
        timetable.put("11:00", "Physics");
        timetable.put("10:00", "English");
        System.out.println("Timetable: " + timetable);

        // 4. Roll number & name lookup
        Map<Integer, String> students = new HashMap<>();
        students.put(1, "Rahul");
        students.put(2, "Sneha");
        System.out.println("Student Roll 1: " + students.get(1));

        // 5. Print Queue
        Queue<String> printQueue = new LinkedList<>();
        printQueue.add("Doc1");
        printQueue.add("Doc2");
        System.out.println("Print Job: " + printQueue.poll());

        // 6. Browser back–forward history
        Stack<String> history = new Stack<>();
        history.push("Google");
        history.push("YouTube");
        System.out.println("Back to: " + history.pop());

        // 7. Leaderboard scores
        Set<Integer> scores = new TreeSet<>();
        scores.add(85);
        scores.add(92);
        scores.add(78);
        System.out.println("Leaderboard: " + scores);

        // 8. E-commerce products
        List<String> products = new ArrayList<>();
        products.add("Laptop");
        products.add("Phone");
        products.add("Laptop");
        System.out.println("Products: " + products);

        // 9. Cache with insertion order
        Map<Integer, String> cache = new LinkedHashMap<>();
        cache.put(1, "Page1");
        cache.put(2, "Page2");
        System.out.println("Cache: " + cache);

        // 10. Task priority
        PriorityQueue<Integer> tasks = new PriorityQueue<>();
        tasks.add(3);
        tasks.add(1);
        tasks.add(2);
        System.out.println("Highest Priority Task: " + tasks.poll());
    }
}
