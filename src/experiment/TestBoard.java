package experiment;

import java.util.HashSet;
import java.util.Set;

public class TestBoard {

	private TestBoardCell[][] grid = new TestBoardCell[4][4];
	private Set<TestBoardCell> targets = new HashSet<>();

	public TestBoard() {

		for (int i = 0; i < 4; i++) {
			for (int j = 0; j < 4; j++) {
				grid[i][j] = new TestBoardCell(i, j);
			}
		}
	}

	public void calcTargets(TestBoardCell startCell, int pathLength) {
		targets.clear();
	}

	public TestBoardCell getCell(int row, int col) {
		return grid[row][col];
	}

	public Set<TestBoardCell> getTargets() {
		return targets;
	}
}
