public class NextMain {
    public static void main(String[] args) {
        Movie movie = Movie.getMovie("A", "Jaws");
        movie.watchMovie();

        Adventure adventure = (Adventure) Movie.getMovie("A", "Jaws");
        adventure.watchMovie();

        Object comedy = Movie.getMovie("A", "Jaws");
        Movie comedymovie = (Movie) comedy;
        comedymovie.watchMovie();

        var airplane = Movie.getMovie("A", "Jaws");
        airplane.watchMovie();

        var plane = new Comedy("Airplane");
        plane.watchMovie();

        Object unknownObject = Movie.getMovie("S", "Jaws");

        if (unknownObject.getClass().getSimpleName() == "Comedy"){
            Comedy c = (Comedy) unknownObject;
            c.watchMovie();
            c.watchComedy();
        } else if(unknownObject instanceof  Adventure){
            ((Adventure) unknownObject).watchMovie();
        } else if(unknownObject instanceof ScienceFiction syfy){
            syfy.watchScienceFiction();
        }
    }
}
