package day2assignment;

import java.util.Scanner;

public class Day2Digilock {
	public static void main(String[] args) {

		Scanner sc=new Scanner(System.in);
		System.out.println("enter key");
		int n =sc.nextInt();
		int su,ev,od,totalsu=0,esec,osec1;
		boolean tem=false;
		if (n>0) {
			for(int i=0;i<4;i++) {
				int rem=n%10;
				n=n/10;
//				System.out.println(rem);
//				System.out.println(n);
				if (rem==5) {
					tem=true;
				}
				if (rem%2==0)
						{
					     ev=rem*rem;
					     totalsu+=ev;
						}
				else {
					od=rem*rem*rem;
					totalsu+=od;
				}
				System.out.println(totalsu);
			}
		}
		else {
			System.out.println("entered wrong number ");
		}
		if (totalsu%2==0) {
			esec=totalsu/2;
		}
		else {
			esec=(totalsu*3)+1;
		}
		System.out.println(esec);
		if (esec<=50) {
			System.out.println("weak");
		}
		else if (esec >= 51 && esec <= 150) {
	    System.out.println("moderate");
	    }
	   else if (esec >= 151 && esec <= 300) {
	    System.out.println("strong");
	   }
	   else if(esec>300){
		   System.out.println("Ultra secure");
		   
	   }
	if(tem) {
		System.out.println("Hidden Security Trigger Activated");
	}
	}
}
