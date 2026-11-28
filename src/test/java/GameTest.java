import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class GameTest {

    @Test
    public void testWhenSecondPlayerWin() {
        Player ivan = new Player(13, "Иван", 115);
        Player sergei = new Player(54, "Сергей", 90);
        Game game = new Game();

        game.register(ivan);
        game.register(sergei);
        int actual = game.round("Сергей", "Иван");
        int expected = 2;

        Assertions.assertEquals(expected, actual);
    }

    @Test
    public void testWhenFirstPlayerWin() {
        Player sergei = new Player(54, "Сергей", 90);
        Player ivan = new Player(13, "Иван", 115);
        Game game = new Game();

        game.register(sergei);
        game.register(ivan);
        int actual = game.round("Иван", "Сергей");
        int expected = 1;

        Assertions.assertEquals(expected, actual);
    }

    @Test
    public void testWhenStrengthsEqual() {
        Player ivan = new Player(13, "Иван", 100);
        Player sergei = new Player(54, "Сергей", 100);
        Game game = new Game();

        game.register(ivan);
        game.register(sergei);
        int actual = game.round("Иван", "Сергей");
        int expected = 0;

        Assertions.assertEquals(expected, actual);
    }

    @Test
    public void testWhenFirstPlayerNotExist() {
        Player ivan = new Player(13, "Иван", 115);
        Game game = new Game();

        game.register(ivan);

        Assertions.assertThrows(NotRegisteredException.class,
                () -> game.round("Кирилл", "Иван")
        );
    }

    @Test
    public void testWhenSecondPlayerNotExist() {
        Player ivan = new Player(13, "Иван", 115);
        Game game = new Game();

        game.register(ivan);

        Assertions.assertThrows(NotRegisteredException.class,
                () -> game.round("Иван", "Кирилл")
        );
    }
}
