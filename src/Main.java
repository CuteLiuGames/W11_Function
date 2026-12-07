//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.

import java.util.function.Function;

public class Main {
    public static void main(String[] args) {
         Function<Double, Double> divideFunction = t -> t / 3.0;
         Function<Double, Double> subtractFunction = t -> t - 2.0;
         System.out.println(divideFunction.andThen(subtractFunction).apply(12.0));
    }
}