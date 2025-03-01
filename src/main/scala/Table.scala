import scala.collection.mutable.Buffer

// Situation where there are only two players
class Table(val p1: Player, val p2: Player):

  //val dealer: Player = Player("Stefan")
  
  
  // all cards on the table
  private val cardsOnTable: Buffer[Card] = Buffer()
  
  val chosenCards: Buffer[Card] = Buffer()

  val cardDeck = Deck

  def shuffleCards() = cardDeck.shuffleDeck()
  
  def putCard(card: Card*): Unit = cardsOnTable ++= card
  
  def takeCard(card: Card*): Unit = ???
  
  def cards = cardsOnTable