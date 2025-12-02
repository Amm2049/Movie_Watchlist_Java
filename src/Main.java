// src/Main.java
import java.util.*;

public class Main {

    private static final Scanner SCANNER = new Scanner(System.in);

    public static void main(String[] args) {
        List<Movie> movies = Utils.seedMovies();
        List<Series> series = Utils.seedSeries();
        WatchList<Displayable> watchList = new WatchList<>("Weekend Queue");
        Map<String, Displayable> byTitle = Utils.buildIndex(movies, series);

        System.out.println("Welcome to Ravenclaw Watchlist CLI");
        Utils.printHelp();

        boolean running = true;
        while (running) {
            System.out.print("\n> ");
            String input = SCANNER.nextLine().trim();
            if (input.isEmpty()) continue;

            String[] parts = input.split("\\s+", 2);
            String command = parts[0].toLowerCase(Locale.ROOT);
            String argument = parts.length > 1 ? parts[1] : "";

            switch (command) {
                case "help" -> Utils.printHelp();
                case "movies" -> Utils.printTable(movies);
                case "series" -> Utils.printTable(series);
                case "details" -> Utils.showDetails(argument, byTitle);
                case "add" -> Utils.modifyWatchList(argument, byTitle, watchList, true);
                case "remove" -> Utils.modifyWatchList(argument, byTitle, watchList, false);
                case "watchlist" -> Utils.printTable(watchList.getAll());
                case "quit", "exit" -> running = false;
                default -> System.out.println("Unknown command. Type 'help'.");
            }
        }

        SCANNER.close();
        System.out.println("Goodbye!");
    }
}