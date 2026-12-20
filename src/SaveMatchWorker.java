import javax.swing.SwingWorker;

public class SaveMatchWorker extends SwingWorker<Void, Void> {
    private Game game;
    private MatchDAO matchDAO;

    public SaveMatchWorker(Game game, MatchDAO matchDAO) {
        this.game = game;
        this.matchDAO = matchDAO;
    }

    @Override
    protected Void doInBackground() {
        matchDAO.saveMatch(game);
        return null;
    }

    @Override
    protected void done() {
        System.out.println("Hasil pertandingan tersimpan.");
    }
}
