package com.example.guessing_game;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import java.util.Map;
import static org.assertj.core.api.Assertions.assertThat;

class GameLogicTest {

    @Test
    @DisplayName("Checking for counting P and M")
    void testGameLogic() {
        javaController controller = new javaController();
        Map<String, Object> result = controller.checkGuess("1432", "Test");

        assertThat(result.get("p")).isEqualTo(2);
        assertThat(result.get("m")).isEqualTo(2);
        assertThat(result.get("won")).isEqualTo(false);
    }

    @Test
    @DisplayName("Checking won/lose")
    void testWinCondition() {
        javaController controller = new javaController();
        try {
            java.lang.reflect.Field field = javaController.class.getDeclaredField("botNumber");
            field.setAccessible(true);
            String secret = (String) field.get(controller);

            Map<String, Object> result = controller.checkGuess(secret, "Winner");
            assertThat(result.get("won")).isEqualTo(true);
            assertThat(result.get("p")).isEqualTo(4);

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}