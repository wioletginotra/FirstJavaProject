package constructorAssigment2;

public class MovieReport {

	Movie[] movies = { new Movie("Robo Kid", 95, 7.5), new Movie("Ocean Quest", 100, 6.8),
			new Movie("Jungle Cup", 85, 6.5), new Movie("Space Pirates", 125, 7.9, 13),
			new Movie("Haunted Hostel", 110, 8.2, 16), new Movie("Midnight Heist", 130, 8.9, 18), new Movie() };

	Viewer liam = new Viewer("Liam", 12, new Movie[] { movies[0], movies[4], movies[1], movies[6] });
	Viewer zara = new Viewer("Zara", 16, new Movie[] { movies[5], movies[4], movies[3], movies[2] });
	Viewer omar = new Viewer("Omar", 25, new Movie[] { movies[5], movies[6] });
	Viewer mia = new Viewer("Mia", 8, new Movie[] { movies[5], movies[3] });

	Viewer[] viewers = { liam, zara, omar, mia };

	void viewersWatchList() {
		for (int i = 0; i < viewers.length; i++) {
			System.out.println("---" + viewers[i].name + "(age" + viewers[i].age + ")" + "---");

			System.out.println("========Summery=======");

			viewers[i].printWatchlist();

			int watchTime = viewers[i].getWatchTime();
			int hours = watchTime / 60;
			int minutes = watchTime % 60;

			System.out.println(
					"Watch time :" + hours + "h" + " " + minutes + "m | Blocked:" + viewers[i].getBlockedCount()
							+ " | Top Pick :" + viewers[i].getTopPick() + " | Plan :" + viewers[i].getPlan());

			System.out.println();
		}
	}

	void printSummery() {
		int highestWatchTime = 0;
		String topViewer = "None";

		int totalBlockedCount = 0;

		for (int i = 0; i < viewers.length; i++) {
			if (viewers[i].getWatchTime() > highestWatchTime) {
				highestWatchTime = viewers[i].getWatchTime();
				topViewer = viewers[i].name;
			}
			totalBlockedCount += viewers[i].getBlockedCount();
		}
		System.out.println("Most watch time :" + topViewer);
		System.out.println("Total blocked movies :" + totalBlockedCount);

	}
}
