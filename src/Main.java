public class Main {
    public static void main(String[] args) {
        double balance = 5000;
        double rate = 0.17;
        double interestOneMonth = balance * rate / 12;
        double interestTwoMonths = interestOneMonth * 2;

        System.out.println(interestOneMonth);
        System.out.println(interestTwoMonths);
    }
}