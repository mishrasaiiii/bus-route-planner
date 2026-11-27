import java.util.Scanner;
public class App {
    public static void main(String[] args) {
        Stop central = new Stop("Central Market");
        Stop hospital = new Stop("City Hospital");
        Stop park = new Stop("Green Park");

        Network network = new Network();
        network.addRoute(new Route(central, hospital, 10));
        network.addRoute(new Route(hospital, park, 15));

        ShortestPath finder = new ShortestPath(network);
        Scanner input = new Scanner(System.in);

        System.out.println("Stops: Central Market, City Hospital, Green Park");

        while (true) {
            System.out.print("Enter start stop (or quit): ");
            String start = input.nextLine();
            if (start.equalsIgnoreCase("quit")) {
                break;
            }

            System.out.print("Enter destination stop: ");
            String end = input.nextLine();
            if (end.equalsIgnoreCase("quit")) {
                break;
         }

            finder.printFastest(start, end);
            System.out.println();
        }

        input.close();
        System.out.println("Goodbye!");
    }
}
