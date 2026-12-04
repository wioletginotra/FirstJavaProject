package constructorAssigment2;

public class Movie {

	String title;
	int minutes;
	double rating;
	int ageLimit;

	Movie(String title, int minutes, double rating, int ageLimit) {
		this.title = title;
		this.minutes = minutes;
		this.rating = rating;
		this.ageLimit = ageLimit;
	}

	Movie(String title, int minutes, double rating) {
		this(title, minutes, rating, 0);
	}

	Movie() {
		this("Surprise Movie", 60, 5.0, 0);
	}

	String getAgeLabel() {
		return ageLimit == 0 ? "All ages" : ageLimit + "+";
	}
}