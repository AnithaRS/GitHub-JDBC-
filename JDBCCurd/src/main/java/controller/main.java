package controller;

import java.util.List;
import java.util.Scanner;

import model.Encap;
import serviceImpl.Impl;

public class main {

	public static void main(String[] args) {

		System.out.println("Welcome to servlet!!!!!!!!!!!!!!!!");
		Scanner sc=new Scanner(System.in);

		while(true) {
			System.out.println("1)create");
			System.out.println("2)update");
			System.out.println("3)delete");
			System.out.println("4)read");
			System.out.println("5)readAll");
			System.out.println("Enter your choices");
			int choices=sc.nextInt();
			
			
			Impl im=new Impl();
			switch (choices) {
			case 1:
				im.create();
				break;
				
			case 2:
				im.update();
				break;
			case 3:
			    System.out.println("Enter delete id:");

			    while (!sc.hasNextInt()) {
			        System.out.println("Invalid input! Please enter a number:");
			        sc.next(); // ❗ clears wrong input (ex: df)
			    }

			    int id = sc.nextInt();
			    if (id != 0) {
			        im.delete(id);
			    } else {
			        System.out.println("ID cannot be 0.");
			    }
			    break;
				
			case 4:
				System.out.println("Enter read Id:");
				 while (!sc.hasNextInt()) {
				        System.out.println("Invalid input! Please enter a number:");
				        sc.next(); // ❗ clears wrong input (ex: df)
				    }

				    int rId = sc.nextInt();
				    if(rId!=0) {
				    	im.read(rId);
				    }else {
				        System.out.println("ID cannot be 0.");

				    }
				break;
				
			case 5:
				List<Encap> all = im.readAll();
				for( Encap s:all) {
					System.out.println(s);
				}
			break;
			default:
				System.out.println("Unexpected value: Enter correc value");
				break;
			}
			
		}
	}


}
