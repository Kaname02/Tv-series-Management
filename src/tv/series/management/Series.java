package tv.series.management;


public class Series {
     private String title;
    private String genre;
    private int seasons;
    private String ageRestriction;
    private int releaseYear;
    
    // Constructor
    public Series(String title, String genre, int seasons, String ageRestriction, int releaseYear) {
        this.title = title;
        this.genre = genre;
        this.seasons = seasons;
        this.ageRestriction = ageRestriction;
        this.releaseYear = releaseYear;
    }
    
    // Getters and Setters
    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }
    
    public String getGenre() { return genre; }
    public void setGenre(String genre) { this.genre = genre; }
    
    public int getSeasons() { return seasons; }
    public void setSeasons(int seasons) { this.seasons = seasons; }
    
    public String getAgeRestriction() { return ageRestriction; }
    public void setAgeRestriction(String ageRestriction) { this.ageRestriction = ageRestriction; }
    
    public int getReleaseYear() { return releaseYear; }
    public void setReleaseYear(int releaseYear) { this.releaseYear = releaseYear; }
    
    @Override
    public String toString() {
        return "Title: " + title + 
               ", Genre: " + genre + 
               ", Seasons: " + seasons + 
               ", Age Restriction: " + ageRestriction + 
               ", Release Year: " + releaseYear;
    }
}