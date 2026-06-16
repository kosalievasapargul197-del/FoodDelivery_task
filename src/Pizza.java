public class Pizza extends FoodItem implements Discountable{
    private String size;
    public Pizza(long id, String name, double price,String size) {
        super(id, name, price);
        this.size = size;
    }

    @Override
    public void prepare() {
        System.out.println("Готовим пиццу \"" + getName() + "\" размера " + size);
    }


    @Override
    public double calculateDiscount() {
        return getPrice() * 0.10;
    }
}
