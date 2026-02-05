package CH2;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.

public class Main {

    // creo una netodo che restituisce una nuova funzione che compone applicativamente
    // due funzioni
    public static Function<Integer, Integer> compose(
            final Function<Integer, Integer> f1,
            final Function<Integer, Integer> f2) {
        return arg -> f1.apply(f2.apply(arg));
    }

    static void main() {

        Function<Integer, Integer> triple =
                arg -> arg * 3;

        Function<Integer, Integer> square =
                arg -> arg * arg;

        // realizza applicativamente f1(f2(x)
        System.out.println(square.apply(triple.apply(2)));

        // restituisce una funzione composizione di due funzioni parametro e poi
        // la applica ad x
        System.out.println(compose(square, triple).apply(2));

    }

}