import CH2.Function;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
void main() {

    Function triple = new Function() {
        public int apply(int arg) {
            return arg * 3 ;
        }
    };

    System.out.println(triple.apply(2));

}
