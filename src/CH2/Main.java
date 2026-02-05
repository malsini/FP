package CH2;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.

public class Main {

    // creo una netodo che restituisce una nuova funzione che compone applicativamente
    // due funzioni
    public static Function compose(final Function f1, final Function f2) {
        return new Function() {
            public int apply(int arg) {
                return f1.apply(f2.apply(arg));
            }
        };
    }

    static void main() {

        Function triple = new Function() {
            public int apply(int arg) {
                return arg * 3;
            }
        };

        Function square = new Function() {
            public int apply(int arg) {
                return arg * arg;
            }
        };

        // realizza applicativamente f1(f2(x)
        System.out.println(square.apply(triple.apply(2)));

        // restituisce una funzione composizione di due funzioni parametro e poi
        // la applica ad x
        System.out.println(compose(square, triple).apply(2));

    }

}