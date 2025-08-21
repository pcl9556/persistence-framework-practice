package com.employeedb.section01;

import java.util.Scanner;

public class Application {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        EmployeeService service = new EmployeeService();

        while (true) {
            System.out.println("========== Employee 메뉴 ==========");
            System.out.println("1. 전체 조회(getAll)");
            System.out.println("2. 환경 점검(ping)");
            System.out.println("0. 종료");
            System.out.print("번호 입력: ");

            int no = sc.nextInt();

            switch (no) {
                case 1: service.showAll(); break;
                case 2: service.ping(); break;
                case 0: System.out.println("Bye!"); return;
                default: System.out.println("다시 선택해줘!");
            }
        }
    }
}
