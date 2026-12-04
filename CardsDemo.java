import java.util.Arrays; 

public class CardsDemo{


   public static void main(String[] args) {

        // ------------------------------------
        // 1. Create individual Card objects
        // ------------------------------------

        Cards card1 = new Cards(3, 0);
        Cards card2 = new Cards(11, 1);

        System.out.println("Card 1: " + card1);
        System.out.println("Card 2: " + card2);

        System.out.println();


        // ------------------------------------
        // 2. Get rank and suit
        // ------------------------------------

        System.out.println("Card 1 rank: " + card1.getRank());
        System.out.println("Card 1 suit: " + card1.getSuit());

        System.out.println();


        // ------------------------------------
        // 3. Compare cards
        // ------------------------------------

        int result = card1.compareTo(card2);

        if (result < 0) {
            System.out.println(card1 + " comes before " + card2);
        } else if (result > 0) {
            System.out.println(card1 + " comes after " + card2);
        } else {
            System.out.println("The cards are equal.");
        }

        System.out.println();


        // ------------------------------------
        // 4. Check equality
        // ------------------------------------

        Cards card3 = new Cards(3, 0);

        System.out.println(
            "card1 equals card3: " + card1.equals(card3)
        );

        System.out.println();


        // ------------------------------------
        // 5. Create a 52-card array
        // ------------------------------------

        Cards[] cards = makeDeck();

        System.out.println("Number of cards: " + cards.length);

        System.out.println();


        // ------------------------------------
        // 6. Print the deck
        // ------------------------------------

        System.out.println("Complete deck:");

        printDeck(cards);

        System.out.println();


        // ------------------------------------
        // 7. Sequential search
        // ------------------------------------

        Cards target = new Cards(11, 0);

        int sequentialResult =
            sequentialSearch(cards, target);

        System.out.println(
            "Sequential search result: " + sequentialResult
        );

        System.out.println();


        // ------------------------------------
        // 8. Binary search
        // ------------------------------------

        int binaryResult =
            binarySearch(cards, target);

        System.out.println(
            "Binary search result: " + binaryResult
        );

        System.out.println();


        // ------------------------------------
        // 9. Search for a card that doesn't exist
        // ------------------------------------

        Cards missing = new Cards(13, 3);

        int missingResult =
            binarySearch(cards, missing);

        System.out.println(
            "Search result for " + missing + ": "
            + missingResult
        );

        System.out.println();


        // ------------------------------------
        // 10. Arrays.toString()
        // ------------------------------------

        System.out.println("Array representation:");

        System.out.println(Arrays.toString(cards));
    }
}