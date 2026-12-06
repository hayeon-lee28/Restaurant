package restaurant.dto;

import java.util.Map;

public class DeliveryOrder extends Order{
    private String buyerPhone; //주문자 번호
    private String buyerAddress; //주문자 주소

    public DeliveryOrder(){
        setType(OrderType.DELIVERY);
    }
    public DeliveryOrder(String buyerPhone, String buyerAddress, Map<Food, Integer> orderFoods){
        super(OrderType.DELIVERY, orderFoods);
        this.buyerPhone = buyerPhone;
        this.buyerAddress = buyerAddress;
    }

    @Override
    public String toString() {
        return super.toString() + ", 전화번호: " + buyerPhone + ", 주소: " + buyerAddress;
    }

    public String getBuyerAddress() {
        return buyerAddress;
    }

    public void setBuyerAddress(String buyerAddress) {
        this.buyerAddress = buyerAddress;
    }

    public String getBuyerPhone() {
        return buyerPhone;
    }

    public void setBuyerPhone(String buyerPhone) {
        this.buyerPhone = buyerPhone;
    }
}
