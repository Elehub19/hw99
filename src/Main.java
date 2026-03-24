public class Main {


    public static void main(String[] args) {
        Author author1 = new Author("Александр ", "Пушкин");
        Author author2 =  new Author("Константин", "Паустовский");

        System.out.println("author1.firstName = " + author1.firstName);
        System.out.println("author1.lastName = " + author1.lastName);

        System.out.println("author2.firstName = " + author2.firstName);
        System.out.println("author2.lastName = " + author2.lastName);

        Book author2 = new Book("Константин Паустовский", "Золотая роза", 1955);
        System.out.println("author2.title = " + author2.getTitle());
        author2.setPublicYear(1956);
        System.out.println("author2.getPublication = " + author2.getPublicYear());

    }

}