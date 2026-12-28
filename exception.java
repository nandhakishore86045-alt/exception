import java.io.*;
import java.util.*;

class UserException extends Exception{

	public UserException(String msg){
		super(msg);
	}

}

class exception{
	public static void main (String []args) throws IOException,InterruptedException{

		System.out.println("enter Name");
		Scanner sc=new Scanner(System.in);
		
		String name=sc.next();
	
		try{

			if(!name.equals("sanjay")){
				System.out.println("procced the process"); 
			}
			else{
				UserException obj=new UserException("error");
				throw obj;
			}
		
		}
		catch(UserException ex){
			System.out.println(ex.getMessage());
		}
	}
}
