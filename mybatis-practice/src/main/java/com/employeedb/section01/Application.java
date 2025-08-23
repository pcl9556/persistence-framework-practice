package com.employeedb.section01;

import java.util.Scanner;

public class Application {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        EmployeeService service = new EmployeeService();

        while (true) {
            System.out.println("========== Employee 메뉴 ==========");
            System.out.println("1. 전체 조회(getAll)");
            System.out.println("2. 사번으로 단건 조회(getOne)");
            System.out.println("3. 총 인원 수(count)");
            System.out.println("0. 종료");
            System.out.print("번호 입력: ");

            int no = sc.nextInt();
            sc.nextLine(); // 개행 제거 (중요)

            switch (no) {
                case 1:
                    service.showAll();
                    break;
                case 2:
                    System.out.print("사번 입력: ");
                    String empId = sc.nextLine().trim();
                    service.showOne(empId);
                    break;
                case 3:
                    service.showCount();
                    break;
                case 0:
                    System.out.println("Bye!");
                    return;
                default:
                    System.out.println("다시 선택해줘!");
            }
            System.out.println();
        }
    }
}

