// src/Utils.java
import java.util.*;

public class Utils {

    // demonstrating upper-bound wildcard
    public static void printMovies(List<? extends Displayable> movies) {
        movies.forEach(m -> System.out.println(m.getTitle()));
    }

    // lambda expression (implementing Comparator functional interface)
    public static List<Movie> sortByRating(List<Movie> movies) {
        movies.sort((a, b) -> Double.compare(a.getRating(), b.getRating()));
        return movies;
    }

    public static List<Movie> seedMovies() {
        return new ArrayList<>(List.of(
                new Superhero("Spiderman", "Superhero", 2010, 4.5, "Marvel"),
                new Superhero("Iron Man", "Superhero", 2008, 4.7, "Marvel"),
                new Horror("The Conjuring", "Horror", 2013, 4.2, "Warner"),
                new Animation("Toy Story", "Animation", 1995, 4.8, "Pixar")
        ));
    }

    public static List<Series> seedSeries() {
        List<Series> list = new ArrayList<>();
        Series anime = new Anime("Demon Slayer", "Action", 2019, 4.6, 4, "ufotable");
        anime.addEpisode("Cruelty", 24);
        anime.addEpisode("Trainer Sakonji", 24);
        list.add(anime);

        Series drama = new Kdrama("Crash Landing on You", "Romance", 2020, 4.3, 1, "Studio Dragon");
        drama.addEpisode("Episode 1", 70);
        list.add(drama);

        Series doc = new Documentary("Planet Earth", "Nature", 2006, 4.9, 1, "BBC");
        doc.addEpisode("From Pole to Pole", 50);
        list.add(doc);

        return list;
    }

    public static Map<String, Displayable> buildIndex(List<Movie> movies, List<Series> series) {
        Map<String, Displayable> map = new HashMap<>();
        movies.forEach(m -> map.put(m.getTitle().toLowerCase(Locale.ROOT), m));
        series.forEach(s -> map.put(s.getTitle().toLowerCase(Locale.ROOT), s));
        return map;
    }

    public static void printHelp() {
        System.out.println("""
            Commands:
              movies              Show all movies
              series              Show all series
              details <title>     Show one title's details
              add <title>         Add to watchlist
              remove <title>      Remove from watchlist
              watchlist           Show current watchlist
              help                Show this menu
              quit                Exit
            """);
    }

    public static void printTable(Collection<? extends Displayable> items) {
        if (items.isEmpty()) {
            System.out.println("(empty)");
            return;
        }
        boolean showingSeries = items.stream().anyMatch(Series.class::isInstance);
        String thirdColumn = showingSeries ? "Seasons" : "Year";
        System.out.printf("%-25s %-12s %-8s %-6s%n", "Title", "Genre", thirdColumn, "Rating");
        System.out.println("-----------------------------------------------------------");
        for (Displayable item : items) {
            if (item instanceof Movie movie) {
                System.out.printf("%-25s %-12s %-6d %-6.1f%n",
                        movie.getTitle(), movie.getGenre(), movie.getYear(), movie.getRating());
            } else if (item instanceof Series serie) {
                System.out.printf("%-25s %-12s %-6d %-6.1f%n",
                        serie.getTitle(), serie.getGenre(), serie.getSeasons(), serie.getRating());
            }
        }
    }

    public static void showDetails(String title, Map<String, Displayable> index) {
        Displayable item = index.get(title.toLowerCase(Locale.ROOT));
        if (item == null) {
            System.out.println("Title not found.");
            return;
        }
        System.out.println(item);
        if (item instanceof Movie movie) {
            movie.showDescription();
        } else if (item instanceof Series serie) {
            serie.showDescription();
            serie.getEpisodes().forEach(System.out::println);
        }
    }

    public static void modifyWatchList(String title, Map<String, Displayable> index,
                                       WatchList<Displayable> watchList, boolean add) {
        Displayable item = index.get(title.toLowerCase(Locale.ROOT));
        if (item == null) {
            System.out.println("Title not found.");
            return;
        }
        if (add) {
            watchList.add(item);
            System.out.println("Added " + item.getTitle());
        } else if (watchList.getAll().remove(item)) {
            System.out.println("Removed " + item.getTitle());
        } else {
            System.out.println("Item not in watchlist.");
        }
    }
}