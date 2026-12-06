package restaurant.service;

import restaurant.dto.Food;
import restaurant.dto.Order;
import restaurant.dto.OrderType;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.FileWriter;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.PrintWriter;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;

public class RestaurantService {
    //메뉴 파일 이름
    private static final String FILE_NAME = "food.dat";
    //메뉴 목록
    private ArrayList<Food> foodList = new ArrayList<>();
    //주문 목록
    private ArrayList<Order> orderList = new ArrayList<>();
    //마지막으로 부여한 주문번호 0부터시작
    private int nextOrderNo = 0;

    //메뉴 파일 불러오기
    public String loadFoods(){
        File file = new File(FILE_NAME);

        //파일이 없으면 빈 메뉴로 시작
        if(!file.exists()){
            foodList = new ArrayList<>();
            return "food.dat 파일이 없어 빈 메뉴 목록으로 시작합니다.";
        }
        try{
            ObjectInputStream ois = new ObjectInputStream(new FileInputStream(FILE_NAME));
            foodList = (ArrayList<Food>) ois.readObject();
            ois.close(); // 수정: ois.class() -> ois.close()
            return "food.dat 에서 메뉴 " + foodList.size() + " 건을 불러왔습니다.";
        } catch (Exception e){
            foodList = new ArrayList<>();
            return "메뉴 파일을 읽을 수 없습니다. 빈 메뉴 목록으로 시작합니다.";
        }
    }

    //메뉴 파일 저장하기
    public boolean saveFoods(){
        try{
            ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(FILE_NAME));
            oos.writeObject(foodList);
            oos.close();
            return true;
        }catch (IOException e){
            return false;
        }
    }

    //메뉴 등록
    public int addFood(Food food){
        int foodNo = 1;
        if(foodList.size() > 0){
            Food lastFood = foodList.get(foodList.size() - 1);
            foodNo = lastFood.getFoodNo() + 1;
        }
        food.setFoodNo(foodNo);
        foodList.add(food);
        return foodNo;
    }

    //전체 메뉴 가져오기
    public ArrayList<Food> getAllFoods(){
        return foodList;
    }

    //메뉴번호로 메뉴 찾기
    public Food findFood(int foodNo){
        for(Food food : foodList){
            if(food.getFoodNo() == foodNo){
                return food;
            }
        }
        return null; //없으면 null
    }

    //주문 등록
    public int addOrder(Order order){
        nextOrderNo = nextOrderNo + 1;
        order.setOrderNo(nextOrderNo);
        orderList.add(order);
        return nextOrderNo;
    }

    //전체 주문 가져오기
    public ArrayList<Order> getAllOrders(){
        return orderList;
    }

    //구분별(매장/배달) 합계
    public int getSalesTotal(OrderType type){
        int total = 0;
        for(Order order : orderList){
            if(order.getType() == type){
                total += order.getTotalPrice();
            }
        }
        return total;
    }

    //전체 합계
    public int getTotalSales(){
        int total = 0;
        for(Order order : orderList){
            total += order.getTotalPrice();
        }
        return total;
    }

    //오늘 날짜
    public String getToday(){
        SimpleDateFormat sdf = new SimpleDateFormat("yyyy 년 MM 월 dd 일");
        return sdf.format(new Date());
    }

    //매출 보고서 출력
    public String writeReport(){
        String fileName = "Report_" + getToday() + ".txt";
        try{
            PrintWriter pw = new PrintWriter(new FileWriter(fileName));
            pw.println("[ Restaurant 매출 보고서 ]");
            pw.println(getToday());
            pw.println("--- 주문 내역 (" + orderList.size() + " 건) ---");
            for(Order order : orderList){
                pw.println(order);
            }
            pw.println("[ 매장 판매 합계 ] " + getSalesTotal(OrderType.STORE) + " 원");
            pw.println("[ 배달 판매 합계 ] " + getSalesTotal(OrderType.DELIVERY) + " 원");
            pw.println("[ 총 매출 합계 ] " + getTotalSales() + " 원");
            pw.close();
            return fileName;
        }catch (IOException e){
            return null;
        }
    }
}
