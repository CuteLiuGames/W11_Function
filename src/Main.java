//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.

import java.util.function.Function;

public class Main {
    public static void main(String[] args) {
         Function<Integer, Double> function = t -> t / 3.0;
         System.out.println(function.apply(12));
    }
}