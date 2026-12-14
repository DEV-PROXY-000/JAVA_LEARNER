import java.util.Scanner;
class intro{
	public static void main(String[] args){
		String user = "user1" , pwd = "Fuck123";
		Scanner sc = new Scanner(System.in);
		String iu = sc.next();
		String ip = sc.next();
		if (user.equals(iu) && pwd.equals(ip)){
			System.out.println("Welcome To My house");
		}else{
			System.out.println("You don't come into  my house !!");
		}
	}
}