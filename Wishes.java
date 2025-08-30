package com.codegnan.controlstatements;

import java.util.Scanner;

public class Wishes {

	public static void main(String[] args) {
		Scanner scanner=new Scanner(System.in);
		System.out.println("Enter City Name :");
		String city=scanner.next();
		if(city.equalsIgnoreCase("hyderabad")) {
			System.out.println("Hello Hyderabadi.... Adab..");
		}else {
			if(city.equalsIgnoreCase("banglore")) {
				System.out.println("Hello Kannadiga.... Namaskara..");
			}else {
				if(city.equals("chennai")) {
					System.out.println("Hello Madrasii.. vanakkam..");
				}else {
					System.out.println("please enter valid city name");
				}
			}
		}
scanner.close();
	}

}


//positive or negative or zero
//talktime less than 100 minutes basic plan talktime >100 and <300
//standard 