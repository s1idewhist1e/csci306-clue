package experiment;

import java.util.HashSet;
import java.util.Set;

public class TestBoardCell {

	private int row;
	private int col;
	private Set<TestBoardCell> adjList = new HashSet<>();
	private boolean room;
	private boolean occupied;

	public TestBoardCell(int r, int c) {
		row = r;
		col = c;
	}

	public void addAdjacency(TestBoardCell cell) {
		adjList.add(cell);
	}

	public Set<TestBoardCell> getAdjList() {
		return adjList;
	}

	public void setRoom(boolean r) {
		room = r;
	}

	public boolean isRoom() {
		return room;
	}

	public void setOccupied(boolean o) {
		occupied = o;
	}

	public boolean getOccupied() {
		return occupied;
	}

	public int getRow() {
		return row;
	}

	public int getCol() {
		return col;
	}
}