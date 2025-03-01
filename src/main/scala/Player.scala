import scala.collection.mutable.Buffer

class Player(playerName: String):

  val name: String = playerName
  val table: Table = ???
  val hand: Buffer[Card] = Buffer()
  val collectedCards: Buffer[Card] = Buffer()
  val points: Int = 0
  val mökki: Int = 0

  // TODO: Use Set or something else
  def cardsThatCanBePlayed: Set[Card] = Set()

  def dealCards: Unit = ???
  
  def playCard(card: Card): Boolean = ???

  def pickCard(cards: Set[Card]): Boolean = ???

  private def cardsThatCanBePicked(card: Card): Set[Set[Card]] = ???

  def placeCard(card: Card): Boolean = ???

  private def isCardPlayable(card: Card): Boolean = ???
  
  def clearTable: Boolean = ???
  
 
  
