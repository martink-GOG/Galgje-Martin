package galgje;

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
	
	private String[] geldigenLetters = { "a", "b", "c", "d", "e", "f", "g", "h", "i", "j", "k", "l", "m", "n", "o", "p",
			"q", "r", "s", "t", "x", "y", "z" };
	public boolean testing = true;

//	
//	 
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

	}
	
	public String pogingVanSpeler(String poging) {
		boolean pogingGeldig = false;
		try {
			do {
				
				poging = sc.next();

				poging = poging.toLowerCase();
				for (String letter : geldigenLetters) {
					if (poging.equalsIgnoreCase(letter)) {
						pogingGeldig = true;
						break;
					} else {
						pogingGeldig = false;

					}
				}
				if(pogingGeldig == false) {
					System.out.println("input is geen geldigen letter vul in een letter");
				}
				
			} while (pogingGeldig == false);
		} catch (Exception e) {
			System.out.println("fouten input");
		}
		return poging;
	}

	public int controllenOfLetterGoedIs(String poging, int foutenPoging) {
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
			foutenPoging = foutenPoging + 1;
		}
		return foutenPoging;

	}

	public int winstControlle(String poging, int foutenPoging) {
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

}
