package galgje;

public class Helper extends Galgje {
//	 private String[] tekening = new String[8];
	private String[] tekening = { " ", " ", " ", " ", " ", " ", " ", "----------------" };
	Helper helper = new Helper();
//	 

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

	public int controllenOfLetterGoedIs(String poging, String[] letterVanWoord, String[] gerradenLetters,
			int foutenPoging) {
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

	public int winstControlle(String poging, String[] letterVanWoord, String[] gerradenLetters, int foutenPoging) {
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

	public void feedbackVanPoging(String feedback, String[] letterVanWoord, String[] gerradenLetters) {
		feedback = "";
		for (int idx = 0; idx < letterVanWoord.length; idx = idx + 1) {
			feedback = feedback + gerradenLetters[idx];
		}
		System.out.println(feedback);
	}

	public void endmessage(int foutenPoging) {
		if (foutenPoging == 12) {
			System.out.println("je hebt gewonnen");
		} else {
			System.out.println(foutenPoging);
			helper.tekenignVanLevens(foutenPoging);
			System.out.println("je hebt verloren");
		}
	}

}
