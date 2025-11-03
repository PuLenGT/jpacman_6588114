package nl.tudelft.jpacman.board;

import org.junit.jupiter.api.Test;
import static org.assertj.core.api.Assertions.assertThat;

/**
 * Verifies a minimal valid 1×1 board.
 */
class BoardTest {
    @Test
    void squareAt_onValidBoard_returnsSquare() {
        Square[][] grid = { { new BasicSquare() } }; // 1×1 valid
        Board board = new Board(grid);

        assertThat(board.squareAt(0, 0)).isInstanceOf(BasicSquare.class);
    }

    @Test
    void oneByOneBoardIsValid() {
        Square[][] grid = new Square[][] { { new BasicSquare() } };
        Board board = new Board(grid);

        // Act & Assert
        assertThat(board.getWidth()).isEqualTo(1);
        assertThat(board.getHeight()).isEqualTo(1);
        assertThat(board.squareAt(0, 0)).isInstanceOf(BasicSquare.class);
        assertThat(board.withinBorders(0, 0)).isTrue();
        assertThat(board.invariant()).isTrue();
    }
}
