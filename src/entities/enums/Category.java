package entities.enums;

import exceptions.BussinessExeceptions;

public enum Category {
	FOOD,
	TRANSPORTATION,
	HOUSING,
	HEATH,
	LEISURE,
	EDUCATION,
	OTHER;
	
	public static Category fromString(String category) {
		for (Category c: Category.values()) {
			if (c.name().equalsIgnoreCase(category)) {
				return c;
			}
		}
		throw new BussinessExeceptions(" Invalid valor, because " + category + " is not allowed");
	}
}
