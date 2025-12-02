import java.util.ArrayList;
import java.util.List;

// abstract class
public abstract class Series implements Displayable {
    // encapsulating fields
    private String title;
    private String genre;
    private int year;
    private double rating;
    private int seasons;
    private List<Episode> episodes; // inner class list

    public Series(String title, String genre, int year, double rating, int seasons) {
        this.title = title;
        this.genre = genre;
        this.year = year;
        this.rating = rating;
        this.seasons = seasons;
        this.episodes = new ArrayList<>();
    }

    // abstract method
    public abstract void showDescription();

    // getters
    public String getGenre() { return genre; }
    public double getRating() { return rating; }
    public int getSeasons() { return seasons; }
    public List<Episode> getEpisodes() { return episodes; }

    @Override
    public String getTitle() { return title; }

    // add episode
    public void addEpisode(String name, int duration) {
        episodes.add(new Episode(name, duration));
    }

    @Override
    public String toString() {
        return "Title: " + title + ", Genre: " + genre + ", Seasons: " + seasons + ", Year: " + year + ", Rating: " + rating;
    }

    // inner class
    public class Episode {
        private String name;
        private int duration; // duration in minutes

        public Episode(String name, int duration) {
            this.name = name;
            this.duration = duration;
        }

        public String getName() { return name; }
        public int getDuration() { return duration; }

        @Override
        public String toString() {
            return "Episode: " + name + ", Duration: " + duration + " mins";
        }
    }
}

// Subclasses
class Anime extends Series {
    private String studioName;

    public Anime(String title, String genre, int year, double rating, int seasons, String studioName) {
        super(title, genre, year, rating, seasons);
        this.studioName = studioName;
    }

    @Override
    public void showDescription() {
        System.out.println("Anime Series: teenagers, young adults");
    }

    public String getStudioName() { return studioName; }
}

class Kdrama extends Series {
    private String companyName;

    public Kdrama(String title, String genre, int year, double rating, int seasons, String companyName) {
        super(title, genre, year, rating, seasons);
        this.companyName = companyName;
    }

    @Override
    public void showDescription() {
        System.out.println("Kdrama Series: teenagers, young adults, adults");
    }

    public String getCompanyName() { return companyName; }
}

class Documentary extends Series {
    private String producerName;

    public Documentary(String title, String genre, int year, double rating, int seasons, String producerName) {
        super(title, genre, year, rating, seasons);
        this.producerName = producerName;
    }

    @Override
    public void showDescription() {
        System.out.println("Documentary Series: adults");
    }

    public String getProducerName() { return producerName; }
}
