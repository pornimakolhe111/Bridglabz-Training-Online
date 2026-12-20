package demo;

public class Marks {
	public static void main(String[] args) {
		int a[][] = {
				{80, 70, 90},
				{60, 80, 70},
				{100, 90, 80}
		};
		
		//to calculate row wise average
		
		for(int i = 0; i<a.length; i++) {
			int RAvg = 0;
			for(int j = 0; j< a.length; j++) {
				RAvg = RAvg + a[i][j];
			}
			int Avg1 = RAvg/3;
			System.out.println("student :" + (i + 1) + "->" +Avg1);
		}
		 
		//to calculate column wise average
		for(int j = 0; j<a.length; j++) {
			int RAvg2 = 0;
			for(int i = 0; i< a.length; i++) {
				RAvg2 = RAvg2 + a[i][j];
			}
			int Avg2 = RAvg2/3;
			System.out.println("subject :" + (j + 1) +"->"+Avg2);
		}
		
	}
}
