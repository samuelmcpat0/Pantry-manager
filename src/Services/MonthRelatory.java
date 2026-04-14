package Services;

import java.util.List;
import java.util.Map;

import entities.Expenses;
import entities.enums.Category;

public class MonthRelatory {
	private Integer month;
	private Integer year;
	private Double total;
	private Category mostCategory;
	private Double daileyAvarage;
	
	private Map<Category, Double> distribuicao;
	
	private List<Expenses> expenses;
	
	public MonthRelatory() {
		
	}

	public MonthRelatory(Integer month, Integer year, List<Expenses> expenses) {
		this.month = month;
		this.year = year;
		this.expenses = expenses;
	}



	public Integer getMonth() {
		return month;
	}

	public void setMonth(Integer month) {
		this.month = month;
	}

	public Integer getYear() {
		return year;
	}

	public void setYear(Integer year) {
		this.year = year;
	}

	public void setTotal(Double total) {
		this.total = total;
	}

	public Category getMostCategory() {
		return mostCategory;
	}

	public void setMostCategory(Category mostCategory) {
		this.mostCategory = mostCategory;
	}

	public Double getDaileyAvarage() {
		return daileyAvarage;
	}

	public void setDaileyAvarage(Double daileyAvarage) {
		this.daileyAvarage = daileyAvarage;
	}

	public Map<Category, Double> getDistribuicao() {
		return distribuicao;
	}

	public void setDistribuicao(Map<Category, Double> distribuicao) {
		this.distribuicao = distribuicao;
	}
	
	public void gerar() {

	    if (expenses == null || expenses.isEmpty()) {
	        total = 0.0;
	        distribuicao = new java.util.HashMap<>();
	        mostCategory = null;
	        daileyAvarage = 0.0;
	        return;
	    }

	    total = 0.0;
	    distribuicao = new java.util.HashMap<>();

	    for (Expenses d : expenses) {
	        total += d.getValor();

	        Category cat = d.getCategory();
	        double valorAtual = distribuicao.getOrDefault(cat, 0.0);
	        distribuicao.put(cat, valorAtual + d.getValor());
	    }

	    mostCategory = null;
	    double maiorValor = Double.MIN_VALUE;

	    for (Map.Entry<Category, Double> entry : distribuicao.entrySet()) {
	        if (entry.getValue() > maiorValor) {
	            maiorValor = entry.getValue();
	            mostCategory = entry.getKey();
	        }
	    }

	    java.time.YearMonth ym = java.time.YearMonth.of(year, month);
	    int diasNoMes = ym.lengthOfMonth();

	    daileyAvarage = total / diasNoMes;
	}

    public double getTotal() {
        return total;
    }
}
