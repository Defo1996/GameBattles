package ru.netology;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class GameTest {
    private Game game = new Game();
    private Player player1 = new Player(1, "Alice", 10);
    private Player player2 = new Player(2, "Bob", 5);
    private Player player3 = new Player(3, "Charlie", 10);

    @Test
    void testRound_Player1NotRegistered_ThrowsException() {
        game.register(player2);
        assertThrows(NotRegisteredException.class, () ->
                game.round("Alice", "Bob")
        );
    }

    @Test
    void testRound_Player2NotRegistered_ThrowsException() {
        game.register(player1);
        assertThrows(NotRegisteredException.class, () ->
                game.round("Alice", "Charlie")
        );
    }

    @Test
    void testRound_BothPlayersNotRegistered_ThrowsException() {
        assertThrows(NotRegisteredException.class, () ->
                game.round("Alice", "Bob")
        );
    }

    @Test
    void testRound_FirstPlayerWins() {
        game.register(player1);
        game.register(player2);
        Assertions.assertEquals(1, game.round("Alice", "Bob"),
                "Первый игрок (Alice, сила 10) должен победить второго (Bob, сила 5)");
    }

    @Test
    void testRound_SecondPlayerWins() {
        game.register(player2);
        game.register(player1);
        Assertions.assertEquals(2, game.round("Bob", "Alice"),
                "Второй игрок (Alice, сила 10) должен победить первого (Bob, сила 5)");
    }

    @Test
    void testRound_Draw() {
        game.register(player1);
        game.register(player3);
        Assertions.assertEquals(0, game.round("Alice", "Charlie"),
                "При одинаковой силе игроков (10 vs 10) должен быть ничейный результат");
    }
}
