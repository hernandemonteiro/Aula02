import java.util.ArrayList;
import java.util.List;

interface Packing 
{
	String pack();
}

class Wrapper implements Packing 
{
	@Override
	public String pack() {
		return "Invólucro";
	}
}

class Bottle implements Packing 
{
	@Override
	public String pack() {
		return "Garrafa";
	}
}
//-------------------------------------
// Interface do Objeto (Item)
interface Item 
{
	String name();
	Packing packing();
	float price();
}

// Implementacao dos Objetos
abstract class Burger implements Item 
{
	@Override
	public Packing packing() {
		return new Wrapper();
	}
}

abstract class ColdDrink implements Item 
{
	@Override
	public Packing packing() {
		return new Bottle();
	}
}
//-------------------------------------
class VegBurger extends Burger 
{
	@Override
	public float price() {
		return 25.0f;
	}
	
	@Override
	public String name() {
		return "Veg Burger";
	}
}

class ChickenBurger extends Burger 
{
	@Override
	public float price() {
		return 40.5f;
	}
	
	@Override
	public String name() {
		return "Chicken Burger";
	}
}
//-------------------------------------
class Coke extends ColdDrink 
{
	@Override
	public float price() {
		return 10.0f;
	}
	
	@Override
	public String name() {
		return "Coca";
	}
}

class Pepsi extends ColdDrink 
{
	@Override
	public float price() {
		return 12.0f;
	}
	
	@Override
	public String name() {
		return "Pepsi";
	}
}
//-------------------------------------
// Implementacao do Director (Meal)
class Meal 
{
	private List<Item> items = new ArrayList<Item>();
	
	public void addItem(Item item) {
		items.add(item);
	}
	
	public float getCost() {
		float cost = 0.0f;
		for (Item item : items) {
			cost += item.price();
		}
		return cost;
	}
	
	public void showItems() {
		for (Item item : items) {
			System.out.print("Item : "+item.name());
			System.out.print(" --- Empacotando : "+item.packing().pack());
			System.out.println(" --- Preço : "+item.price());
		}
	}
}
//-------------------------------------
// Interface do Builder (MealBuilder)
interface MealBuilder {
	Meal prepareMeal();
}

// Implementacao do Builder 
class NonVegetableMeal implements MealBuilder 
{
	@Override 
	public Meal prepareMeal () {
		Meal meal = new Meal();
		meal.addItem(new ChickenBurger());
		meal.addItem(new Pepsi());
		meal.addItem(new ChickenBurger());
		meal.addItem(new Pepsi());
		return meal;
	}
} 

class VegetableMeal implements MealBuilder 
{
	@Override
	public Meal prepareMeal () {
		Meal meal = new Meal();
		meal.addItem(new VegBurger());
		meal.addItem(new Coke());
		return meal;
	}
}

// Implementacao do Cliente
class Cooker 
{
	private MealBuilder builder;
	
	public void DoAsked(String mealType) {
		if (mealType.equalsIgnoreCase("Vegetal")) {
			builder = new VegetableMeal();
		}
		else
		if (mealType.equalsIgnoreCase("Com Carne")) {
			builder = new NonVegetableMeal();
		} else {
			System.out.println("Tipo de refeição desconhecido!");
			return;
		}
		Meal meal = builder.prepareMeal();
		System.out.println("\n=== Refeição " + mealType + " ===");
		meal.showItems();
		System.out.println("Custo total: " + meal.getCost());
	}
}

public class Main {
    public static void main(String[] args) {
        Cooker cooker = new Cooker();
        
        cooker.DoAsked("Vegetal");
        cooker.DoAsked("Com Carne");
    }
}