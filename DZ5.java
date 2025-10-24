import java.util.Scanner;
public class DZ5{
	public static void main(String[] args){
		Scanner scan = new Scanner(System.in);
		String[] chainik = new String[3];
		boolean tea = true;
		String[] glass = new String[2];
		
		if (doAtHave(chainik, "вода") == false){
			chainik = dobavit(chainik, "вода", 0);
		}
		System.out.println("Включить чайник");
		chainik = dobavit(chainik, "состояние - вкл", 1);
		chainik = dobavit(chainik, "0", 2);
		if (tea){
			System.out.println("Засыпать заварку");
			glass = dobavit(glass, "заварка", 0);
		}
		int timeCompliteTea = 5;
		
		int time = 0;
		System.out.print("Ждем кипечение чайника:");
		while (time < timeCompliteTea){
			time+=1;
			chainik = dobavit(chainik, "" + time, 2);
			System.out.print(" " + time);
			if (giveIt(chainik, 2).equals("" + timeCompliteTea)){
				System.out.println();
				System.out.println("Чайник вскипел");
				break;
			}
		}
		
		System.out.println("Наливаем горячую воду в стакан");
		glass = dobavit(glass, "горячая вода", 1);
		System.out.println("Ждем 5 минут");
		glass = dobavit(glass, "вкусный чай", 0);
		System.out.println("Чай заварен, приятного аппетита!");
	}
	public static boolean doAtHave(String[] arr, String item){
		for (String iter : arr){
			if (iter == item){
				return true;
			}
		}
		return false;
	}
	public static String[] dobavit(String[] arr, String item, int mesto){
		arr[mesto] = item;
		return arr;
	}
	public static String giveIt(String[] ar, int m){
		return ar[m];
	}
}