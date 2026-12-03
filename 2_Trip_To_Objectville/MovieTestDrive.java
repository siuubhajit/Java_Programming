class Movie{
    String title;
    String genre;
    int rating;
    void playIt(){
        System.out.println("Playing the movie");
    }
}
public class MovieTestDrive{
    public static void main(String[] args){
    Movie one= new Movie();
    one.title="Dhurandhar";
    one.genre="Action";
    one.rating=8;
    Movie two= new Movie();
    two.title="Intersteller";
    two.genre="Sci-fi";
    two.rating=9;
    Movie three=new Movie();
    three.title="Pather Panchali";
    three.genre="Drama";
    three.rating=9;
   }
}
