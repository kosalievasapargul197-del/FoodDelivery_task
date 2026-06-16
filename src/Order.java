public class Order {
    private long id;
    private Customer customer;
    private FoodItem[] foodItems;
    private OrderStatus orderStatus;

    public Order(long id, Customer customer, FoodItem[] foodItems, OrderStatus orderStatus) {
        this.id = id;
        this.customer = customer;
        this.foodItems = foodItems;
        this.orderStatus = orderStatus;
    }

    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
    }

    public Customer getCustomer() {
        return customer;
    }

    public void setCustomer(Customer customer) {
        this.customer = customer;
    }

    public FoodItem[] getFoodItems() {
        return foodItems;
    }

    public void setFoodItems(FoodItem[] foodItems) {
        this.foodItems = foodItems;
    }

    public OrderStatus getOrderStatus() {
        return orderStatus;
    }

    public void setOrderStatus(OrderStatus orderStatus) {
        this.orderStatus = orderStatus;
    }

    int itemCount = 0;

    public void addItem(FoodItem foodItem) {
        if (itemCount < foodItems.length) {
            foodItems[itemCount] = foodItem;
            itemCount++;
            System.out.println("Блюдо " + foodItem.getName() + "добавлено в заказ №" + id);
        } else {
            System.out.println("Заказ полон, нельзя добавить больше блюд!");
        }
    }

    public void printOrder() {

    }

    public void changeStatus(OrderStatus orderStatus) {
        this.orderStatus = orderStatus;
        System.out.println("Статус заказа №" + id + " изменен на: " + orderStatus);
    }

    public void removeItem(int itemId) {
        for (int i = 0; i < itemCount; i++) {
            if (foodItems[i].getId() == itemId) {
                System.out.println("Удаляем товар: " + foodItems[i].getName());
                foodItems[i] = null;
                foodItems[i] = foodItems[itemCount - 1];

            }
        }
    }

    public double calculateTotal() {
        double total = 0;
        for (int i = 0; i < itemCount; i++) {
            total += foodItems[i].getPrice();
        }
        return total;
    }



}
