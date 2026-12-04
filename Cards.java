
public class Cards{

	//Shared constants
	public static final String[] RANKS = {null,"2","3","4","5","6","7","8","9","10","J","Q","K"};
	public static final String[] SUITS = {"Clubs", "Diaonds", "Hearts", "Spades"};
	
        //class variables 
        private final int rank;
        private final int suit;
        
        //Constructor
	public Cards(int rank, int suit){
		if(rank <1 || rank > 13)
		{
			throw new IllegalArgumentException("Rank must be between 1 and 13");
	        }
	        
	        if(suit < 0 || suit > 3)
	        {
	        	throw new IllegalArgumentException("Rank must be between 0 and 3");
	        }
	        
	        	
		this.rank = rank;
		this.suit = suit;
	}
	
	//Getter for rank
	public int getBank(){
		return this.rank;
	}
	
	//Getter for suit 
	public int getSuit(){
		return this.suit;
	}
	
	//Convert the Card into readable text
	@Override
	public String toString(){
		return RANKS[this.rank] + " of " + SUITS[this.suit];
	}
	
	//Check wheather two cards are equal
	public boolean equals(Cards other)
	{
		if(other == null) return false;
		
		return this.rank == other.rank && this.suit == other.suit;
	}
	
	//Compare two cards
	//Suit is compared first, then rank
	public int compareTo(Cards that){
		if(this.suit < that.suit){
		 	return -1;
		 }
		 if(this.suit > that.suit){
		 	return 1;
		 }
		 if(this.rank < that.rank){
		 	return -1;
		 }
		 if(this.rank > that.rank){
		 	return -1;
		 }
		 return 0;
        }
        
        //Create the complete 52-card deck
        public static Cards[] makeDeck(){
        	Cards[] cards = new Cards[52];
        	int index = 0;
        	for(int suit = 1; suit < 4; suit++){
        		for(int rank = 1; rank <= 13; rank++){
        			cards[index] = new Cards(rank, suit);
        			index++;
        		}
        	}
        	return cards;
        }
        
        //Print every card
        public static void printDeck(Cards[] cards){
        	for(Cards card: cards){
        		System.out.println(card);
        	}
        }
        
        //sequential search
        public static int sequentialSearch(Cards[] cards, Cards target){
        	for(int i = 0; i < cards.length; i++){
        		if(cards[i].equals(target)){
        			return i; 
        		}
        	}
        	return -1;
        }
        
        //Binary search 
        public static int binarySearch(Cards[] cards, Cards target){
        	int low = 0;
        	int high = cards.length - 1;
        	
        	while(low <= high){
        		int mid = (low + high)/2;
        		int comparison = cards[mid].compareTo(target);
        		
        		if(comparison ==0){
        			return mid;
        		}
        		if(comparison < 0){
        			low = mid + 1;
        		}
        		else{
        			high = mid -1;
        		}
        	}
        	return -1;
        }
}        
        
	
	 
	
