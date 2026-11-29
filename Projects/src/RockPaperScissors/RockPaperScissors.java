package RockPaperScissors;

import java.util.Scanner;
import java.util.Random;

public abstract class RockPaperScissors {

	public static void main(String[] args) {
		Scanner scan = new Scanner(System.in);

		System.out.println("This is a Rock Paper Scissors Game, User enter their chouce and play against computer.");

		System.out.print("Enter Your choice (number only)\n 1 --> Rock\n 2 --> Paper\n 3 --> Scissors\n==> ");

		int user = scan.nextInt();
		int computer = generateRandomNumber();


		String userch = switch(user) {
		case 1 -> "Rock";
		case 2 -> "Paper";
		case 3 -> "Scisors";
		default -> "Invalid";
		};


		String computerch = switch(computer) {
		case 1 -> "Rock";
		case 2 -> "Paper";
		case 3 -> "Scisors";
		default -> "Invalid";
		};

		// check if user input is within range (only 1,2, and 3)

		if (user >= 1 && user <= 3) {
			if (user == 1 && computer == 2) {
				System.out.printf("You LOST!\nComputer WON! \n(you chose %s and Computer chose %s)", userch,
						computerch);
			} else if (user == 1 && computer == 3) {
				System.out.printf("You WON!\nComputer LOST! \n(you chose %s and Computer chose %s)", userch,
						computerch);
			} else if (user == 2 && computer == 1) {
				System.out.printf("You WON!\nComputer LOST! \n(you chose %s and Computer chose %s)", userch,
						computerch);
			} else if (user == 2 && computer == 3) {
				System.out.printf("You LOST!\nComputer WON! \n(you chose %s and Computer chose %s)", userch,
						computerch);
			} else if (user == 3 && computer == 1) {
				System.out.printf("You LOST!\nComputer WON! \n(you chose %s and Computer chose %s)", userch,
						computerch);
			} else if (user == 3 && computer == 2) {
				System.out.printf("You WON!\nComputer LOST! \n(you chose %s and Computer chose %s)", userch,
						computerch);
			} else {
				System.out.printf("Its a tie\nAs you and computer both chose %s", userch);
			}
		} else {
			System.out.println("Choose integer from the menu range only.\n only 1,2, and 3");
		}

	}

	public static int generateRandomNumber() {
		Random random = new Random();
		return random.nextInt(1, 4) + 1;
	}

}
