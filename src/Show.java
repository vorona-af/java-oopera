import java.util.ArrayList;

public class Show {
    private final String title;
    private final int duration;
    private final Director director;
    private ArrayList<Actor> listOfActors = new ArrayList<>();

    public Show(String title, int duration, Director director) {
        this.title = title;
        this.duration = duration;
        this.director = director;
    }

    public void printListOfActors() {
        for (Actor actor : listOfActors) {
            System.out.println(actor);
        }
    }

    public void addActor(Actor actor) {
        if (listOfActors.contains(actor)) {
            System.out.println("Такой актёр уже есть в списке.");
            return;
        }
        listOfActors.add(actor);
    }

    public void replaceActor(Actor actor, String surNameNewActor) {
        ArrayList<Actor> foundActors = findActorsBySurname(surNameNewActor);
        if (!listOfActors.contains(actor)) {

            if (foundActors.size() == 1) {
                //в спектакле ровно один актер с фамилией surNameNewActor
                listOfActors.set(listOfActors.indexOf(foundActors.get(0)), actor);
            } else if (foundActors.size() > 1) {
                //в спектакле есть однофамильцы
                System.out.println("Найдено более одного актера для замены, замена не выполнена");
            } else {
                //никого не нашли
                System.out.println("Менять не есть кого");
            }
        } else {
            System.out.println("Такой актер уже есть в списке");
        }
    }

    private ArrayList<Actor> findActorsBySurname(String surName) {
        ArrayList<Actor> listActorsBySurname = new ArrayList<>();
        for (Actor actor : listOfActors) {
            if (actor.getSurname().equals(surName)) {
                listActorsBySurname.add(actor);
            }
        }
        return listActorsBySurname;
    }

    public Director getDirector() {
        return director;
    }
}
