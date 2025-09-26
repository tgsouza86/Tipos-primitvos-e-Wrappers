public class Main {

    public static void main(String[] args) {
        var user = new User("Joao", 20);
        printValue(user);
        System.out.println(user);

    }

    private static void printValue(User user) {
        user = new User("Maria", 33);
        System.out.println(user);
    }
}
