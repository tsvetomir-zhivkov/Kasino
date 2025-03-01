import scala.collection.mutable.Buffer

class Player(val name: String):

  var table: Table = null
  val hand: Buffer[Card] = Buffer()
  val collectedCards: Buffer[Card] = Buffer()
  val points: Int = 0
  val mökki: Int = 0

  // TODO: I will use maybe Card* instead of Set[Cards]
  def cardsThatCanBePlayed: Set[Card] = Set()

  // dealingCards if there were ONLY two players
  def dealCards(): Unit =
    val deck = table.cardDeck
    table.p2.pickCard(deck.take, deck.take)
    table.p1.pickCard(deck.take, deck.take)
    table.putCard(deck.take, deck.take)
    table.p2.pickCard(deck.take, deck.take)
    table.p1.pickCard(deck.take, deck.take)
    table.putCard(deck.take, deck.take)


  
  //def playCard(card: Card): Boolean = ???

  def pickCard(cards: Card*) = hand ++= cards

  //private def cardsThatCanBePicked(card: Card): Set[Set[Card]] = ???

  //def placeCard(card: Card): Boolean = ???

  //private def isCardPlayable(card: Card): Boolean = ???

  //def clearTable: Boolean = ???
  
 
  
