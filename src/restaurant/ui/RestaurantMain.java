package restaurant.ui;

import restaurant.dto.DeliveryOrder;
import restaurant.dto.Food;
import restaurant.dto.Order;
import restaurant.dto.OrderType;
import restaurant.dto.StoreOrder;
import restaurant.service.RestaurantService;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Scanner;

public class RestaurantMain {

    private Scanner scanner = new Scanner(System.in);
    private RestaurantService service = new RestaurantService();

    public static void main(String[] args) {
        RestaurantMain main = new RestaurantMain();
        main.run();
    }//main

    //메인메뉴 반복실행
    public void run(){
        //시작할 때 메뉴 파일을 불러오고 결과 메시지 출력
        System.out.println(service.loadFoods());

        while (true){
            printMenu(); //메인 메뉴 출력
            System.out.print("메뉴 선택 > ");
            int n = readInt();

            switch (n){
                case 1 :
                    registerFood(); break;
                case 2:
                    showFoods(); break;
                case 3 :
                    order(); break;
                case 4 :
                    showOrders(); break;
                case 5 :
                    showSales(); break;
                case 0 :
                    exit();
                    return; //0번이면 반복문 끝내고 종료
                default:
                    System.out.println("잘못된 메뉴 번호입니다. 다시 선택하세요.");

            }
        }//while
    }//run
    public void printMenu() {
        System.out.println();
        System.out.println("====== Restaurant 매출 관리 ======");
        System.out.println(" 1. 메뉴 등록");
        System.out.println(" 2. 메뉴 조회");
        System.out.println(" 3. 주문");
        System.out.println(" 4. 전체 주문 보기");
        System.out.println(" 5. 매출 현황");
        System.out.println(" 0. 정산 및 종료");
        System.out.println("==================================");
    }

    //숫자 입력: 숫자가 아닌 값을 입력하면 예외를 잡아 안내하고 다시 입력받는다
    //안내 문구는 호출하는 쪽에서 먼저 출력

    private int readInt(){
        while (true){
            String input = scanner.nextLine();
            try{
                return Integer.parseInt(input);
            }catch (NumberFormatException e){
                System.out.print("숫자를 입력하세요. 다시 입력 > ");
            }
        }

    }
    //1. 메뉴 등록
    private void registerFood(){
        System.out.println("--- 메뉴 등록 ---");
        System.out.print("메뉴명 : ");
        String foodMenu = scanner.nextLine();
        if(foodMenu.equals("")){
            System.out.println("메뉴명을 입력해야 합니다.");
            return;
        }
        System.out.print("가격 : ");
        int price = readInt();
        if(price <= 0){
            System.out.println("가격은 1원 이상이어야 합니다.");
            return;
        }

        Food food = new Food(foodMenu, price);
        int foodNo = service.addFood(food);
        System.out.println("등록되었습니다. (메뉴번호: " + foodNo + ")");
    }

    //2. 메뉴 조회
    //메뉴목록을 출력한다. 없으면 false를 반환한다
    private void showFoods(){
        System.out.println("--- 메뉴 목록 ---");
        printFoodList();
    }
    //메뉴 목록 출력
    public boolean printFoodList(){
        ArrayList<Food> foodlist = service.getAllFoods();
        if (foodlist.size() == 0){
            System.out.println("등록된 메뉴가 없습니다.");
            return false;
        }
        for(int i = 0; i < foodlist.size(); i++){
            System.out.println(foodlist.get(i));
        }
        return true;
    }

    //3. 주문(주문 구분 선택, 구분별 정보 입력, 주문 등록)
    //메뉴번호와 수량을 반복입력받아 Map에 담는다
    private void order(){
        System.out.println();
        System.out.println("--- 주문 ---");

        //메뉴가 있는지 확인
        if(service.getAllFoods().size() == 0){
            System.out.println("등록된 메뉴가 없어 주문할 수 없습니다. 먼저 메뉴를 등록하세요.");
            return;
        }

        //주문 구분 출력
        OrderType[] types = OrderType.values();
        for(int i = 0; i < types.length; i++){
            System.out.println(" " + (i + 1) + ". " + types[i].getLabel() + " 주문");
        }
        System.out.print("선택 > ");
        int choice = readInt();
        if(choice < 1 || choice > types.length){
            System.out.println("잘못된 주문 구분입니다");
            return;
        }
        OrderType type = types[choice - 1];
        System.out.println();
        System.out.println("--- 주문 가능 메뉴 ---");
        printFoodList();


        //주문할 메뉴와 수량 저장
        Map<Food, Integer> orderedFoods = new LinkedHashMap<>();
        Order order = null;

        //매장 주문
        if(type == OrderType.STORE){
            System.out.print("테이블 번호 : ");
            int tableNo = readInt();

            inputFoods(orderedFoods);
            if(orderedFoods.size() == 0){
                System.out.println("주문한 메뉴가 없어 주문이 취소되었습니다.");
                return;
            }
            order = new StoreOrder(tableNo, orderedFoods);
        }
        //배달 주문
        else{
            System.out.print("전화번호 : ");
            String phone = scanner.nextLine();
            System.out.print("주소 : ");
            String address = scanner.nextLine();

            inputFoods(orderedFoods);
            if(orderedFoods.size() == 0){
                System.out.println("주문한 메뉴가 없어 주문이 취소되었습니다.");
                return;
            }
            order = new DeliveryOrder(phone, address, orderedFoods);
        }

        //주문 등록 후 내용 출력
        service.addOrder(order);
        System.out.println("주문이 완료되었습니다.");
        System.out.println(order);
    }

    //메뉴번호와 수량을 반복 입력받아 Map에 담는다
    private void inputFoods(Map<Food, Integer> orderedFoods){
        while(true){
            System.out.print("메뉴번호 (입력이 끝나면 Enter) : ");
            String input = scanner.nextLine();

            //Enter만 치면 입력 끝
            if(input.equals("")){
                break;
            }

            //숫자가 아니면 안내 후 다시
            int foodNo;
            try{
                foodNo = Integer.parseInt(input);
            }catch (NumberFormatException e){
                System.out.println("숫자를 입력하세요.");
                continue;
            }

            //없는 메뉴번호
            Food food = service.findFood(foodNo);
            if(food == null){
                System.out.println("없는 메뉴번호입니다.");
                continue;
            }

            System.out.print("수량 : ");
            int count = readInt();
            if(count <= 0){
                System.out.println("수량은 1 이상이어야 합니다.");
                continue;
            }

            //이미 주문한 메뉴면 안내 (수량은 아래 put에서 새 값으로 바뀜)
            if(orderedFoods.containsKey(food)){
                System.out.println("이미 주문한 메뉴입니다. 수량을 " + count + " 개로 변경합니다.");
            }
            orderedFoods.put(food, count);
        }
    }

    //4. 전체 주문 보기
    private void showOrders(){
        System.out.println("--- 전체 주문 ---");
        ArrayList<Order> orderList = service.getAllOrders();
        if(orderList.size() == 0){
            System.out.println("주문 내역이 없습니다.");
            return;
        }
        for(Order o : orderList){
            System.out.println(o);
        }
        System.out.println("총 " + orderList.size() + " 건");
    }

    //5. 매출 현황
    private void showSales(){
        System.out.println("--- 매출 현황 ---");
        System.out.println("매장 판매 합계 : " + service.getSalesTotal(OrderType.STORE) + " 원");
        System.out.println("배달 판매 합계 : " + service.getSalesTotal(OrderType.DELIVERY) + " 원");
        System.out.println("총 매출 합계 : " + service.getTotalSales() + " 원");
    }
    //0. 정산 및 종료 (보고서 출력, 메뉴 저장)
    private void exit(){
        String reportName = service.writeReport();
        if(reportName != null){
            System.out.println("매출 보고서를 " + reportName + " 파일로 저장했습니다.");
        }else{
            System.out.println("매출 보고서 저장에 실패했습니다.");
        }

        if(service.saveFoods()){
            System.out.println("메뉴 목록을 파일에 저장했습니다.");
        }else{
            System.out.println("메뉴 목록 저장에 실패했습니다.");
        }
        System.out.println("프로그램을 종료합니다.");
    }

}//class
