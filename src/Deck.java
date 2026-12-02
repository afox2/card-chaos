import java.util.ArrayList;
import java.util.Collections;
import java.util.Stack;

public class Deck {
    private int maxSize;
    private Stack<Card> cards;

    public Deck(int maxSize) {
        this.maxSize = maxSize;
        this.cards = new Stack<>();
    }

    public Deck(int maxSize, Stack<Card> cards) {
        this.maxSize = maxSize;
        this.cards = cards;
    }

    public int getSize() {
        return cards.size();
    }

    public int getMaxSize() {
        return maxSize;
    }

    public void addCard(Card card) {
        if (cards.size() < maxSize) {
            cards.push(card);
        } else {
            System.out.println("Deck is full. Cannot add more cards.");
        }
    }

    void addCardToPile(Card card) {
        cards.push(card);
    }

    public void shuffle() {
        ArrayList<Card> cardList = new ArrayList<>(cards);
        Stack<Card> tempStack = new Stack<>();
        Collections.shuffle(cardList);
        while (!cardList.isEmpty()) {
            tempStack.push(cardList.remove(0));
        }
        cards = tempStack;
        printDeck();
    }

    public void printDeck() {
        System.out.println("Deck contents:");
        for (Card card : cards) {
            System.out.println(card);
        }
    }

    public Card getCard(int index) {
        if (index >= 0 && index < cards.size()) {
            return cards.get(index);
        } else {
            System.out.println("Index out of bounds.");
            return null;
        }
    }

    public Card getCard() {
        if(!cards.isEmpty()){
            return cards.pop();
        }
        else{
            System.out.println("Deck is empty.");
            return null;
        }
    }

    public Card peek() {
        if (cards.isEmpty()) {
            return null;
        }
        return cards.peek();
    }
}
