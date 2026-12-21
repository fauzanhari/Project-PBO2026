import java.util.ArrayList;
import java.util.List;

public abstract class Player {
    protected String name;
    protected List<Card> hand = new ArrayList<>();
    protected boolean saidUno;

    public Player(String name) {
        this.name = name;
    }

    public String getName() { 
        return name; 
    }

    public List<Card> getHand() { 
        return hand; 
    }

    public void addCard(Card card) { 
        hand.add(card);   
    }
    
    public void removeCard(Card card) { 
        hand.remove(card); 
    }
    
    public int getHandSize() { 
        return hand.size(); 
    }

    public void sayUno() { 
        saidUno = true; 
    }

    public boolean isSaidUno() { 
        return saidUno; 
    }
    
    public void resetUno() { 
        saidUno = false; 
    }

    public abstract Card chooseCard(Card top, CardColor activeColor);
    public abstract CardColor chooseColor();
}
