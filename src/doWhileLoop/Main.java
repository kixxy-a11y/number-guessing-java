package doWhileLoop;

import java.util.Scanner;
import java.util.Random;

public class Main {

	public static void main(String[] args) {

		Scanner s = new Scanner(System.in);
		Random rand = new Random();
		boolean play = true;
		int score = 0;
		
		while (play) {
			int secret = 0;
			int guess = 0;
			
			
			System.out.println("Enter Level(Easy/Medium/Difficult): ");
			String level = s.next();

			if(level.matches("[a-zA-Z]+")) {
				System.out.println("Accepted.");
			}else {
			    System.out.println("Numbers or symbols are not allowed.");
			}
			
			
			if(level.equalsIgnoreCase("easy")) {
				secret = rand.nextInt(50) + 1;
			}else if(level.equalsIgnoreCase("medium")) {
				secret = rand.nextInt(100) + 1;
			}else if(level.equalsIgnoreCase("difficult")){
				secret = rand.nextInt(200) + 1;
			}else {
				System.out.println("Enter a valid level.");
				continue;
			}
			
			System.out.println("Enter Attempts: ");
			int attempts = s.nextInt();
			
			do {
				System.out.println("Enter Guess: ");
				guess = s.nextInt();

				if (guess == secret) {
					System.out.println("Congrats, you nailed it!");
					score++;
					System.out.println("Your Score: " + score);
					break;
				} else {
					attempts--;
					System.out.println("Remaining attempts: " + attempts);

					if (guess > secret) {
						System.out.println("Too high.");
					} else {
						System.out.println("Too low");
					}

					if (attempts == 0) {
						System.out.println("Try Again next time, number was: " + secret);
						break;
					}
				}
			} while (attempts > 0);
			
			System.out.println("Want to try again Y/N?:");
			String choice = s.next();
			
			if (choice.equalsIgnoreCase("n")) {
				play = false;
				System.out.println("Final Score: " + score);
				System.out.println("Thanks for playing!");
			}

		}
		
		s.close();

	}
}
