public class Main {
    public static void main(String[]args){
        Stop central = new Stop("Central Market");
        Stop hospital = new Stop("City Hospital");
        Stop park = new Stop("Green Park");

        Route route1 = new Route(central,hospital,10);
        Route route2 = new Route(hospital,park,15);

        System.out.println(route1.getFrom().getName() + " --> " + route1.getTo().getName() + " : " + route1.getMinutes() + " min ");
        System.out.println(route2.getFrom().getName() + " --> " + route2.getTo().getName() + " : " + route2.getMinutes() + " min ");

        Network network = new Network();
        network.addRoute(route1);
        network.addRoute(route2);
        Route shortcut = new Route(central, park, 30);
        network.addRoute(shortcut);

        for (Route r : network.getRoutesFrom("Central Market")) {
            System.out.println("From Central Market you can go to: " + r.getTo().getName());
        }
        ShortestPath finder = new ShortestPath(network);
        finder.printFastest("Central Market", "Green Park");
    }
}