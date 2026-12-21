import javax.swing.SwingWorker;

public class BotTurnWorker extends SwingWorker<Card, Void> {
    private Game game;
    private GameFrame frame;

    public BotTurnWorker(Game game, GameFrame frame) {
        this.game = game;
        this.frame = frame;
    }

    @Override
    protected Card doInBackground() throws Exception {
        Thread.sleep(2000);   // jeda giliran bot (2 detik)
        while (game.isPaused() && !game.isStopped()) {
            Thread.sleep(200);   // tunggu selama permainan dijeda
        }
        return game.getCurrentPlayer().chooseCard(game.getTopCard(), game.getActiveColor());
    }

    @Override
    protected void done() {
        try {
            Card kartu = get();
            if (game.isStopped()) return;   // pemain sudah keluar pertandingan
            Player bot = game.getCurrentPlayer();
            if (kartu == null) {
                game.drawCard(bot);
            } else {
                if (bot.getHandSize() == 2) {
                    bot.sayUno();   // bot tidak pernah lupa UNO
                }
                game.playCard(bot, kartu);
            }
            frame.refreshView();
            if (game.isGameOver()) {
                frame.saveResult();
            } else {
                frame.runBotTurn();
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
