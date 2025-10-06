
public class BmiApp {

	public static void main(String[] args) {
		
		Data data = new Data();
		data.height = 1.7;
		data.weight = 60.0;
		
		
		BmiCalc calc = new BmiCalc();
		double bmiData = calc.bmi(data);

		calc.judgeBmi(bmiData);
		
		
	}

}
