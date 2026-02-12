// Q.5

interface Greeting {
    void sayHello();
}
public class GreetingDemo {
    public static void main(String[] args) {
        Greeting greet = new Greeting() {
            @Override
            public void sayHello() {
                System.out.println("Hello! Welcome to Java Anonymous Inner Classes.");
            }
        };
        greet.sayHello();
    }
}

