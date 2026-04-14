package entities.enums;

import exceptions.BussinessExeceptions;

public enum User {
	FAMILY,
	PERSONAL;
	
	public static User fromString(String Valor) {
		for (User u: User.values()) {
			if (u.name().equalsIgnoreCase(Valor)) {
				return u;
			}
		}
		throw new BussinessExeceptions(" Invalid valor, because " + Valor + " is not allowed");
	}
}
