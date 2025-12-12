import java.util.*;
import java.util.stream.Collectors;

// Перечисление для мастей карт
enum Suit {
    HEARTS("♥"),
    DIAMONDS("♦"),
    CLUBS("♣"),
    SPADES("♠");

    private final String symbol;

    Suit(String symbol) {
        this.symbol = symbol;
    }

    public String getSymbol() {
        return symbol;
    }
}

// Перечисление для достоинств карт
enum Rank {
    TWO("2", 2),
    THREE("3", 3),
    FOUR("4", 4),
    FIVE("5", 5),
    SIX("6", 6),
    SEVEN("7", 7),
    EIGHT("8", 8),
    NINE("9", 9),
    TEN("10", 10),
    JACK("J", 11),
    QUEEN("Q", 12),
    KING("K", 13),
    ACE("A", 14);

    private final String name;
    private final int value;

    Rank(String name, int value) {
        this.name = name;
        this.value = value;
    }

    public String getName() {
        return name;
    }

    public int getValue() {
        return value;
    }
}

// Класс представляющий одну карту
class Card {
    private final Suit suit;
    private final Rank rank;

    public Card(Suit suit, Rank rank) {
        this.suit = suit;
        this.rank = rank;
    }

    public Suit getSuit() {
        return suit;
    }

    public Rank getRank() {
        return rank;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Card card = (Card) o;
        return suit == card.suit && rank == card.rank;
    }

    @Override
    public int hashCode() {
        return Objects.hash(suit, rank);
    }

    @Override
    public String toString() {
        return rank.getName() + suit.getSymbol();
    }
}

// Основной класс колоды карт
public class Deck {
    private final List<Card> cards;
    private final Set<Card> activeCards;

    // Конструктор для создания стандартной колоды из 52 карт
    public Deck() {
        this.cards = new ArrayList<>();
        this.activeCards = new HashSet<>();
        initializeDeck();
    }

    // Инициализация стандартной колоды
    private void initializeDeck() {
        for (Suit suit : Suit.values()) {
            for (Rank rank : Rank.values()) {
                Card card = new Card(suit, rank);
                cards.add(card);
                activeCards.add(card);
            }
        }
    }

    // Перетасовка колоды
    public void shuffle() {
        Collections.shuffle(cards);
    }

    // Взятие верхней карты из колоды
    public Card dealCard() {
        if (cards.isEmpty()) {
            throw new IllegalStateException("Колода пуста");
        }
        Card card = cards.remove(cards.size() - 1);
        activeCards.remove(card);
        return card;
    }

    // Взятие нескольких карт
    public List<Card> dealCards(int count) {
        if (count > cards.size()) {
            throw new IllegalArgumentException("Запрошено больше карт, чем есть в колоде");
        }
        
        List<Card> dealtCards = new ArrayList<>();
        for (int i = 0; i < count; i++) {
            dealtCards.add(dealCard());
        }
        return dealtCards;
    }

    // Возврат карты в колоду с проверкой на дублирование
    public boolean returnCard(Card card) {
        // Проверяем, есть ли уже такая карта в колоде
        if (activeCards.contains(card)) {
            return false; // Карта уже в колоде
        }
        
        cards.add(card);
        activeCards.add(card);
        return true;
    }

    // Возврат нескольких карт в колоду
    public List<Card> returnCards(List<Card> cardsToReturn) {
        List<Card> successfullyReturned = new ArrayList<>();
        
        for (Card card : cardsToReturn) {
            if (returnCard(card)) {
                successfullyReturned.add(card);
            }
        }
        
        return successfullyReturned;
    }

    // Проверка наличия карты в колоде
    public boolean containsCard(Card card) {
        return activeCards.contains(card);
    }

    // Получение количества карт в колоде
    public int getCardCount() {
        return cards.size();
    }

    // Проверка пуста ли колода
    public boolean isEmpty() {
        return cards.isEmpty();
    }

    // Очистка колоды и создание новой стандартной колоды
    public void reset() {
        cards.clear();
        activeCards.clear();
        initializeDeck();
    }

    // Получение копии списка карт в колоде (без возможности модификации)
    public List<Card> getCards() {
        return Collections.unmodifiableList(new ArrayList<>(cards));
    }

    // Сортировка колоды по масти и достоинству
    public void sort() {
        cards.sort((c1, c2) -> {
            int suitCompare = c1.getSuit().compareTo(c2.getSuit());
            if (suitCompare != 0) return suitCompare;
            return Integer.compare(c1.getRank().getValue(), c2.getRank().getValue());
        });
    }

    @Override
    public String toString() {
        return cards.stream()
                .map(Card::toString)
                .collect(Collectors.joining(", "));
    }

    // Пример использования
    public static void main(String[] args) {
        Deck deck = new Deck();
        System.out.println("Новая колода:");
        System.out.println(deck);
        System.out.println("Карт в колоде: " + deck.getCardCount());
        
        System.out.println("\nПеретасовка колоды:");
        deck.shuffle();
        System.out.println(deck);
        
        System.out.println("\nРаздача 5 карт:");
        List<Card> hand = deck.dealCards(5);
        System.out.println("Карты на руке: " + hand);
        System.out.println("Осталось в колоде: " + deck.getCardCount());
        
        System.out.println("\nПопытка вернуть одну карту:");
        Card cardToReturn = hand.get(0);
        if (deck.returnCard(cardToReturn)) {
            System.out.println("Карта " + cardToReturn + " возвращена в колоду");
        } else {
            System.out.println("Карта " + cardToReturn + " уже в колоде");
        }
        
        System.out.println("\nСортировка колоды:");
        deck.sort();
        System.out.println(deck);
        
        System.out.println("\nПопытка вернуть все карты из руки:");
        List<Card> returned = deck.returnCards(hand);
        System.out.println("Успешно возвращено: " + returned.size() + " карт");
        System.out.println("Теперь в колоде: " + deck.getCardCount() + " карт");
        
        System.out.println("\nСброс колоды:");
        deck.reset();
        System.out.println("Карт в колоде после сброса: " + deck.getCardCount());
    }
}