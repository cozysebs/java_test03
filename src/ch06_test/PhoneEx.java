package ch06_test;

import java.util.Scanner;

public class PhoneEx {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		Phone[] phones = new Phone[2];
		
		for(int i=0; i<2; i++) {
			System.out.println("이름과 전화번호 입력 >>");
			String name = sc.next();
			String tel = sc.next();
			phones[i] = new Phone(name, tel);
		}
		for(Phone p:phones) {
			System.out.println(p.getName()+"의 번호 "+p.getTel());
		}
	}

}
