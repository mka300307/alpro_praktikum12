import java.util.Scanner;

public class Latihan2{
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		double[] nilaiMingguan = new double[10];
		double tubes = 0;
		double totalNilaiMingguan = 0;
		for (int i = 0;i<10 ;i++ ) {
			System.out.print("Masukan nilai minggu ke-" + (i+1) + " : ");
			nilaiMingguan[i] = sc.nextDouble();
			totalNilaiMingguan += nilaiMingguan[i];
		}

		System.out.print("Masukan nilai tubes : ");
		tubes = sc.nextDouble();

		double nilaiAkhir = (totalNilaiMingguan / 10 * 0.8 ) + (tubes * 0.2);
		System.out.println("\n========== Nilai Akhit Mahasiswa ==========");
		System.out.println("Daftar nilai mingguan : ");
		for (int i = 0;i<10 ;i++ ) {
			System.out.println("Minggu ke-"+(i+1)+ " : " + nilaiMingguan[i]);
		}	
		System.out.println("Nilai tubes : " + tubes);
		System.out.println("Nilai Akhir : " + nilaiAkhir);


	}
}