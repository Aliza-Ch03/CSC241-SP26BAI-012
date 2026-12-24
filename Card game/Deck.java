import java.util.Random;

public class Deck{
    private Card[] cards;
    private int nextCard;
  
    public Deck(){
    cards = new Card[52];
    int index = 0;
    for(Suit s : Suit.values()){
      for(Rank r : Rank.values()){
        cards[index] = new Card(s,r);
        index++;
}
}
    nextCard=0;
}
  
    public void shuffle(){
     Random rand = new Random();
     for(int i = 0; i < cards.length; i++){
        int j= rand.nextInt(cards.length);
        Card temp = cards[i];
        cards[i] = cards [j];
        cards[j]=temp;
}
   nextCard = 0 ;
 }
     public Card dealCard(){
      if(nextCard <cards. length){
      return cards[nextCard++];
    }
     return null;
}
    public int  getremainingCards(){
        return cards.length - nextCard;
}
}

      
  
     