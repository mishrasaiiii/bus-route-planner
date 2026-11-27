import java.util.*; //PriorityQueue is the one that keeps the "pick the smallest time" list in order
public class ShortestPath {
    private final Network network;

    public ShortestPath(Network network) { // Constructor to initialize the ShortestPath class with a Network object
        this.network = network; // Store the provided Network object for later use
    }

    public void printFastest(String start, String end) { // Method to print the fastest route from a starting stop to an ending stop
        Map<String, Integer> bestTime = new HashMap<>(); // Map to store the best time to reach each stop
        Map<String, String> cameFrom = new HashMap<>(); // Map to store the previous stop for each stop in the fastest route
        Set<String> done = new HashSet<>(); // Set to keep track of stops that have already been processed
        PriorityQueue<StopTime> queue = new PriorityQueue<>(); // Priority queue to process stops in order of their best time

        bestTime.put(start, 0);
        queue.add(new StopTime(start, 0)); // Add the starting stop to the queue with a time of 0

        while (!queue.isEmpty()) {
            StopTime current = queue.poll();
            String name = current.name;

            if (done.contains(name)) {
                continue;
            }
            done.add(name);

            if (name.equals(end)) {
                break;
            }

            for (Route route : network.getRoutesFrom(name)) {
                String next = route.getTo().getName();
                int newTime = bestTime.get(name) + route.getMinutes();

                if (!bestTime.containsKey(next) || newTime < bestTime.get(next)) {
                    bestTime.put(next, newTime);
                    cameFrom.put(next, name);
                    queue.add(new StopTime(next, newTime));
                }
            }
        }

        if (!bestTime.containsKey(end)) {
            System.out.println("No route from " + start + " to " + end);
            return;
        }

        List<String> path = new ArrayList<>();
        String step = end;
        while (step != null) {
            path.add(0, step);
            step = cameFrom.get(step);
        }

        System.out.println("Fastest: " + bestTime.get(end) + " min");
        System.out.println("Path: " + String.join(" -> ", path));
    }

    private static class StopTime implements Comparable<StopTime> {
        String name;
        int time;

        StopTime(String name, int time) {
            this.name = name;
            this.time = time;
        }

        @Override // Override the compareTo method to compare StopTime objects based on their time
        public int compareTo(StopTime other) {
            return Integer.compare(this.time, other.time);
        }
    }
}
