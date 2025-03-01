import scala.collection.mutable.Buffer

class Table:

  //val dealer: Player = Player("Stefan")

  val cardsOnTable: Buffer[Card] = Buffer()

  val chosenCards: Buffer[Card] = Buffer()

  val cardDeck = Deck

  def shuffleCards() = cardDeck.shuffleDeck()
