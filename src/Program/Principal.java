package Program;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Scanner;

import Services.ExpsenseManeger;
import Services.MonthRelatory;
import entities.Expenses;
import entities.Userfinal;
import entities.enums.Category;
import entities.enums.User;
import exceptions.BussinessExeceptions;

public class Principal {

	public static void main(String[] args) {
		
		ExpsenseManeger maneger = new ExpsenseManeger();
		Expenses expenses = null;
		Userfinal userfinal;
		
		DateTimeFormatter DTF = DateTimeFormatter.ofPattern("dd/MM/yyyy");
		Locale.setDefault(Locale.US);
		
		Scanner sc = new Scanner(System.in);
		
		int option = 0;
		
		while (true) {
			System.out.println("\nWhat would you like to access?");
			System.out.println("1 - Add expense");
			System.out.println("2 - Update");
			System.out.println("3 - Remove expense");
			System.out.println("4 - View all");
			System.out.println("5 - Total expenses");
			System.out.println("6 - Top category");
			System.out.println("7 - Filter by category");
			System.out.println("8 - Filter by month");
			System.out.println("9 - Monthly report");
			System.out.println("0 - Exit");
			
			option = Integer.parseInt(sc.nextLine());
			
			if(option == 0) break;
			
			switch (option) {
				case 1:
				
					User user = null;
					while(user == null) {
						try {
							System.out.println(" Enter your user type: FAMILY/PERSONAL");
							String type = sc.nextLine();
							user = User.fromString(type);
							break;
						} catch (BussinessExeceptions e) {
							System.out.println("error " + e.getMessage());
						}
					}
					String name;
					while(true) {
						try {
							System.out.println(" Enter you name: ");
							name = sc.nextLine();
							if (!name.isEmpty()) break;
							System.out.println("name can't be empty");
						} catch (BussinessExeceptions e) {
							System.out.println(" error " + e.getMessage());
						}
					}
						userfinal = new Userfinal(name, user);
						
						System.out.println(" Enter the informations: ");
					String description;
					
					while(true) {
						try {
							System.out.println("Description: ");
							description = sc.nextLine();
							Expenses.validarDES(description);
							break;
						} catch (BussinessExeceptions e) {
							System.out.println("erro: " + e.getMessage());
						}
					}
					Category category = null;
					
					while(category == null) {
						try {
							System.out.println("Enter type of category: FOOD, TRANSPORTATION, HOUSING, HEATH, LEISURE, EDUCATION, OTHER;");
							String cat = sc.nextLine();
							category = Category.fromString(cat);
							break;
						} catch (BussinessExeceptions e) {
							System.out.println("erro " + e.getMessage());
						}
				}
				
				double valor = 0.0;
				while(true) {
					try {
						System.out.println(" Enter valor ");
						valor = Double.parseDouble(sc.nextLine());
						Expenses.validarVAL(valor);
						break;
					} catch (BussinessExeceptions e) {
						System.out.println("erro " + e.getMessage());
					}
				}
				
				LocalDate data;
				while (true) {
					try{ 
						System.out.println(" Enter Data: ");
						data = LocalDate.parse(sc.nextLine(), DTF);
						break;
					} catch (BussinessExeceptions e) {
						System.out.println(" error " + e.getMessage());
					} catch (Exception e){
						System.out.println(" invalid metodo ");
					}
				}
				expenses = new Expenses(description, category, valor, data, userfinal);
				maneger.addExpenses(expenses);
				System.out.println("added");
				break;
			
			case 2:
			
			if (maneger.getExpense().isEmpty()) {
				
				System.out.println("the list is empty");
				
			} else {
				for (int i = 0; i < maneger.getExpense().size(); i++) {
					System.out.println(i + " - " + maneger.getExpense().get(i));
				}
				System.out.println("get index: ");
				int index = Integer.parseInt(sc.nextLine());
				
				
				if (index < 0 || index >= maneger.getExpense().size()) {
					System.out.println("invalid");
					break;
				}
				
				Expenses exp = maneger.getExpense().get(index);
				
				String description2;
				
				while(true) {
					try {
						System.out.println("Description: ");
						description2 = sc.nextLine();
						Expenses.validarDES(description2);
						break;
					} catch (BussinessExeceptions e) {
						System.out.println("erro: " + e.getMessage());
					}
				}
				Category category2 = null;
				
				while(category2 == null) {
					try {
						System.out.println("Enter type of category: FOOD, TRANSPORTATION, HOUSING, HEATH, LEISURE, EDUCATION, OTHER.");
						String cat = sc.nextLine();
						category2 = Category.fromString(cat);
						break;
					} catch (BussinessExeceptions e) {
						System.out.println("erro " + e.getMessage());
					}
			}
			
			double valor2 = 0.0;
			while(true) {
				try {
					System.out.println(" Enter valor ");
					valor2 = Double.parseDouble(sc.nextLine());
					Expenses.validarVAL(valor2);
					break;
				} catch (BussinessExeceptions e) {
					System.out.println("erro " + e.getMessage());
				}
			}
			
			while (true) {
				try{ 
					System.out.println(" Enter Data: ");
					data = LocalDate.parse(sc.nextLine(), DTF);
					break;
				} catch (BussinessExeceptions e) {
					System.out.println(" error " + e.getMessage());
				} catch (Exception e){
					System.out.println(" invalid metodo ");
				}
			}
			
			exp.update(description2, valor2, category2, data);
			System.out.println(" adicionado ");
			}
		
		break;
			
			case 3:
				
				System.out.println(" all Expenses: ");
				
				for (int i = 0; i < maneger.getExpense().size(); i++) {
					System.out.println(i + " - " + maneger.getExpense().get(i));
				}
				
				if (maneger.getExpense().isEmpty()) {
					System.out.println("is Empty!");
					break;
				} else {
					
					System.out.println("get index: ");
					int index2 = Integer.parseInt(sc.nextLine());
					
					try {
						maneger.REMOvalid(index2);
						maneger.getExpense().remove(index2);
						System.out.println(" Removed! ");
					} catch (BussinessExeceptions e) {
						System.out.println(" erro " + e.getMessage());
					} 
					System.out.println("removed! ");
				}
				
		break;
				
			case 4:
				System.out.println("see all Expenses");
				
				if (maneger.getExpense().isEmpty()) {
					System.out.println(" Empty ");
					break;
				}
				
				for (Expenses e : maneger.getExpense()) {
					System.out.println(e);
				}
				break;
				
			case 5:
				System.out.println("Total " + maneger.totalCalculation());
				break;
				
			case 6:
				try {
					System.out.println("most greater category");
					Category greater = maneger.mostCategory();
				
					Map<Category, Double> totals = maneger.totalCategory();
					double valor3 = totals.get(greater);
					double total = maneger.totalCalculation();
					
					double percentual = (valor3 / total) * 100;
					
					System.out.println("most category " + greater);
					System.out.println("most expensive: " + valor3);
					System.out.println("Percentual: " + String.format("%.2f", percentual) + "%");
				} catch (BussinessExeceptions e) {
					System.out.println(" error " + e.getMessage() );
				}
				break;
				
			case 7:
			    try {
			        System.out.println("Type which category you want to know about FOOD, TRANSPORTATION, HOUSING, HEATH, LEISURE, EDUCATION, OTHER:");
			        String cat = sc.nextLine();
			        Category category4 = Category.fromString(cat);

			        List<Expenses> list = maneger.filterCategory(category4);

			        if (list.isEmpty()) {
			            System.out.println("No expenses found for this category.");
			            break;
			        }

			        double subtotal = 0;

			        for (Expenses e : list) {
			            System.out.println(e);
			            subtotal += e.getValor();
			        }

			        double totalgeral = maneger.totalCalculation();
			        double percentual = (totalgeral == 0) ? 0 : (subtotal / totalgeral) * 100;

			        System.out.println("Subtotal: " + subtotal);
			        System.out.println("Percentual: " + String.format("%.2f", percentual) + "%");

			    } catch (BussinessExeceptions e) {
			        System.out.println("Error: " + e.getMessage());
			    }
			    break;
			    
			case 8:
			    try {
			        System.out.println("Month:");
			        int mes = Integer.parseInt(sc.nextLine());

			        System.out.println("Year:");
			        int ano = Integer.parseInt(sc.nextLine());

			        List<Expenses> listaMes = maneger.filterMonth(mes, ano);

			        if (listaMes.isEmpty()) {
			            System.out.println("No expenses found for this period.");
			        } else {
			            for (Expenses e : listaMes) {
			                System.out.println(e);
			            }
			        }

			    } catch (BussinessExeceptions e) {
			        System.out.println("Error: " + e.getMessage());
			    } catch (Exception e) {
			        System.out.println("Invalid input.");
			    }
			    break;
			    
			case 9:
			    try {
			        System.out.println("Month:");
			        int month = Integer.parseInt(sc.nextLine());

			        System.out.println("Year:");
			        int year = Integer.parseInt(sc.nextLine());

			        List<Expenses> monthlyList = maneger.filterMonth(month, year);

			        if (monthlyList.isEmpty()) {
			            System.out.println("No expenses found for this period.");
			            break;
			        }

			        MonthRelatory report = new MonthRelatory(month, year, monthlyList);
			        report.gerar();

			        System.out.println("\n===== MONTHLY REPORT =====");
			        System.out.println("Month/Year: " + month + "/" + year);
			        System.out.println("Total: " + report.getTotal());

			        System.out.println("\nDistribution:");

			        for (Map.Entry<Category, Double> entry : report.getDistribuicao().entrySet()) {

			            double percentage = (report.getTotal() == 0)
			                ? 0
			                : (entry.getValue() / report.getTotal()) * 100;

			            System.out.println(
			                entry.getKey() +
			                " | Value: " + entry.getValue() +
			                " | %: " + String.format("%.2f", percentage) + "%"
			            );
			        }

			        System.out.println("\nTop category: " + report.getMostCategory());
			        System.out.println("Daily average: " + report.getDaileyAvarage());

			    } catch (BussinessExeceptions e) {
			        System.out.println("Error: " + e.getMessage());
			    } catch (Exception e) {
			        System.out.println("Invalid input.");
			    }
			    break;
			default: 
				System.out.println("invalid");
			}
			
			
		}
		sc.close();
	}
}
