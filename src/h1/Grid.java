package h1;

public class Grid {
	private Cell [][] gridArray;

	public Cell[][] getGridArray() {
		return gridArray;
	}

	public Grid(Cell[] cells, int gridRows, int gridCols) {
        this.gridArray = new Cell[gridRows][gridCols];

        for (int i = 0; i < gridRows; i++) {
            for (int j = 0; j < gridCols; j++) {
                this.gridArray[i][j] = new Cell(i, j);
            }
        }

        if (cells != null) {
            for (Cell startCell : cells) {
                int r = startCell.getIndexRow();
                int c = startCell.getIndexCol();

                if (r >= 0 && r < gridRows && c >= 0 && c < gridCols) {
                    this.gridArray[r][c].setAlive(true);
                }
            }
        }

        for (int i = 0; i < gridRows; i++) {
            for (int j = 0; j < gridCols; j++) {
                this.gridArray[i][j].countLivingNeighbors(this.gridArray);
            }
        }
    }
	
	
	public void computeNextGen() {
	    for (int i = 0; i < gridArray.length; i++) {
	        for (int j = 0; j < gridArray[i].length; j++) {
	            gridArray[i][j].setAlive(gridArray[i][j].isAliveNextGen());
	        }
	    }

	    for (int i = 0; i < gridArray.length; i++) {
	        for (int j = 0; j < gridArray[i].length; j++) {
	            gridArray[i][j].countLivingNeighbors(this.gridArray);
	        }
	    }
	}
	
	public void computeGeneration(int n) {
	    

	    for (int i = 0; i < n; i++) {
	        computeNextGen();
	    }
	}
	
	
}