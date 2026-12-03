public class Theatre {

    public static void main(String[] args) {
        System.out.println("Поехали!");

        //Создать трёх актеров и двух режиссёров.
        Actor actor1 = new Actor("Иван", "Иванов", 178, Gender.MALE);
        Actor actor2 = new Actor("Петр", "Петров", 182, Gender.MALE);
        Actor actor3 = new Actor("Лиза", "Иванова", 158, Gender.FEMALE);

        Director director1 = new Director("Иван", "Иванов", 178, Gender.MALE, 10);
        Director director2 = new Director("Петр", "Петров", 182, Gender.MALE, 15);

        //Также создайте одного автора музыки и одного хореографа
        Person musicAuthor = new Person("Сидр", "Сидоров", Gender.MALE);
        Person choreographer = new Person("Данила", "Бодров", Gender.MALE);

        //Создать три спектакля: обычный, оперный и балет
        Show show = new Show("Обычное шоу", 120, director1);
        Opera opera = new Opera("Опера", 120, director1, musicAuthor);
        opera.setLibrettoText("Это вот либретто для оперы");
        Ballet ballet = new Ballet("Балет", 120, director2, choreographer, musicAuthor);
        ballet.setLibrettoText("Это вот либретто для балета");

        //Распределить актёров по спектаклям.
        show.addActor(actor1);
        show.addActor(actor2);
        show.addActor(actor3);

        opera.addActor(actor1);
        opera.addActor(actor2);
        opera.addActor(actor3);

        ballet.addActor(actor2);
        ballet.addActor(actor3);

        //Для каждого спектакля выведите на экран список актёров.
        System.out.println("Список актеров обычного шоу");
        show.printListOfActors();
        System.out.println("Список актеров оперы");
        opera.printListOfActors();
        System.out.println("Список актеров балета");
        ballet.printListOfActors();

        //Замените актёра в одном из спектаклей на актёра из другого спектакля
        System.out.println("Меняем Иванову на Иванова");
        ballet.replaceActor(actor1, "Иванова");
        System.out.println("Список актеров балета");
        ballet.printListOfActors();

        System.out.println("Меняем Иванова на Петрова");
        ballet.replaceActor(actor1, "Иванов");
        System.out.println("Список актеров балета");
        ballet.printListOfActors();

        //Попробуйте заменить в другом спектакле несуществующего актёра
        ballet.replaceActor(actor2, "Иванова");

        //Для оперного и балетного спектакля выведите на экран текст либретто.
        System.out.println("Либретто для оперы");
        opera.printLibrettoText();

        System.out.println("Либретто для балета");
        ballet.printLibrettoText();

        System.out.println("Режисер для балета");
        System.out.println(ballet.getDirector());

    }
}
