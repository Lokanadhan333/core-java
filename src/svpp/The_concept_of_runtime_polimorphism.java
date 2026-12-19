package svpp;

class Ani {

    void sound() {
        System.out.println("animal");
    }
}

class Do extends Ani {

    @Override
    void sound() {
        System.out.println("dog");
    }
}

class C extends Ani {

    @Override
    void sound() {
        System.out.println("cat");
    }
}

public class The_concept_of_runtime_polimorphism {

    public static void main(String[] args) {

        Ani a;

        a = new Do();
        a.sound();

        a = new C();
        a.sound();
    }
}