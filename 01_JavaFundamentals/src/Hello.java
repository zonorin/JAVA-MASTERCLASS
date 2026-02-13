public class Hello {

    public static void main(String[] args) {
        System.out.println("Hello, Norin");

        boolean isAlien = false;
        if (isAlien == false) {
            System.out.println("It is not an alien!");
            System.out.println("And I'm scared of aliens");
        }

        int topScore = 80;
        if (topScore < 100) {
            System.out.println("You got the high score!");
        }

        int secondTopScore= 95;
        if ((topScore > secondTopScore) && (topScore < 100)) {
            System.out.println("Greater than second top score and less than 100");
        }

        if ((topScore > 90) || (secondTopScore <= 90)) {
            System.out.println("Either or both of the condition are true");
        }

        int newValue = 50;
        if (newValue == 50) {
            System.out.println("This is true");
        }

        boolean isCar = false;
        if (!isCar) {
            System.out.println("This is not supposes to happen");
        }

        String makeOfCar = "Volkswagen";
        boolean isDomestic = makeOfCar == "Volkswagen" ? false : true;

        if (isDomestic) {
            System.out.println("This is domestic to our country");
        }

        String s = (isDomestic) ? "This car is domestic" : "This car is not domestic";
            System.out.println(s);

        int ageOfClient = 20;
        String ageText = (ageOfClient >= 18) ? "Over Eighteen" : "Still a kid";
            System.out.println("Our client is " + ageText);

        boolean isCat = false;
        if (!isCat) {
            System.out.println("This is a cat");
        }

        double myFirstValue = 20.00d;
        double mySecondValue = 80.00d;
        double myValueTotal = (myFirstValue + mySecondValue) * 100.00d;
            System.out.println("MyValueTotal = " + myValueTotal );

        double theRemainder = myValueTotal % 40.00d;
            System.out.println("theRemainder = " + theRemainder);

        boolean isNotRemainder = (theRemainder == 0) ? true : false;
            System.out.println("isNotRemainder = " + isNotRemainder);

        if (!isNotRemainder) {
            System.out.println("Got some remainders");
        }

    }
}
