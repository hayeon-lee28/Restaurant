package restaurant.dto;

import java.io.Serializable;

public class Food implements Serializable {

    private static final long serialVersionUID = 1L;

    private int foodNo; //메뉴번호, 서비스에서 부여
    private String foodName; //메뉴명
    private int price; //가격(원)

    //기본생성자
    public Food() {
    }

    public Food(String foodName, int price) {
        this.foodName = foodName;
        this.price = price;
    }

    @Override
    public String toString() {
        return foodNo + ". " + foodName + ", " + price + "원 ";
    }

    public int getFoodNo() {
        return foodNo;
    }

    public void setFoodNo(int foodNo) {
        this.foodNo = foodNo;
    }

    public String getFoodName() {
        return foodName;
    }

    public void setFoodName(String foodName) {
        this.foodName = foodName;
    }

    public int getPrice() {
        return price;
    }

    public void setPrice(int price) {
        this.price = price;
    }
}