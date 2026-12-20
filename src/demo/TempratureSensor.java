package demo;

public class TempratureSensor {
	public static void main(String[] args) {
		int a[] = {4, -15, 6, 9, 7, 11};
		int glitch =0;
		int spike =0;
		int Reading = 1;
		
		for(int i = 0; i < a.length; i++) {
			if(a[i] < -10) {
				glitch = a[i];  
				continue;
			}
			if(a[i] > 8) {
				Reading = Reading + i;
				spike = a[i];
				break;
			}
		}
		System.out.println("Skipped Glitch :" + glitch + "C");
		System.out.println("Danger Spike Halted at Reading :" +Reading + "(" + spike + "C" + ")" );
	}
}
