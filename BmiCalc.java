
public class BmiCalc {
	
	double bmi(Data data) {
		return data.weight / (data.height * data.height);
	}

	
	void judgeBmi(double b) {
		System.out.println("BMIは" + b );
		if(b < 18.5) {
			System.out.println("やせ型です");
		}else if(b < 25) {
			System.out.println("普通です");
		}else {
			System.out.println("肥満です");
		}
		
		
		
	}
	
}
