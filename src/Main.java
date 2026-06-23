import java.util.Scanner;

public class Main {
	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);
		int so = sc.nextInt();
		
		if(so < 2) {
			System.out.println(so + " khong la so nguyen to");
		} else {
			boolean isSoNguyenTo = true;
			int i=2;
			
			while(i <= Math.sqrt(so)) {
				if(so % i == 0) {
					isSoNguyenTo = false;
					break;
				}
				i++;
			}
			
			if(isSoNguyenTo) {
				System.out.println(so + " la so nguyen to");
			} else {
				System.out.print(so + " khong la so nguyen to");
			}
		}
	}
}
