import java.util.ArrayList;

public class Ballet extends MusicalShow {
    private final Person choreographer;

    public Ballet(String title, int duration, Director director, Person choreographer, Person musicAuthor) {
        super(title, duration, director, musicAuthor);
        this.choreographer = choreographer;
    }
}
