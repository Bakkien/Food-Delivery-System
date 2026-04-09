package fooddeliverysystem;

public class Order {

    private int orderID;
    private Food food;
    private Beverage beverage;
    private Customer customer;

    public Order(){
        this.orderID = 1000;
    }
    
    public Order(int orderID, Food food, Beverage beverage, Customer customer) {
        this.orderID = orderID;
        this.food = food;
        this.beverage = beverage;
        this.customer = customer;
    }

    public int getOrderID() {
        return orderID;
    }
    
    public void setOrderID(int orderID) {
        this.orderID = orderID;
    }
    
    public Food getFood(){
        return food;
    }
    
    public void setFood(Food food){
        this.food = food;
    }
    
    public Beverage getBeverage(){
        return beverage;
    }
    
    public void setBeverage(Beverage beverage){
        this.beverage = beverage;
    }
    
    public Customer getCustomer(){
        return customer;
    }
    
    public void setCustomer(Customer customer){
        this.customer = customer;
    }
    
    public String calculateTotalPrice(){
        return String.format("%.2f", food.getFoodPrice() + beverage.getBeveragePrice());
    }

    public String toString() {
        if(food.getFoodName().isEmpty()){
            return orderID + " | " + customer + " | " + beverage + " | Total Price: RM" + calculateTotalPrice();
        }else if(beverage.getBeverageName().isEmpty()){
            return orderID + " | " + customer + " | " + food + " | Total Price: RM" + calculateTotalPrice();
        }else{
            return orderID + " | " + customer + " | " + food + " & " + beverage + " | Total Price: RM" + calculateTotalPrice();
        }
        
    }
}