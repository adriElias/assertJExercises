package org.assertJExercises;


import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.*;

public class AssertJExercisesTest {

    @Test
    void should_assert_integer_values_are_equals() {
        int a = 2;
        int b = 2;
        assertThat(a).isEqualTo(b);
    }

    @Test
    void should_assert_two_integer_values_are_not_equals() {
        int a = 22;
        int b = 2;
        assertThat(a).isNotEqualTo(b);
    }
}
