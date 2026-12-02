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

    /*в ТЗ рекомендовали Распечатать информацию о режиссёре спектакля. Нам нужно описание объекта класса в виде строки,
    поэтому есть смысл переопределить для этого метод toString, но если сделать так, то у разных объектов с одинаковым
    режиссером будет одинаковый toString, что странно */
    public Director getDirector() {
        return director;
    }

    public void printListOfActors() {
        String listActors = "";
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
        Actor newActor = findActorBySurname(surNameNewActor);
        if (newActor != null) {
            listOfActors.set(listOfActors.indexOf(actor), newActor);
        } else {
            System.out.println("Менять не есть кого");
        }
    }

    private Actor findActorBySurname(String surName) {
        for (Actor actor : listOfActors) {
            if (actor.getSurname().equals(surName)) {
                return actor;
            }
        }
        return null;
    }
}
