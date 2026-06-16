public class Burger extends FoodItem implements Discountable{
    private boolean hasCheese;
    public Burger(long id, String name, double price,boolean hasCheese) {
        super(id, name, price);
        this.hasCheese = hasCheese;
    }

    @Override
    public void prepare() {
        String cheeseInfo = hasCheese ? "c сыром" : "без сыра";
        System.out.println("Готовим бургер \"" + getName() + "\" " + cheeseInfo );
    }

    @Override
    public double calculateDiscount() {
        return getPrice() * 0.05;
    }
}
