package restaurant.dto;

import java.util.LinkedHashMap;
import java.util.Map;

public abstract class Order {
    private int orderNo; //주문번호, 서비스에서 부여
    private OrderType type; //주문구분(스토어, 배달)
    private Map<Food, Integer> orderedFoods; //음식, 주문수량

    //기본 생성자
    public Order(){
        orderedFoods = new LinkedHashMap<>();
    }

    public Order(OrderType type, Map<Food, Integer> orderedFoods){
    this.type = type;
        this.orderedFoods = orderedFoods;
    }

    //음식별 가격 계산
    public int getTotalPrice(){
        int totalPrice = 0;
        for(Food food : orderedFoods.keySet()){
            totalPrice += food.getPrice() * orderedFoods.get(food);
        }//for
        return totalPrice; //총 주문금액 반환
    }//getTotalPrice

    //주문 정보 출력
    @Override
    public String toString() {
        String result = "주문번호(" + orderNo + "번)[" + type.getLabel() + "] ";
        for(Food food : orderedFoods.keySet()){ //ketSet()는 key에 저장된 음식을 불러옴
            result += food.getFoodName() + " " + orderedFoods.get(food) + "개, "; //get(food)는 value를 불러옴
        }
        result += "합계" + getTotalPrice() + "원";
        return result;
    }

    public int getOrderNo() {
        return orderNo;
    }

    public void setOrderNo(int orderNo) {
        this.orderNo = orderNo;
    }

    public OrderType getType() {
        return type;
    }

    public void setType(OrderType type) {
        this.type = type;
    }

    public Map<Food, Integer> getOrderedFoods() {
        return orderedFoods;
    }

    public void setOrderedFoods(Map<Food, Integer> orderedFoods) {
        this.orderedFoods = orderedFoods;
    }
}


