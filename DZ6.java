import java.util.Arrays;

public class DZ6{
	public static void main(String[] args){
		z1("шалаш");
		z2("qwweeerrrrtyqweqwrqrqqwrwerq");
		z3("qqwerttyyyy");
		z4("java");
		z5("tyty uyuy ioio   ioio ijp    hbh");
		z6("ravno", "ravnO");
		
	}
	public static void z1(String str){
		str = str.toLowerCase();
		boolean flag = true;
		for (int i = 0; i<(str.length()/2); i++){
			if (str.charAt(i) != str.charAt(str.length()-1-i)){
				flag = false;
			}
		}
		if (flag){
			System.out.println(str + " полиндром");
		}
		else{
			System.out.println(str + " не полиндром");
		}
	}
	public static void z2(String str){
		String res = "";
		for (int i = 0; i<str.length(); i++){
			if (i == str.indexOf(str.charAt(i))){
				res += str.charAt(i);
			}
		}
		System.out.println(res);	
	}
	public static void z3(String str){
		for (int i = 0; i<str.length(); i++){
			char goodChar = str.charAt(i);
			if (str.indexOf(goodChar) == str.lastIndexOf(goodChar)){
				System.out.println(goodChar);
				break;
			}
		}
	}
	public static void z4(String str){
		String res = str.replace("a", "@");
		System.out.println(res);
	}
	public static void z5(String str){
		String[] res = str.split("\\s+");
		System.out.println(res.length);
	}
	public static void z6(String str1, String str2){
		if (str1.equalsIgnoreCase(str2)){
			System.out.println("равны");
		}
		else{
			System.out.println("не равны");
		}
	}
	
	
}