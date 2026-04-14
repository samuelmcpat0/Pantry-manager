package entities;

import entities.enums.User;

public class Userfinal {
	private String name;
	private User usuario;
	
	public Userfinal() {
	}

	public Userfinal(String name, User usuario) {
		this.name = name;
		this.usuario = usuario;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public User getUsuario() {
		return usuario;
	}

	public void setUsuario(User usuario) {
		this.usuario = usuario;
	}
	

	@Override
	public String toString() {
		return "Userfinal [name=" + name + ", usuario=" + usuario + "]";
	}
	
	

}
