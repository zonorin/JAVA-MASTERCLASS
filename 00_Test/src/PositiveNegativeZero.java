public class PositiveNegativeZero {

    public static void main(String[] args) {

        checkNumber(-14);
    }

    public static void checkNumber(int number) {

//        if (number > 0) {
//            System.out.println("positive");
//        } else if (number < 0) {
//            System.out.println("negative");
//        } else {
//            System.out.println("zero");
//        }

        // another method the same

        System.out.println((number > 0) ? "positive" : ((number < 0) ? "negative" : "zero"));
    }
}
