public class Main {
    public static void main(String[] args) {
        int days = 500;

        int years = days / 365;
        days = days % 365;

        int weeks = days / 7;
        days = days % 7;

        System.out.println(years + " " + weeks + " " + days);
    }
}