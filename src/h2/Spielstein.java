package h2;

public class Spielstein {
	private int currentRow;
	private int currentCol;
	private Spielbrett brett;
	
	public int getCurrentRow() {
		return currentRow;
	}
	public void setCurrentRow(int currentRow) {
		this.currentRow = currentRow;
	}
	public int getCurrentCol() {
		return currentCol;
	}
	public void setCurrentCol(int currentCol) {
		this.currentCol = currentCol;
	}
	public Spielbrett getBrett() {
		return brett;
	}
	public void setBrett(Spielbrett brett) {
		this.brett = brett;
	}
	
	public Spielstein(Spielbrett brett, int indexRow, int indexCol) {
		this.currentRow = indexRow; 
	    this.currentCol = indexCol;
		this.brett = brett;
		}
	
	private boolean movesOut() {
		Feld aktuellesFeld = this.brett.getBrett()[this.currentRow][this.currentCol];
		char direction = aktuellesFeld.getDirection();
		
		if (direction == 'U') {
            return (this.currentRow == 0);
        } else if (direction == 'D') {
            return (this.currentRow == this.brett.getDim() - 1);
        } else if (direction == 'L') {
            return (this.currentCol == 0);
        } else if (direction == 'R') {
            return (this.currentCol == this.brett.getDim() - 1);
        }
        return false;
    	}
	
	public void go(int n) {
		for(int i = 0; i<n; i++) {
			Feld aktuellesFeld = this.brett.getBrett()[this.currentRow][this.currentCol];
		
		if (aktuellesFeld.isBoese()) {
            
            return; 
        }
		if ( movesOut()) {
			return;
		}
		
		char dir = aktuellesFeld.getDirection();
        if (dir == 'U') {
            this.currentRow--;
        } else if (dir == 'D') {
            this.currentRow++;
        } else if (dir == 'L') {
            this.currentCol--;
        } else if (dir == 'R') {
            this.currentCol++;
        }
		}
	
		
	}
		
	
	
	

}
