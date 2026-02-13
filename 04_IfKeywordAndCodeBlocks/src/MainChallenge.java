 public class MainChallenge {

    public static void main(String[] args) {

        boolean gameOver = true;
        int score = 800;
        int levelCompleted = 5;
        int bonus = 100;
//
//        int finalScore = score;

        int highScore = calculateScore(gameOver, score, levelCompleted, bonus);
        System.out.println("The hight score is " + highScore);

        score = 10000;
        levelCompleted = 8;
        bonus = 200;

        System.out.println("The next hight score is " +
                calculateScore(gameOver, score, levelCompleted, bonus));


//        calculateScore(true, 800, 5, 100);
//
//        calculateScore(true, 10000, 8, 200);
//
//        if (score < 5000 && score > 1000) {
//            System.out.println("Your score is grater than 1000");
//        } else if (score < 1000) {
//            System.out.println("Your score is less than 1000");
//        } else {
//            System.out.println("Got here");
//        }


//        int newScore = 10000;
//        int newlevelCompleted = 8;
//        int newBonus = 200;
//
//        int newFinalScore = newScore;
//
//        if (newGameOver == true) {
//            newFinalScore += (newlevelCompleted * newBonus);
//            System.out.println("Your fial score is " + newFinalScore);
//        }

//        score = 10000;
//        levelCompleted = 8;
//        bonus = 200;
//
//        finalScore = score;
//
//        if (gameOver == true) {
//            finalScore += (levelCompleted * bonus);
//            System.out.println("Your final score was " + finalScore);
//        }
    }

//    public static void calculateScore(boolean gameOver, int score, int levelCompleted, int bonus) {
//
//        int finalScore = score;
//
//        if (gameOver) {
//            finalScore += (levelCompleted * bonus);
//            finalScore += 1000;
//            System.out.println("Your final score was " + finalScore);
//        }
//    }


//     Method return type is a declared data for the data that
//     will be returned from the method

     public static int calculateScore(boolean gameOver, int score, int levelCompleted, int bonus) {

         int finalScore = score;

         if (gameOver) {
             finalScore += (levelCompleted * bonus);
             finalScore += 1000;
         }

         return finalScore;
     }


     public static boolean isTooYoung(int age) {
        boolean result = false;
        if (age < 21) {
            result = true;
        }
        return result;
     }

 }



