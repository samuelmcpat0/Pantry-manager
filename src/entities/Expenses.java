package entities;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

import entities.enums.Category;
import exceptions.BussinessExeceptions;

public class Expenses {
	private String description;
	private Category category;
	private Double valor;
	private LocalDate data;
	private Userfinal finaluser;
	
	private static DateTimeFormatter DTF = DateTimeFormatter.ofPattern("dd/MM/yyyy");
	
	public Expenses() {
		
	}

	public Expenses(String description, Category category, Double valor, LocalDate data, Userfinal finaluser) {
		this.description = description;
		this.category = category;
		this.valor = valor;
		this.data = data;
		this.finaluser = finaluser;
	}

	public String getDescription() {
		return description;
	}

	public void setDescription(String description) {
		this.description = description;
	}

	public Category getCategory() {
		return category;
	}

	public void setCategory(Category category) {
		this.category = category;
	}

	public Double getValor() {
		return valor;
	}

	public void setValor(Double valor) {
		this.valor = valor;
	}

	public LocalDate getData() {
		return data;
	}

	public void setData(LocalDate data) {
		this.data = data;
	}

	public Userfinal getFinaluser() {
		return finaluser;
	}

	public void setFinaluser(Userfinal finaluser) {
		this.finaluser = finaluser;
	}
	
	public static void validarDES(String description) {

	    if (description == null || description.isEmpty()) {
	    	throw new BussinessExeceptions(" empty description ");
	    }
	    if (description.length() >= 200 ) {
	    	throw new BussinessExeceptions(" need less that 200 characters ");
	    }

	}
	
	public static void validarVAL(Double valor) {
		if (valor <= 0) {
			throw new BussinessExeceptions(" valor ");
		}
			
	}
	
	public static void validarDATA(LocalDate data) {
		if (data == null) {
			throw new BussinessExeceptions(" data is null ");
		}
		if (data.isAfter(LocalDate.now())) {
			throw new BussinessExeceptions(" can't be future datas ");
		}
		
	}
	public void update (String newDescription, double newValor, Category newCategory, LocalDate newData) {
		this.data = newData;
		this.description = newDescription;
		this.valor = newValor;
		this.category = newCategory;
	}
	

	
	@Override
	public String toString() {
	    return String.format("Expense: %s [%s] | Value: %.2f | Date: %s | User: %s", 
	                         description, category, valor, data.format(DTF), finaluser);
	}


	
	

}
