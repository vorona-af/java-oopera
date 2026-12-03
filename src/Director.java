public class Director extends Person {
    private final int numberOfShows;

    public Director(String name, String surname, double height, Gender gender, int numberOfShows) {
        super(name, surname, gender);
        this.numberOfShows = numberOfShows;
    }

    @Override
    public String toString() {
        return "имя '" + getName() + '\'' +
                ", фамилия '" + getSurname() + '\'' +
                ", (количество постановок=" + numberOfShows + ')';
    }

}
