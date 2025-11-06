import java.util.Scanner;
public class DZ7{
	public static void main(String[] args){
		System.out.println("Игра крестики нолики");
		System.out.println("Поле:");
		System.out.println("1 2 3");
		System.out.println("4 5 6");
		System.out.println("7 8 9");
		String[] pole = {".", ".", ".", ".", ".", ".", ".", ".", ".", "."};
		
		String znak = "X";
		int hod = 1;
		while (hod<10){
			if (hod % 2 == 1){
				znak = "X";
			} else {
				znak = "O";
			}
			Scanner scan = new Scanner(System.in);
			System.out.println("Введите номер куда поставить " + znak);
			int mesto = scan.nextInt();
			if (mesto>9 | mesto<1){
				System.out.println("Выберите число от 1 до 9, начинате с начала");
				hod = 10;
				break;
			}
			String[] newPole = postavit(znak, mesto, pole);
			if (!newPole[0].equals("error")){
				if (!newPole[0].equals("win")){
					pole = newPole;
					hod+=1;
					printPole(pole);
				} else {
					pole = newPole;
					printPole(pole);
					System.out.println("Победа за " + znak);
					hod = 10;
				}
			} else {
				System.out.println("Вы сделали ход на занятый участок, начинате с начала");
				hod = 10;
			}
		}
	}
	
	public static String[] postavit(String znak, int mesto, String[] pole){
		if (pole[mesto].equals(".")){
			String[] newPole = pole.clone();
			newPole[mesto] = znak;
			if (checkToWin(newPole, znak)==true){
				newPole[0] = "win";
				return newPole;
			}
			return newPole;
		} else {
			String[] newPole = pole.clone();
			newPole[mesto-1] = znak;
			newPole[0] = "error";
			return newPole;
		}
	}
	public static void printPole(String[] mpole){
		for (int i =1; i < 10; i++){
			if (i>2 & i%3==1){
				System.out.println();
			}
			System.out.print(mpole[i]);
			System.out.print(" ");
		}
		System.out.println();
	}
	public static boolean checkToWin(String[] pole, String znak){
		for (int i = 1; i<4; i++){
			if (pole[i] == znak & pole[i+3] == znak & pole[i+6] == znak){
				return true;
			}
		}
		int[] m = {1, 4, 7};
		for (int i: m){
			if (pole[i] == znak & pole[i+1] == znak & pole[i+2] == znak){
				return true;
			}
		}
		if (pole[1] == znak & pole[5] == znak & pole[9] == znak){
			return true;
		}
		if (pole[3] == znak & pole[5] == znak & pole[7] == znak){
			return true;
		}
		return false;
	}
}


