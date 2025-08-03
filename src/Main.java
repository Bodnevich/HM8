import java.util.Arrays;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        System.out.println("Задача 1.1");

        int[] weight = new int [] {1, 2, 3};
        System.out.println(weight[0]);
        System.out.println(weight[1]);
        System.out.println(weight[2]);

        System.out.println("Задача 1.2");

        double[] weightNew = new double[] {1.57d, 7.654d, 9.986d};
        System.out.println(weightNew[0]);
        System.out.println(weightNew[1]);
        System.out.println(weightNew[2]);

        System.out.println("Задача 1.3");

        boolean [] index = new boolean[] {false, true, false};
        System.out.println(index[0]);
        System.out.println(index[1]);
        System.out.println(index[2]);

        System.out.println("Задача 2");
        for (int i = 0; i < weight.length; i++) {
            if (i > 0) {
                System.out.print(", ");
            }
            System.out.print(weight[i]);
        }
        System.out.println(" ");
        for (int i = 0; i < weightNew.length; i++) {
            if (i > 0) {
                System.out.print(", ");
            }
            System.out.print(weightNew[i]);
        }
        System.out.println(" ");
        for (int i = 0; i < index.length; i++) {
            if (i > 0) {
                System.out.print(", ");
            }
            System.out.print(index[i]);
        }

        System.out.println();

        System.out.println("Задача 3");

        for (int i = weight.length - 1; i >= 0; i--) {
            System.out.print(weight[i]);
            if (i > 0) {
                System.out.print(", ");
            }
        }
        System.out.println();
        for (int i = weightNew.length - 1; i >= 0; i--) {
            System.out.print(weightNew[i]);
            if (i > 0) {
                System.out.print(", ");
            }
        }
        System.out.println();
        for (int i = index.length - 1; i >= 0; i--) {
            System.out.print(index[i]);
            if (i > 0) {
                System.out.print(", ");
            }
        }
        System.out.println();

        System.out.println("Задача 4");

        for (int i = 0; i < weight.length; i++) {
            if (weight[i] % 2 == 0) {
            } else {
                weight[i] += 1;
            }
        }
        System.out.println(Arrays.toString(weight));
    }
}