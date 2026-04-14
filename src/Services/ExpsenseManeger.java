package Services;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import entities.Expenses;
import entities.enums.Category;
import exceptions.BussinessExeceptions;

public class ExpsenseManeger {

	private List<Expenses> expenses = new ArrayList<>();
	
	public ExpsenseManeger() {
		
	}

	public ExpsenseManeger(List<Expenses> expense) {
		super();
		this.expenses = expense;
	}

	public List<Expenses> getExpense() {
		return expenses;
	}

	public void addExpenses (Expenses expess) {
		expenses.add(expess);
	}
	
	public void removeExpense (Expenses expess) {
		expenses.remove(expess);
	}
	
	public List<Expenses> Expense() {
		return expenses;
	}
	
	public double totalCalculation () {
		double valor = 0.0;
		for (Expenses d : expenses) {
			valor += d.getValor();
		}
		return valor;
	}
	
	public List<Expenses> filterCategory (Category category) {
		if (expenses.isEmpty()) {
			throw new BussinessExeceptions(" expenes empty ");
		}
		List<Expenses> filter = new ArrayList<Expenses>();
		
		 for (Expenses d : expenses) {
		        if (d.getCategory().equals(category)) {
		            filter.add(d);
		        }
		 }
		 return filter;
	}
	
	public List<Expenses> filterMonth (int month, int year) {
		
		List<Expenses> filter = new ArrayList<Expenses>();
		
		for (Expenses d : expenses) {
			int monthExpense = d.getData().getMonthValue();
			int yearExpense = d.getData().getYear();
			
			if (monthExpense == month && yearExpense == year) {
				filter.add(d);
			}
		}
		return filter;
	}
	
	public Category mostCategory() {
	    if (expenses.isEmpty()) {
	        throw new BussinessExeceptions(" No Expenses registred ");
	    }

	    Map<Category, Double> total = new HashMap<>();

	    for (Expenses d : expenses) {
	        Category category = d.getCategory();
	        double atualValor = total.getOrDefault(category, 0.0);
	        total.put(category, atualValor + d.getValor());
	    }

	    Category maior = null;
	    double maiorValor = 0.0;

	    for (Map.Entry<Category, Double> entry : total.entrySet()) {
	        if (entry.getValue() > maiorValor) {
	            maiorValor = entry.getValue();
	            maior = entry.getKey();
	        }
	    }

	    return maior;
	}
		
	public Map<Category, Double> totalCategory() {

	    Map<Category, Double> totais = new HashMap<>();

	    for (Expenses d : expenses) {

	        Category categoria = d.getCategory();

	        double valorAtual = totais.getOrDefault(categoria, 0.0);

	        totais.put(categoria, valorAtual + d.getValor());
	    }

	    return totais;
	}
	
	public void REMOvalid(Integer index) {
		if(getExpense().isEmpty()) {
			throw new BussinessExeceptions(" Theres no expense ");
		}
		if (index < 0 || index >= getExpense().size()) {
			throw new BussinessExeceptions(" Expense not found "); 
		}
	}

	@Override
	public String toString() {
	    return "ExpenseManager{" +
	            "expenses=" + expenses +
	            ", total=" + totalCalculation() +
	            '}';
	}

	
	
}