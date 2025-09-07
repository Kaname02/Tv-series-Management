package tv.series.management;

public class SeriesModel {
    public String Seriesid;
    public String SeriesName;
    public String SeriesAge;
    public String SeriesNumberOfEpisodes;
    
    // Constructor
    public SeriesModel(String seriesId, String seriesName, String seriesAge, String seriesNumberOfEpisodes) {
        this.Seriesid = seriesId;
        this.SeriesName = seriesName;
        this.SeriesAge = seriesAge;
        this.SeriesNumberOfEpisodes = seriesNumberOfEpisodes;
    }
    
    @Override
    public String toString() {
        return "Series ID: " + Seriesid + 
               ", Name: " + SeriesName + 
               ", Age Restriction: " + SeriesAge + 
               ", Episodes: " + SeriesNumberOfEpisodes;
    }
}