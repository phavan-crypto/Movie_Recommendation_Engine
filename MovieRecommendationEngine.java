import java.util.*;

public class MovieRecommendationEngine {

    private Map<String, List<String>> graph;

    public MovieRecommendation() {
        graph = new HashMap<>();

        addEdge("Inception", "Interstellar");
        addEdge("Inception", "The Matrix");
        addEdge("Inception", "Shutter Island");
        addEdge("Interstellar", "Gravity");
        addEdge("Interstellar", "The Martian");
        addEdge("The Matrix", "John Wick");
        addEdge("The Matrix", "Blade Runner");
        addEdge("Shutter Island", "Gone Girl");
    }

    private void addEdge(String movie1, String movie2) {
        graph.putIfAbsent(movie1, new ArrayList<>());
        graph.putIfAbsent(movie2, new ArrayList<>());

        graph.get(movie1).add(movie2);
        graph.get(movie2).add(movie1);
    }

    public void recommendMovies(String startMovie) {
        if (!graph.containsKey(startMovie)) {
            System.out.println("Movie not found in database!");
            return;
        }

        Set<String> visited = new HashSet<>();
        Queue<String> queue = new LinkedList<>();

        queue.add(startMovie);
        visited.add(startMovie);

        System.out.println("\nRecommended Movies:");

        while (!queue.isEmpty()) {
            String current = queue.poll();

            for (String neighbor : graph.get(current)) {
                if (!visited.contains(neighbor)) {
                    visited.add(neighbor);
                    queue.add(neighbor);
                    System.out.println("- " + neighbor);
                }
            }
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        MovieRecommendation engine = new MovieRecommendation();

        System.out.print("Enter your favorite movie: ");
        String movie = sc.nextLine();

        engine.recommendMovies(movie);
        sc.close();
    }
}
