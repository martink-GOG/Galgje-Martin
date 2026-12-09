package galgje;

import java.util.ArrayList;
import java.util.Random;
import java.util.Scanner;

public class Helper extends Galgje {
	Random num = new Random();
	Scanner sc = new Scanner(System.in);

	private String[] tekening = { " ", " ", " ", " ", " ", " ", " ", "----------------" };

	private String[] woorden = { "top", "kaas", "rood", "hoofd", "hoed", "glass", "bakker", "boek" };
	private String woord = woorden[num.nextInt(woorden.length)];

	private String[] letterVanWoord = new String[woord.length()];
	private String[] gerradenLetters = new String[letterVanWoord.length];
	private String feedback = "";
	private String poging;
	private String[] geldigenLetters = { "a", "b", "c", "d", "e", "f", "g", "h", "i", "j", "k", "l", "m", "n", "o", "p",
			"q", "r", "s", "t", "u", "v", "w", "x", "y", "z" };
	private boolean testing = false;

	private ArrayList<String> geprobeerdenLetters = new ArrayList<>();


	/**
	 * in dezen functie wordt een woordt gekozen om te raden voor galgje
	 */
	public void woordRandomGeneratie() {
//		woord radom generation
//		for testing
		if (testing) {
			System.out.println(woord);
		}
//		/for testing
		for (int idx = 0; idx < woord.length(); idx = idx + 1) {
			letterVanWoord[idx] = Character.toString(woord.charAt(idx));
		}

		for (int idx = 0; idx < letterVanWoord.length; idx = idx + 1) {
			gerradenLetters[idx] = "*";

		}
	}

	/**
	 * dezen functie print een tekening in consol de tekening wordt aangepast door
	 * het verhoogen van foutenPoging tot 10
	 * 
	 * @param foutenPoging kan een waarden van 1 t/m 10 gebruiken om de tekening aan
	 *                     te passen
	 */
	public void tekenignVanLevens(int foutenPoging) {

		switch (foutenPoging) {
		case 10:
			tekening[5] = "   |	/\\";
			break;
		case 9:
			tekening[5] = "   |	/";
			break;
		case 8:
			tekening[4] = "   |    []";
			break;
		case 7:
			tekening[3] = "   |   \\()/";
			break;
		case 6:
			tekening[3] = "   |   \\()";
			break;
		case 5:
			tekening[3] = "   |    ()";
			break;
		case 4:
			tekening[1] = "   | /  |";
			tekening[2] = "   |/   |";
			break;
		case 3:
			tekening[0] = "   ________";
			break;
		case 2:
			tekening[1] = "   | /";
			tekening[2] = "   |/	";
			break;
		case 1:
			tekening[1] = "   |";
			tekening[2] = "   |";
			tekening[3] = "   |";
			tekening[4] = "   |";
			tekening[5] = "   |";
			tekening[6] = "   |";
			break;
		default:
			;
		}

		for (int idx = 0; idx < tekening.length; idx++) {
			System.out.println(tekening[idx]);
		}
		System.out.println("je hebt " + foutenPoging + " fouten");

	}

	/**
	 * in dezen functie vraag ik een letter van het alfabet dit geeft de gebruker as
	 * user input als user input geen geldig letter van het alfabet is dan vraagtie
	 * op nieuw user input
	 * 
	 * @return poging dit is een geldigen letter van het alfabet
	 */
	private String pogingVanSpeler() {
		
		boolean pogingGeldig = false;
//		try {
			do {

				poging = sc.next();

				poging = poging.toLowerCase();
				pogingGeldig=isPogingGeldig(poging);
//				for (String letter : geldigenLetters) {
//					if (poging.equalsIgnoreCase(letter)) {
//						pogingGeldig = true;
//						break;
//					} else {
//						pogingGeldig = false;
//
//					}
//				}
				if (pogingGeldig == false) {
					System.out.println("input is geen geldigen letter vul in een letter");
				}

			} while (pogingGeldig == false);
//		} catch (Exception e) {
//			System.out.println("fouten input");
//		}
		return poging;
	}
	private boolean isPogingGeldig(String poging) {
		boolean pogingGeldig = false;
		for (String letter : geldigenLetters) {
			if (poging.equalsIgnoreCase(letter)) {
				pogingGeldig = true;
				break;
			} else {
				pogingGeldig = false;

			}
		}
		return pogingGeldig;
		
	}
	public int isPogingAllGeprobeert(int foutenPoging) {
		
		do {
//			tekenign van galgje om levens te laten zien
			tekenignVanLevens(foutenPoging);

//			System.out.println("je hebt " + foutenPoging + " fouten");
			System.out.println("vul in een letter");
			poging = pogingVanSpeler();
//			

			if (geprobeerdenLetters.contains(poging)) {
				foutenPoging = foutenPogingTeller(foutenPoging);
				feedbackVanPoging();
			}
			

		} while (geprobeerdenLetters.contains(poging) && foutenPoging < 10);

		geprobeerdenLetters.add(poging);
		return foutenPoging;
	}
	private int foutenPogingTeller(int foutenPoging) {
		if(foutenPoging<10) {foutenPoging=foutenPoging+1;
			}
		return foutenPoging;
		}
		

	/**
	 * in dezen functie wordt er gecontrollerd of het letter dat gebruiker heeft in
	 * gevuld in het woord zit
	 * 
	 * @param poging       dit is de geraden letter van de user
	 * @param foutenPoging dit houd bij hoe vaak de user een fouten poging heeft
	 *                     gedaan
	 * @return return foutenPoging met de niuewen waarden
	 */

	public int controllenOfLetterGoedIs(int foutenPoging) {
		boolean zitLetterInWoord = false;
		for (int idx = 0; idx < letterVanWoord.length; idx = idx + 1) {
			if (letterVanWoord[idx].equals(poging)) {
				zitLetterInWoord = true;
			}
		}

		if (zitLetterInWoord) {
			for (int idx = 0; idx < letterVanWoord.length; idx = idx + 1) {
				if (letterVanWoord[idx].equals(poging)) {
					gerradenLetters[idx] = poging;
				}
			}
		} else {
			foutenPoging = foutenPogingTeller(foutenPoging);
		}
		return foutenPoging;

	}

	/**
	 * in dezen functie wordt er gekeken of je gewonnen hebt
	 * 
	 * @param foutenPoging dit is hoe veel fouten poging er al zijn
	 * @return foutenpoging als je gewonnen hebt returnt hij 12 dan wordt je
	 */

	public int winstControlle(int foutenPoging) {
		int controle = 0;
		for (int idx = 0; idx < letterVanWoord.length; idx = idx + 1) {
			if (gerradenLetters[idx].equals(letterVanWoord[idx])) {
				controle = controle + 1;
			}
		}

		if (controle == letterVanWoord.length) {
			foutenPoging = 12;
		} else {
			controle = 0;
		}
		return foutenPoging;
	}

	public void feedbackVanPoging() {
		feedback = "";
		for (int idx = 0; idx < letterVanWoord.length; idx = idx + 1) {
			feedback = feedback + gerradenLetters[idx];
		}
		System.out.println(feedback);
	}
	public void eindControllen(int foutenPoging) {
		if (foutenPoging == 12) {
			System.out.println("je hebt gewonnen");
		} else {
			tekenignVanLevens(foutenPoging);
			System.out.println("je hebt verloren");
		}
	}
}
