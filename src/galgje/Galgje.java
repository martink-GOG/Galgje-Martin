package galgje;

import java.util.ArrayList;

public class Galgje {

	public static void main(String[] args) {
		Helper helper = new Helper();

		ArrayList<String> geprobeerdenLetters = new ArrayList<>();

		String poging = "";
		int foutenPoging = 0;

//		woord radom generation
		helper.woordRandomGeneratie();

		do {
//user in put
			do {
//				tekenign van galgje om levens te laten zien
				helper.tekenignVanLevens(foutenPoging);

				System.out.println("je hebt " + foutenPoging + " fouten");
				System.out.println("vul in een letter");
				poging = helper.pogingVanSpeler();
//				

				if (geprobeerdenLetters.contains(poging)) {
					foutenPoging = foutenPoging + 1;
					helper.feedbackVanPoging();
				}
				

			} while (geprobeerdenLetters.contains(poging) && foutenPoging < 10);

			geprobeerdenLetters.add(poging);

//			controllen of letter goed is
			foutenPoging = helper.controllenOfLetterGoedIs(poging, foutenPoging);
//			winst controllen
			foutenPoging = helper.winstControlle(foutenPoging);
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

	}

}
