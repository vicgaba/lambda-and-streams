package ar.com.sistemasnea.lambdas;

public class Main {

    public static void main(String[] args) {

        Math multiply = (a, b) -> a * b;
        Math divide = new Math() {
            @Override
            public Double execute(Double a, Double b) {
                return a / b;
            }
        };

        System.out.println(multiply.execute(3.0, 4.0));
        System.out.println(divide.execute(12.0, 6.0));
        System.out.println(divide.sum(5.0, 7.0));
        System.out.println(divide.execute(600_000.0, 12_156.0));

    }
}

//600_000 / 12156