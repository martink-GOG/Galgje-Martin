package galgje;

import java.util.ArrayList;
//import java.util.Random;
//import java.util.Scanner;

public class Galgje {

	public static void main(String[] args) {
		Helper helper = new Helper();
//		Scanner sc = new Scanner(System.in);
//		Random num = new Random();

//		String[] woorden = { "top", "kaas", "rood", "hoofd", "hoed", "glass", "bakker", "boek" };
//		String woord = woorden[num.nextInt(woorden.length)];

//		String[] letterVanWoord = new String[woord.length()];
//		String[] gerradenLetters = new String[letterVanWoord.length];
		ArrayList<String> geprobeerdenLetters = new ArrayList<>();
//		String feedback = "";
		String poging = "";
		int foutenPoging = 0;
//		boolean pogingGeldig = false;
//		String[] geldigenLetters = { "a", "b", "c", "d", "e", "f", "g", "h", "i", "j", "k", "l", "m", "n", "o", "p",
//				"q", "r", "s", "t", "x", "y", "z" };
//		int testing = 0;

//		woord radom generation
		helper.woordRandomGeneratie();
//			for testing
//		if(testing ==1) {System.out.println(woord);}
////			/for testing
//		for (int idx = 0; idx < woord.length(); idx = idx + 1) {
//			letterVanWoord[idx] = Character.toString(woord.charAt(idx));
//		}
//
//		for (int idx = 0; idx < letterVanWoord.length; idx = idx + 1) {
//			gerradenLetters[idx] = "*";
//
//		}

		do {
//user in put
			do {
//				tekenign van galgje om levens te laten zien
				helper.tekenignVanLevens(foutenPoging);

				System.out.println("je hebt " + foutenPoging + " fouten");
				System.out.println("vul in een letter");
				poging=helper.pogingVanSpeler(poging);
//				try {
//					do {
//						poging = sc.next();
//
//						poging = poging.toLowerCase();
//						for (String letter : geldigenLetters) {
//							if (poging.equalsIgnoreCase(letter)) {
//								pogingGeldig = true;
//								break;
//							} else {
//								pogingGeldig = false;
//
//							}
//						}
//						System.out.println("input is geen geldigen letter vul in een letter");
//					} while (pogingGeldig == false);
//				} catch (Exception e) {
//					System.out.println("fouten input");
//				}

				if (geprobeerdenLetters.contains(poging)) {
					foutenPoging = foutenPoging + 1;
				}

			} while (geprobeerdenLetters.contains(poging) && foutenPoging < 10);

			geprobeerdenLetters.add(poging);

//			controllen of letter goed is
			foutenPoging = helper.controllenOfLetterGoedIs(poging, foutenPoging);
//			winst controllen
			foutenPoging = helper.winstControlle(poging, foutenPoging);
//			feedback
			helper.feedbackVanPoging();

		} while (foutenPoging < 10);

		if (foutenPoging == 12) {
			System.out.println("je hebt gewonnen");
		} else {
			System.out.println(foutenPoging);
			helper.tekenignVanLevens(foutenPoging);
			System.out.println("je hebt verloren");
		}
//		sc.close();
	}

}
