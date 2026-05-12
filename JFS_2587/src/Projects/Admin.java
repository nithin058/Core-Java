package Projects;

public class Admin {
	
	Account[] acc=new Account[10];//created array to store multiple accnts here
	int index=0;//array starts from 0
	
	private static final String Admin_pin="1234";//to check login we cannot apply equals to a primitive datatype(int) so use string for pin
	//private bcoz only admin class should access it
	//static bcoz it connects to class and there will be no multiple copies of objects
	//if not static ---admin obj has one admin pin, admin 2 obj can have another admin pin.
	//so admin pin should be one only so static.
	//final becoz it should not be changed after initialisation
	
	public boolean login(String enteredpin) {//login so that admin logs into it and also checking it is admin or not who is logging
		//String enteredpin for pin entered by admin
		return Admin_pin.equals(enteredpin);
	}
	
	
	public void addAccount() {// to view all acounts u must add accnts first
		Account ac=new Account();
		acc[index]=ac;//stores the account inside an array
		//assigning acc[0]=ac-->obj reference of account class
		index++;//move forward or increase to next accnt
	}
	
	public void viewAllaccounts() {
		for(int i=0;i<index;i++) {//from i to acc.length-1
			System.out.println("account details : " + acc[i]);//to view or to fetch all acounts (i used for loop)
		}
		
	}
	
	//i used index instead of acc.length becoz we have added only 3 4 accounts only so i used index
	
	public void deleteAccount(String accountnumber)//accountnumber the admin enters to searcha dn if matches to delete that account
	{
		for(int i=0;i<index;i++) {
			if(acc[i].getAccountnumber().equals(accountnumber)) {//if acc[1] equals accntnumber given by admin
				for(int j=i;j<index;j++) {//for loop so that i can move elements to left side after the deletion
					//j=i-->the matching number of account with admin entered accntnumber
					acc[j]=acc[j+1];//when we delete we should shift remaining elements to left//a[2]=a[3].,a[3]=a[4]....
				}
				index--;//count decreases in arraylength
			}
			else {
				System.out.println("account not found");
			}
			System.out.println("account successfully deleted");
		}
	}
}
