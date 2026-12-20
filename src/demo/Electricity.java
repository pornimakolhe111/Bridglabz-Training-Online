package demo;

public class Electricity {

	public static void main(String[] args) {
		int a[] = {180, 220, 195, 310, 275, 200};
		int average = 0;
		int max= 0;
		int count = 0;
		int index = 0;
		
		for(int i =0; i < a.length; i++) {
			average = average + a[i];
			
			if(a[i] >max) {
				max = a[i];
				index = i;
			}
			
		}
		double Average = average/6;
		System.out.println("6 month Avaerage : "+ Average);
		System.out.println("Peak Month :" +"Month" + (index + 1)+" -> " + max);
		
		for(int i = 0; i < a.length; i++) {
			if(a[i] > Average) {
				count++;
			}
		}
		System.out.println("Above-Average Mos :"+ count);
		
	}
}
