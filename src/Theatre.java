public class Theatre {

    public static void main(String[] args) {
        System.out.println("Поехали!");

        //Создать трёх актеров и двух режиссёров.
        Actor actor1 = new Actor("Иван", "Иванов", 178, Gender.MALE);
        Actor actor2 = new Actor("Петр", "Петров", 182, Gender.MALE);
        Actor actor3 = new Actor("Лиза", "Иванова", 158, Gender.FEMALE);

        Director director1 = new Director("Иван", "Иванов", 178, Gender.MALE);
        Director director2 = new Director("Петр", "Петров", 182, Gender.MALE);

        //Также создайте одного автора музыки и одного хореографа
        Person musicAuthor = new Person("Сидр", "Сидоров", 185, Gender.MALE);
        Person choreographer = new Person("Данила", "Бодров", 182, Gender.MALE);

        //Создать три спектакля: обычный, оперный и балет
        Show show = new Show("Обычное шоу", 120, director1);
        Opera opera = new Opera("Опера", 120, director1);
        opera.setLibrettoText("Это вот либретто для оперы");
        Ballet ballet = new Ballet("Балет", 120, director2);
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
        ballet.replaceActor(actor2, "Иванов");
        System.out.println("Список актеров балета");
        ballet.printListOfActors();

        //Попробуйте заменить в другом спектакле несуществующего актёра
        ballet.replaceActor(actor2, "Иванов");

        opera.getLibrettoText();
        ballet.getLibrettoText();

        //Для оперного и балетного спектакля выведите на экран текст либретто.
        System.out.println("Либретто для оперы");
        System.out.println(opera.getLibrettoText());

        System.out.println("Либретто для балета");
        System.out.println(ballet.getLibrettoText());

    }
}
