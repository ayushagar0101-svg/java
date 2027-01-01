import java.util.*;
public class String_task {


	public static void main(String[] args) {
	 Scanner sc = new Scanner(System.in);
	 String s = sc.next();
	 s = s.toLowerCase();
	 for(int i = 0;i<s.length();i++){
	     char c = s.charAt(i);
	     if(c != 'a' && c!='e'&& c!='o' && c!='i' && c!='u' && c!='y'){
	         System.out.print("."+c);
	     }
	 }
	}

}
