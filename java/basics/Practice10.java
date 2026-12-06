public class Practice10 {

    public static int numberCompare(int a, int b) {
        
        if (a > b) {
            return a;
        } else {
            return b;
        }
    }

    public static double celsiusToFahrenheit(double c) {
        return (c * 1.8) + 32;
    }

    public static double fahrenheitToCelsius(double f) {
        return (f - 32) / 1.8;
    }

    public static void main(String[] args) {
        System.out.println(numberCompare(7, 5));

        System.out.printf("%.2f%n", celsiusToFahrenheit(12));
        System.out.printf("%.2f%n", fahrenheitToCelsius(76));
    }
}
