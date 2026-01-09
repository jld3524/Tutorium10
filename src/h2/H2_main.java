package h2;

public class H2_main {

	public static void main(String[] args) {

		Spielbrett meinBrett = new Spielbrett(10);

		for (int i = 0; i < meinBrett.getDim() ; i++) {
			for (int j = 0; j < meinBrett.getDim() ; j++) {
				meinBrett.getBrett()[i][j] = new Feld(false, 'R');
			}
		}
		
		Spielstein stein = new Spielstein(meinBrett, 0, 1);
		
		System.out.println("Startposition: " + stein.getCurrentRow() + "|" + stein.getCurrentCol());
        stein.go(1000);
        System.out.println("Endposition nach 1000 Schritten: " + stein.getCurrentRow() + "|" + stein.getCurrentCol());
        
        
        

	}
}
