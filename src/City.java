import java.util.ArrayList;
import java.util.List;

public class City {
    private String name;
    private List<Route> routes;

    public City(String name) {
        this.name = name;
        this.routes = new ArrayList<>();
    }

    public City(String name, List<Route> routes) {
        this.name = name;
        this.routes = routes != null ? routes : new ArrayList<>();
    }

    public static class Route {
        private City city;
        private int cost;

        public Route(City city, int cost) {
            this.city = city;
            this.cost = cost;
        }

        public City getCity() {
            return city;
        }

        public int getCost() {
            return cost;
        }

        @Override
        public String toString() {
            return city.getName() + ": " + cost;
        }
    }

    public String getName() {
        return name;
    }

    public List<Route> getRoutes() {
        return routes;
    }

    public void addRoute(City city, int cost) {
        routes.add(new Route(city, cost));
    }

    public void addRoute(Route route) {
        routes.add(route);
    }

    @Override
    public String toString() {
        if (routes.isEmpty()) {
            return name + " (нет путей)";
        }

        StringBuilder sb = new StringBuilder(name + " -> [");
        for (int i = 0; i < routes.size(); i++) {
            sb.append(routes.get(i));
            if (i < routes.size() - 1) {
                sb.append(", ");
            }
        }
        sb.append("]");
        return sb.toString();
    }

    public City travelBy(int n) {
        if (n <= 0) {
            return this;
        }

        City currentCity = this;

        for (int i = 0; i < n; i++) {
            if (currentCity.getRoutes().isEmpty()) {
                return null; // тупик
            }

            currentCity = currentCity.getRoutes().get(0).getCity();

            if (currentCity == null) {
                return null; // путь ведет в никуда
            }
        }

        return currentCity;
    }
}
