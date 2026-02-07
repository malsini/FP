package CH2;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.

public class Main {

    // creo una netodo che restituisce una nuova funzione che compone applicativamente
    // due funzioni
    public static Function<Integer, Integer> compose(
            final Function<Integer, Integer> f1,
            final Function<Integer, Integer> f2) {
        return x -> f1.apply(f2.apply(x));
    }

    static void main() {

        Function<Integer, Integer> triple =
                x -> x * 3;

        Function<Integer, Integer> square =
                x -> x * x;

        // realizza applicativamente f1(f2(x)
        System.out.println(square.apply(triple.apply(2)));

        // restituisce una funzione composizione di due funzioni parametro e poi
        // la applica ad x
        System.out.println(compose(square, triple).apply(2));

        Function<Integer, Function<Integer, Integer>> add =
                x -> y-> x + y;

        System.out.println(add.apply(2).apply(3));

        Function<Integer, Function<Integer, Integer>> mult =
                x -> y-> x * y;

        System.out.println(mult.apply(2).apply(3));

        Function<Float, Function<Float, Function<Float, Float>>> mediaTreNumeri =
                 x -> y-> z -> (x+y+z) / 3.0f;

        System.out.println(mediaTreNumeri.apply(2.0f).apply(3.1f).apply(4.2f));


        Function< Function<Integer, Integer>, // OUT
        /* due param funzioni IN*/
                Function<Function<Integer, Integer>, Function<Integer, Integer>>> compose1 =
                x -> y-> z -> x.apply(y.apply(z));

        //System.out.println(compose1(triple, square).apply(2));

    }

}