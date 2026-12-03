
public class Ingredient {
	private String name;
	private int amount;
	
	public void setIngredient(String name,int amount) {
		this.name=name;
		this.amount=amount;
	}
	
	public Ingredient() {
		
	}
	
	public Ingredient(String name,int amount) {
		this.name=name;
		this.amount=amount;
	}
	
	public String toString() {
		return "【材料名】"+this.name+"✧【分量】"+this.amount+"ml！";
	}
}
