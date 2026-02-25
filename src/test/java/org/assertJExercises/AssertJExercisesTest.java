package org.assertJExercises;


import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.*;

public class AssertJExercisesTest {

    //Ejericio 1
    @Test
    void should_assert_integer_values_are_equals() {

        IntegerBox a = new IntegerBox(2);
        IntegerBox b = new IntegerBox(2);

        assertThat(a.getValue()).isEqualTo(b.getValue());
    }

    @Test
    void should_assert_two_integer_values_are_not_equals() {
        IntegerBox a = new IntegerBox(22);
        IntegerBox b = new IntegerBox(2);

        assertThat(a.getValue()).isNotEqualTo(b.getValue());
    }
}
