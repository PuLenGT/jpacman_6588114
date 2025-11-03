package nl.tudelft.jpacman.board;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.*;

class OccupantTest {

    private Unit unit;

    @BeforeEach
    void setUp() {
        unit = new BasicUnit();
    }

    @Test
    void noStartSquare() {
        assertThat(unit.hasSquare()).isFalse();
        assertThatExceptionOfType(AssertionError.class)
            .isThrownBy(() -> unit.getSquare());
    }

    @Test
    void testOccupy() {
        Square target = new BasicSquare();

        unit.occupy(target);

        assertThat(unit.hasSquare()).isTrue();
        assertThat(unit.getSquare()).isEqualTo(target);
        assertThat(target.getOccupants()).contains(unit);
    }

    @Test
    void testReoccupy() {
        Square first = new BasicSquare();
        Square second = new BasicSquare();

        unit.occupy(first);
        assertThat(unit.getSquare()).isEqualTo(first);
        assertThat(first.getOccupants()).contains(unit);

        unit.occupy(second);

        assertThat(unit.getSquare()).isEqualTo(second);
        assertThat(second.getOccupants()).contains(unit);
        assertThat(first.getOccupants()).doesNotContain(unit);
    }
}
