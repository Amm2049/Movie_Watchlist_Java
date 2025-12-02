// abstract class
public abstract class Movie implements Displayable {
    // encapsulating fields by keeping privates
    private String title;
    private String genre;
    private int year;
    private double rating;

    public Movie (String title, String genre, int year, double rating){
        this.title = title;
        this.genre = genre;
        this.year = year;
        this.rating = rating;
    }

    // abstract method
    public abstract void showDescription ();

    // getter ( concrete methods )
    public String getGenre () {
        return genre;
    }
    public double getRating () {
        return rating;
    }
    public int getYear() { return year; }

    @Override
    public String getTitle(){
        return title;
    }

    @Override
    public String toString() {
        return "Title:" + title + ", Genre:" + genre + ", Year:" + year + ", Rating:" + rating;
    }
}

 class Animation extends Movie {

    private String studioName;

     public Animation (String title, String genre, int year, double rating, String studioName){
         // constructor chaining ( calling parent's class constructor )
         super(title, genre, year, rating);
         this.studioName = studioName;
     }

     @Override
     public void showDescription(){
         System.out.println("Animation: children, teenagers, young adults");
     }
 }

class Superhero extends Movie {

    private String comicName;

    public Superhero (String title, String genre, int year, double rating, String comicName){
        // constructor chaining ( calling parent's class constructor )
        super(title, genre, year, rating);
        this.comicName = comicName;
    }

    @Override
    public void showDescription(){
        System.out.println("Superhero: children, teenagers, young adults, adults");
    }
}

class Horror extends Movie {

    private String franchiseName;

    public Horror (String title, String genre, int year, double rating, String franchiseName){
        // constructor chaining ( calling parent's class constructor )
        super(title, genre, year, rating);
        this.franchiseName = franchiseName;
    }

    @Override
    public void showDescription(){
        System.out.println("Horror: teenagers, young adults, adults");
    }
}