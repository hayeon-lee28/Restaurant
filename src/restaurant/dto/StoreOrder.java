package restaurant.dto;

import java.util.Map;

public class StoreOrder extends Order{
    private int tableNo; //테이블 번호

    public StoreOrder(){
        setType(OrderType.STORE);
    }
    public StoreOrder(int tableNo, Map<Food, Integer> orderedFoods){
        super(OrderType.STORE, orderedFoods);
        this.tableNo = tableNo;
    }

    @Override
    public String toString() {
        return super.toString() + ", 테이블 번호: " + tableNo;
    }

    public int getTableNo() {
        return tableNo;
    }

    public void setTableNo(int tableNo) {
        this.tableNo = tableNo;
    }
}
