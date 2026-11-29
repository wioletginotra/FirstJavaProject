package batteryCheckApp;

public class Phone {

	String brand;
	int battery;
	App[] apps;

	Phone(String brand, int battery, App[] apps) {
		this.brand = brand;
		this.battery = battery;
		this.apps = apps;
	}

	// Overloaded constructor , constructor chaining
	// This constructor receives three values and initializes all three instance
	// variables.
	// This constructor receives only two values, but it supplies the missing
	// battery value itself (100)
	// and calls the first constructor.
	// Both constructors work on the same object
	// Constructor chaining does not create a second object.

	Phone(String brand, App[] apps) {
		this(brand, 100, apps);
	}

	int getTotalUsage() {
		int totalUsage = 0;
		for (int i = 0; i < apps.length; i++) {
			totalUsage += apps[i].usage;
		}
		return totalUsage;
	}

	int getRemainingBattery() {
		int totalUsage = getTotalUsage();
		int batteryLeft = battery - totalUsage;
		if (batteryLeft < 0) {
			return 0;
		}
		return batteryLeft;
	}

	String getStatus() {
		int batteryLeft = getRemainingBattery();
		if (batteryLeft >= 50) {
			return "Good";
		} else if (batteryLeft >= 20) {
			return "Medium";
		} else if (batteryLeft > 0) {
			return "Low";
		} else {
			return "Dead";
		}
	}

	// to get the data we need to access local variable of app[] object by
	// .variableName
	// Current object = variableName
	// Another object = object.variableName
	// Another object inside an array = array[i].variableName

	String getHeaviestApp() {
		int highestUsage = apps[0].usage;
		String heaviestApp = apps[0].name;

		for (int i = 1; i < apps.length; i++) {
			if (apps[i].usage > highestUsage) {
				highestUsage = apps[i].usage;
				heaviestApp = apps[i].name;
			}
		}
		return heaviestApp;
	}

	String getAdvice() {
		int batteryLeft = getRemainingBattery();
		return batteryLeft < 20 ? "Charge Now!" : "No need to charge";
	}
}
