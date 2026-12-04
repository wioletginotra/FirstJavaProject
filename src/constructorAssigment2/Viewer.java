package constructorAssigment2;

public class Viewer {

	String name;
	int age;
	Movie[] watchlist;

	Viewer(String name, int age, Movie[] watchlist) {
		this.name = name;
		this.age = age;
		this.watchlist = watchlist;
	}

	boolean canWatch(Movie m) {
		return age >= m.ageLimit;
	}

	void printWatchlist() {
		for (int i = 0; i < watchlist.length; i++) {
			System.out.println(watchlist[i].title + " |" + watchlist[i].minutes + "min" + " |" + watchlist[i].rating + "/10 |"
					+ watchlist[i].getAgeLabel() + " |" + (canWatch(watchlist[i]) ? "OK" : "BLOCKED"));
		}
	}

	int getWatchTime() {
		int totalMinutes = 0;
		for (int i = 0; i < watchlist.length; i++) {
			if (canWatch(watchlist[i])) {
				totalMinutes += watchlist[i].minutes;
			}
		}
		return totalMinutes;
	}

	int getBlockedCount() {
		int blockedCount = 0;
		for (int i = 0; i < watchlist.length; i++) {
			if (!canWatch(watchlist[i])) {
				blockedCount++;
			}
		}
		return blockedCount;
	}

	String getTopPick() {
		double bestRating = 0;
		String topPick = "None";
		for (int i = 0; i < watchlist.length; i++) {
			if (canWatch(watchlist[i])) {
				if (watchlist[i].rating > bestRating) {
					bestRating = watchlist[i].rating;
					topPick = watchlist[i].title;
				}
			}
		}

		return topPick;
	}

	String getPlan() {
		int watchTime = getWatchTime();
		if (watchTime >= 300) {
			return "Binge Marathon";
		} else if (watchTime >= 200) {
			return "Movie Night";
		} else if (watchTime > 0) {
			return "Chill Evening";
		}
		return "Nothing to watch";
	}
}
