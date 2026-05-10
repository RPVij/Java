public class Movie {
    private String title;

    public Movie(String title) {
        this.title = title;
    }

    public void watchMovie(){
        String instanceType = this.getClass().getSimpleName();
        System.out.println(this.title + " is a " + instanceType + " movie.");
    }

    public static Movie getMovie(String type, String title){
        char T = type.toUpperCase().charAt(0);
        return switch (T){
            case 'A' -> new Adventure(title);
            case 'C' ->  new Comedy(title);
            case 'S' -> new ScienceFiction(title);
            default -> new Movie(title);
        };
    }
}

class Adventure extends Movie{
    public Adventure(String title) {
        super(title);
    }

    @Override
    public void watchMovie(){
        super.watchMovie();
        System.out.printf(".. %s%n".repeat(3), "Pleasent Scene", "Scary Music", "Someting Bad Happens");
    }

    public void watchAdventure(){
        System.out.println("Adventure");
    }
}

class Comedy extends Movie{
    public Comedy(String title) {
        super(title);
    }

    @Override
    public void watchMovie(){
        super.watchMovie();
        System.out.printf(".. %s%n".repeat(3), "Something funny happens", "Something very funny happens", "Happy Ending");
    }

    public void watchComedy(){
        System.out.println("Comedy");
    }
}

class ScienceFiction extends Movie{
    public ScienceFiction(String title) {
        super(title);
    }

    @Override
    public void watchMovie(){
        super.watchMovie();
        System.out.printf(".. %s%n".repeat(3), "Bad Aliens do bad stuff", "Space guys chase Aliens", "Planet blows up");
    }

    public void watchScienceFiction(){
        System.out.println("Science Fiction");
    }
}