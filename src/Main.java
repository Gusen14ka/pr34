interface Greeter {
    void greet(String name);

    // В случае вложения класса в интерфейс он по умолчанию становится static

    class CasualGreeter implements Greeter {
        @Override
        public void greet(String name) {
            System.out.println("Hi, " + name);
        }
    }

    class FormalGreeter implements Greeter {
        @Override
        public void greet(String name) {
            System.out.println("Good day, " + name);
        }
    }
}

public class Main {
    public static void main(String[] args) {
        Greeter casual = new Greeter.CasualGreeter();
        Greeter formal = new Greeter.FormalGreeter();

        casual.greet("Gleb");
        formal.greet("Gleb");
    }
}