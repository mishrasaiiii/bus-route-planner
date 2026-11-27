import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class Network {
    private final Map<String, List<Route>> routesFrom; // Map to store routes starting from each stop 

    public Network() {
        routesFrom = new HashMap<>(); // Initialize the map to store routes from each stop
    }

    public void addRoute(Route route) { // Method to add a route to the network
        String startName = route.getFrom().getName(); // Get the name of the starting stop of the route

        if (!routesFrom.containsKey(startName)) { // If there are no routes starting from this stop yet, create a new list for it
            routesFrom.put(startName, new ArrayList<>()); // Initialize a new list for routes starting from this stop 
        }

        routesFrom.get(startName).add(route); // Add the route to the list of routes starting from this stop
    }

    public List<Route> getRoutesFrom(String stopName) { // Method to get all routes starting from a specific stop
        return routesFrom.getOrDefault(stopName, new ArrayList<>()); // Return the list of routes starting from the specified stop, or an empty list if there are none
    }
}
