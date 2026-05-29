
import java.util.*;

public class App {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int subjectNum = sc.nextInt();
        PriorityQueue<Subject> availableSubject = new PriorityQueue<>((s1, s2) -> {
            int cmp = Integer.compare(s2.req, s1.req);
            if (cmp == 0) {
                cmp = Integer.compare(s2.credits, s1.credits);
            }
            if (cmp == 0) {
                cmp = s1.code.compareTo(s2.code);
            }
            return cmp;
        });

        for (int i = 0; i < subjectNum; i++) {

            String code = sc.next();
            int credits = sc.nextInt();
            int firstDate = sc.nextInt();
            int secondDate = sc.nextInt();
            int timeStart = sc.nextInt();
            int duration = sc.nextInt();
            int req = sc.nextInt();

            availableSubject.add(new Subject(code,
                    credits,
                    firstDate,
                    secondDate,
                    timeStart,
                    duration,
                    req));
        }

        Weekday[] week = new Weekday[6];
        for (int i = 0; i < 6; i++) {
            week[i] = new Weekday();
        }

        StringBuilder sb = new StringBuilder();
        int totalCredits = 0;
        while (!availableSubject.isEmpty()) {
            Subject cur = availableSubject.poll();
            if (totalCredits + cur.credits > 20) {
                continue;
            }
            if (week[cur.firstDate].isAvailable(cur.timeStart, cur.duration)
                    && week[cur.secondDate].isAvailable(cur.timeStart, cur.duration)) {

                week[cur.firstDate].addSubject(cur.timeStart, cur.duration);
                week[cur.secondDate].addSubject(cur.timeStart, cur.duration);

                totalCredits += cur.credits;
                sb.append(cur.code).append(" ");
            }
        }

        if (totalCredits >= 12) {
            System.out.println(sb.toString().trim());
        } else {
            System.out.println("No satisfied group of subjects");
        }
    }

    static class Subject {

        String code;
        int credits;
        int firstDate;
        int secondDate;
        int timeStart;
        int duration;
        int req;

        public Subject(String code,
                int credits,
                int firstDate,
                int secondDate,
                int timeStart,
                int duration,
                int req) {

            this.code = code;
            this.credits = credits;
            this.firstDate = firstDate;
            this.secondDate = secondDate;
            this.timeStart = timeStart;
            this.duration = duration;
            this.req = req;
        }
    }

    static class Weekday {

        boolean[] occupied;

        public Weekday() {
            occupied = new boolean[24];
        }

        public boolean isAvailable(int start, int duration) {
            if (start + duration > 24) {
                return false;
            }

            for (int i = start; i < start + duration; i++) {
                if (occupied[i]) {
                    return false;
                }
            }
            return true;
        }

        public void addSubject(int start,
                int duration) {

            for (int i = start;
                    i < start + duration;
                    i++) {

                occupied[i] = true;
            }
        }
    }

}
