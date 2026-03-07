package tests;

import experiment.TestBoard;
import experiment.TestBoardCell;

import java.util.HashSet;
import java.util.Set;
import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class BoardTestExp {

        private TestBoard board;

        @BeforeEach
        void setUp() throws Exception {
                board = new TestBoard();
        }

        @Test
        public void testAdjacencyEdge3_1() {
                TestBoardCell cell = board.getCell(3, 1);
                Set<TestBoardCell> list = cell.getAdjList();

                Set<TestBoardCell> expectedAdjacencies = new HashSet<TestBoardCell>();
                expectedAdjacencies.add(board.getCell(2, 1));
                expectedAdjacencies.add(board.getCell(3, 0));
                expectedAdjacencies.add(board.getCell(3, 2));
                assertEquals(expectedAdjacencies, list);
        }

        @Test
        public void testAdjacencyCorner3_3() {
                TestBoardCell cell = board.getCell(3, 3);
                Set<TestBoardCell> list = cell.getAdjList();

                Set<TestBoardCell> expectedAdjacencies = new HashSet<TestBoardCell>();
                expectedAdjacencies.add(board.getCell(3, 2));
                expectedAdjacencies.add(board.getCell(2, 3));
                assertEquals(expectedAdjacencies, list);
        }

        @Test
        public void testAdjacencyEdge1_3() {
                TestBoardCell cell = board.getCell(1, 3);
                Set<TestBoardCell> list = cell.getAdjList();

                Set<TestBoardCell> expectedAdjacencies = new HashSet<TestBoardCell>();
                expectedAdjacencies.add(board.getCell(0, 3));
                expectedAdjacencies.add(board.getCell(1, 2));
                expectedAdjacencies.add(board.getCell(2, 3));
                assertEquals(expectedAdjacencies, list);
        }

        @Test
        public void testAdjacencyCorner0_0() {
                TestBoardCell cell = board.getCell(0, 0);
                Set<TestBoardCell> list = cell.getAdjList();

                Set<TestBoardCell> expectedAdjacencies = new HashSet<TestBoardCell>();
                expectedAdjacencies.add(board.getCell(0, 1));
                expectedAdjacencies.add(board.getCell(1, 0));
                assertEquals(expectedAdjacencies, list);
        }

        @Test
        public void testAdjacencyMiddle1_1() {
                TestBoardCell cell = board.getCell(1, 1);
                Set<TestBoardCell> list = cell.getAdjList();

                Set<TestBoardCell> expectedAdjacencies = new HashSet<TestBoardCell>();
                expectedAdjacencies.add(board.getCell(1, 0));
                expectedAdjacencies.add(board.getCell(0, 1));
                expectedAdjacencies.add(board.getCell(2, 1));
                expectedAdjacencies.add(board.getCell(1, 2));
                assertEquals(expectedAdjacencies, list);
        }

        @Test
        public void testTargetsNormal1() {
                TestBoardCell startingCell = board.getCell(2, 2);
                board.calcTargets(startingCell, 1);
                Set<TestBoardCell> targets = board.getTargets();

                Set<TestBoardCell> expectedTargets = new HashSet<TestBoardCell>();
                expectedTargets.add(board.getCell(1, 2));
                expectedTargets.add(board.getCell(2, 1));
                expectedTargets.add(board.getCell(3, 2));
                expectedTargets.add(board.getCell(2, 3));

                assertEquals(expectedTargets, targets);
        }

        @Test
        public void testTargetsNormal5() {
                TestBoardCell startingCell = board.getCell(2, 2);
                board.calcTargets(startingCell, 5);
                Set<TestBoardCell> targets = board.getTargets();

                Set<TestBoardCell> expectedTargets = new HashSet<TestBoardCell>();
                expectedTargets.add(board.getCell(0, 1));
                expectedTargets.add(board.getCell(0, 3));
                expectedTargets.add(board.getCell(1, 0));
                expectedTargets.add(board.getCell(1, 2));
                expectedTargets.add(board.getCell(2, 1));
                expectedTargets.add(board.getCell(2, 3));
                expectedTargets.add(board.getCell(3, 0));
                expectedTargets.add(board.getCell(3, 2));

                assertEquals(expectedTargets, targets);
        }

        @Test
        public void testTargetsNormal6() {
                TestBoardCell startingCell = board.getCell(2, 2);
                board.calcTargets(startingCell, 6);
                Set<TestBoardCell> targets = board.getTargets();

                Set<TestBoardCell> expectedTargets = new HashSet<TestBoardCell>();
                expectedTargets.add(board.getCell(0, 1));
                expectedTargets.add(board.getCell(0, 3));
                expectedTargets.add(board.getCell(1, 0));
                expectedTargets.add(board.getCell(1, 2));
                expectedTargets.add(board.getCell(2, 1));
                expectedTargets.add(board.getCell(2, 3));
                expectedTargets.add(board.getCell(3, 0));
                expectedTargets.add(board.getCell(3, 2));

                assertEquals(expectedTargets, targets);
        }

        @Test
        public void testTargetsCorner1() {
                TestBoardCell startingCell = board.getCell(3, 3);
                board.calcTargets(startingCell, 1);
                Set<TestBoardCell> targets = board.getTargets();

                Set<TestBoardCell> expectedTargets = new HashSet<TestBoardCell>();
                expectedTargets.add(board.getCell(3, 2));
                expectedTargets.add(board.getCell(2, 3));

                assertEquals(expectedTargets, targets);
        }

        @Test
        public void testTargetsOccupied1() {
                TestBoardCell startingCell = board.getCell(2, 2);
                board.calcTargets(startingCell, 1);

                board.getCell(3, 2).setOccupied(true);

                Set<TestBoardCell> targets = board.getTargets();

                Set<TestBoardCell> expectedTargets = new HashSet<TestBoardCell>();
                expectedTargets.add(board.getCell(1, 2));
                expectedTargets.add(board.getCell(2, 1));
                expectedTargets.add(board.getCell(2, 3));

                assertEquals(expectedTargets, targets);
        }

        @Test
        public void testTargetsOccupied5() {
                TestBoardCell startingCell = board.getCell(2, 2);
                board.calcTargets(startingCell, 5);

                board.getCell(3, 2).setOccupied(true);

                Set<TestBoardCell> targets = board.getTargets();

                Set<TestBoardCell> expectedTargets = new HashSet<TestBoardCell>();
                expectedTargets.add(board.getCell(0, 0));
                expectedTargets.add(board.getCell(0, 2));
                expectedTargets.add(board.getCell(1, 1));
                expectedTargets.add(board.getCell(1, 3));
                expectedTargets.add(board.getCell(2, 0));
                expectedTargets.add(board.getCell(3, 1));
                expectedTargets.add(board.getCell(3, 3));

                assertEquals(expectedTargets, targets);
        }

        @Test
        public void testTargetsRoom5() {
                TestBoardCell startingCell = board.getCell(2, 2);
                board.calcTargets(startingCell, 5);
                board.getCell(1, 3).setRoom(true);
                Set<TestBoardCell> targets = board.getTargets();

                Set<TestBoardCell> expectedTargets = new HashSet<TestBoardCell>();
                expectedTargets.add(board.getCell(0, 1));
                expectedTargets.add(board.getCell(0, 3));
                expectedTargets.add(board.getCell(1, 0));
                expectedTargets.add(board.getCell(1, 2));
                expectedTargets.add(board.getCell(1, 3));
                expectedTargets.add(board.getCell(2, 1));
                expectedTargets.add(board.getCell(2, 3));
                expectedTargets.add(board.getCell(3, 0));
                expectedTargets.add(board.getCell(3, 2));

                assertEquals(expectedTargets, targets);
        }
}
