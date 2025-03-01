import scala.collection.mutable.Buffer

object Deck:
  
  val cards = Buffer[Card](twoOfDiamonds, threeOfDiamonds, fourOfDiamonds, fiveOfDiamonds,
    sixOfDiamonds, sevenOfDiamonds, eightOfDiamonds, nineOfDiamonds, tenOfDiamonds, jackOfDiamonds,
    queenOfDiamonds, kingOfDiamonds, aceOfDiamonds, twoOfClubs, threeOfClubs, fourOfClubs, fiveOfClubs,
    sixOfClubs, sevenOfClubs, eightOfClubs, nineOfClubs, tenOfClubs, jackOfClubs, queenOfClubs, kingOfClubs,
    aceOfClubs, twoOfHearts, threeOfHearts, fourOfHearts, fiveOfHearts, sixOfHearts, sevenOfHearts,
    eightOfHearts, nineOfHearts, tenOfHearts, jackOfHearts, queenOfHearts, kingOfHearts, aceOfHearts,
    twoOfSpades, threeOfSpades, fourOfSpades, fiveOfSpades, sixOfSpades, sevenOfSpades, eightOfSpades,
    nineOfSpades, tenOfSpades, jackOfSpades, queenOfSpades, kingOfSpades, aceOfSpades)
  
  
  def shuffleDeck(): Unit = ???