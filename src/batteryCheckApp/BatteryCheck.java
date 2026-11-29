package batteryCheckApp;

public class BatteryCheck {

	public static void main(String[] args) {

		// new creates new object of App array
//		
//		App[] samSungApps = { new App ("WhatsApp", 10),
//				new App("YouTube", 25),
//				new App("Instagram" , 15),
//				new App()};

		// new App[] — creates an array in phone phone object samsung
		// new App("WhatsApp", 10) — creates an object of App array

		Phone samsung = new Phone("Samsung", 90,
				new App[] { new App("WhatsApp", 10), new App("YouTube", 25), new App("Instagram", 15), new App() });

		Phone iPhone = new Phone("iPhone",
				new App[] { new App("TikTok", 40), new App("Camera", 20), new App("Maps", 25), new App() });

		Phone pixel = new Phone("Pixel", 40,
				new App[] { new App("Spotify", 15), new App("Chrome", 20), new App(), new App("Snapchat", 10) });

		// create array of Phone object and instantiate them

		Phone[] phones = { samsung, iPhone, pixel };

		String brand;
		int startingBattery;
		int totalUsage;
		int batteryLeft;
		String status;
		String heaviestApp;
		String advice;

		for (int i = 0; i < phones.length; i++) {
			brand = phones[i].brand;
			startingBattery = phones[i].battery;
			totalUsage = phones[i].getTotalUsage();
			batteryLeft = phones[i].getRemainingBattery();
			status = phones[i].getStatus();
			heaviestApp = phones[i].getHeaviestApp();
			advice = phones[i].getAdvice();

			System.out
					.println(brand + " | Start: " + startingBattery + "%" + " | Used: " + totalUsage + "%" + " | Left: "
							+ batteryLeft + "%" + " | " + status + " | Heaviest app: " + heaviestApp + " | " + advice);

		}

		// Find the phone with the most battery left
		// arrayVariable[i].variable name to access the variable in another class
		// reminder : to swap the variables must check the stored values in variables

		int highestBattery = phones[0].getRemainingBattery();
		String bestPhone = phones[0].brand;

		for (int i = 1; i < phones.length; i++) {
			batteryLeft = phones[i].getRemainingBattery();
			if (batteryLeft > highestBattery) {
				highestBattery = batteryLeft;
				bestPhone = phones[i].brand;
			}
		}
		System.out.println("Phone with most battery left: " + bestPhone);
	}

}
