import java.util.Scanner;
class Bank{
	public static void main(String args[]){
			 //Withdraw, Deposit, Check Balance, Exit.
			double balance=5098;
			Scanner sc=new Scanner(System.in);
			 System.out.println("hello!welcome to bank");
			System.out.println("enter your choice");
			System.out.println("press 1. for withdraw \n press 2. for Deposit\npress 3. for CheckBalance\n press 4.Exit");
			int choice=sc.nextInt();
			int withdrawMoney=0;
			int deposit=0;
			switch(choice){
			case 1:	
						System.out.println("enter money you want to withdraw");
							withdrawMoney=sc.nextInt();
						if(withdrawMoney <= balance){
							//System.out.println("enter money you want to withdraw");
							//withdrawMoney=sc.nextInt();
							balance=balance-withdrawMoney;
							System.out.println("now your balance is"+balance);
							
							System.out.println("your withdrawl amount is"+withdrawMoney);
							
							
						}
						else{
							System.out.println("unsufficient balance");
						}
						break;	
					
			case 2:		
							System.out.println("enter your money want to deposit");
							deposit=sc.nextInt();
							balance=balance+deposit;
							System.out.println("now your current balance is"+balance);
							break;
							
							
			case 3:			System.out.println("your current balance is"+balance);							
							
							break;
			
			case 4:
							System.out.println("please visit again");
							break;
			default:
						System.out.println("invalid choice");
							
							
							

			}	
			
		}


}