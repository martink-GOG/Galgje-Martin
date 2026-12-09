package galgje;

public class Galgje {

	public static void main(String[] args) {
		Helper helper = new Helper();

//		ArrayList<String> geprobeerdenLetters = new ArrayList<>();
//
//		String poging = "";
		int foutenPoging = 0;

//		woord radom generation
		helper.woordRandomGeneratie();

		do {
			helper.feedbackVanPoging();
			foutenPoging = helper.isPogingAllGeprobeert(foutenPoging);

//user in put
//			do {
////				tekenign van galgje om levens te laten zien
//				helper.tekenignVanLevens(foutenPoging);
//
//				System.out.println("je hebt " + foutenPoging + " fouten");
//				System.out.println("vul in een letter");
//				poging = helper.pogingVanSpeler();
////				
//
//				if (geprobeerdenLetters.contains(poging)) {
//					foutenPoging = foutenPoging + 1;
//					helper.feedbackVanPoging();
//				}
//				
//
//			} while (geprobeerdenLetters.contains(poging) && foutenPoging < 10);
//
//			geprobeerdenLetters.add(poging);

//			controllen of letter goed is
			foutenPoging = helper.controllenOfLetterGoedIs(foutenPoging);
//			winst controllen
			foutenPoging = helper.winstControlle(foutenPoging);
//			feedback

		} while (foutenPoging < 10);
		helper.eindControllen(foutenPoging);
//		if (foutenPoging == 12) {
//			System.out.println("je hebt gewonnen");
//		} else {
//			helper.tekenignVanLevens(foutenPoging);
//			System.out.println("je hebt verloren");
//		}

	}

}
