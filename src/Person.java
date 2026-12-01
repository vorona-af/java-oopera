import java.util.Objects;

public class Person {
    private String name;
    private String surname;
    double height;
    Gender gender;

    public Person(String name, String surname, double height, Gender gender) {
        this.name = name;
        this.surname = surname;
        this.height = height;
        this.gender = gender;
    }


    @Override
    public String toString() {
        return "имя '" + name + '\'' +
                ", фамилия '" + surname + '\'' +
                ", (рост=" + height + ')';
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Person person = (Person) o;
        return Double.compare(height, person.height) == 0 &&
                Objects.equals(name, person.name) &&
                Objects.equals(surname, person.surname) &&
                gender == person.gender;
    }

    @Override
    public int hashCode() {
        return Objects.hash(name, surname, height, gender);
    }

    public String getSurname() {
        return surname;
    }
}
