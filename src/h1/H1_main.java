package h1;

public class H1_main {
	public static void main(String[] args) {

		Cell[] startCells = { new Cell(0, 4), new Cell(1, 1), new Cell(2, 2), new Cell(2, 3), new Cell(3, 1),
				new Cell(3, 2) };

		Grid grid = new Grid(startCells, 4, 5);

		System.out.println("Ausgangszustand (Generation 0):");
		display(grid);

		grid.computeGeneration(1);
		System.out.println("\nNach 1 Generation (computeGeneration(1)):");
		display(grid);

		grid.computeGeneration(1);
		System.out.println("\nNach 2 Generationen insgesamt:");
		display(grid);
	}

	public static void display(Grid grid) {
		Cell[][] array = grid.getGridArray();
		for (int i = 0; i < array.length; i++) {
			for (int j = 0; j < array[i].length; j++) {
				System.out.print(array[i][j].isAlive() ? "1 " : "0 ");
			}
			System.out.println();
		}
	}
}