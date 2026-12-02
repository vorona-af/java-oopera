public class Actor extends Person {
    private final double height;

    public Actor(String name, String surname, double height, Gender gender) {
        super(name, surname, gender);
        this.height = height;
    }

    @Override
    public String toString() {
        return "имя '" + getName() + '\'' +
                ", фамилия '" + getSurname() + '\'' +
                ", (рост=" + height + ')';
    }
}
