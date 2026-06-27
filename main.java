package com.wipro.bank.main;
import java.util.Scanner;
import com.wipro.bank.service.BankService;
public class main {
	public static void main(String arg[]) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter tenure (5 or 10):");
		int tenure = sc.nextInt();
		System.out.println("Enter principal amount (minimum 500):");
		float principal = sc.nextFloat();
		System.out.println("Enter age:");
		int age = sc.nextInt();
		System.out.println("Enter gender (Male/Female):");
		String gender = sc.next();
		BankService bs = new BankService();
		bs.calculate(principal, tenure, age, gender);
		sc.close();
	}

}
