public class Main {

    public static void main(String[] args) {
        double kilometers = (100 * 1.609344);

        int highScore = 50;
        if (highScore > 25) {
            highScore = 100 + highScore;        // add bonus points
            System.out.println("highScore = " + highScore);
        }

        int health = 100;
        if ((health  < 25) && (highScore > 100)) {
            highScore = highScore - 1000;
        }
    }
}
