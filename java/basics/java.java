import java.util.Arrays;

public class java {

    public static void findNumber() {
        int[] num = {12, 45, 76, 87, 94, 23, 10};
        System.out.println(Arrays.toString(num) + "");

        int highest = num[0];
        int lowest = num[0];
        
        for (int i = 0; i < num.length; i++) {
                if (num[i] > highest) {
                    highest = num[i];
            }
        }
        System.out.println("Highets " + highest);

        for (int i = 0; i < num.length; i++) {
                if (num[i] < lowest) {
                    lowest = num[i];
            }
        }
        System.out.println("Lowest " + lowest);
        System.out.println();
    }

    public static void jaggedArray() {
        int[][] triangle = new int[3][];

        triangle[0] = new int[]{0};
        triangle[1] = new int[]{1, 2};
        triangle[2] = new int[]{3, 4, 5};

        for (int i = 0; i < triangle.length; i++) {
            for (int j = 0; j < triangle[i].length; j++) {
                System.out.print(triangle[i][j] + " ");
            }
            System.out.println();
        }
    }

    public static void main(String[] args) {
        java.findNumber();
        java.jaggedArray();
    }
}