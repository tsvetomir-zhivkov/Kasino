import scala.collection.mutable.Buffer

class Player(val name: String):

  var table: Table = null
  var hand: Buffer[Card] = Buffer()
  private val collectedCards: Buffer[Card] = Buffer()
  val points: Int = 0
  val mökki: Int = 0

  // TODO: I will use maybe Card* instead of Set[Cards]

  // Method that checks if particular cards can be played
  private def cardsThatCanBePlayed: Set[Card] =
    var tableValues: Seq[Int] = Seq()
    for i <- 1 to table.cards.length do
      tableValues = tableValues ++ table.cards.combinations(i).map( n => n.map( _.getCardValue ).sum )
    tableValues = tableValues.distinct

    val playableCards = this.hand.filter( card => tableValues.contains(card.getCardValue) )
    playableCards.toSet

  // dealingCards if there were ONLY two players
  // this method should be implemented again, I have to use either Seq() or smth else
  def dealCards(): Unit =
    val deck = table.cardDeck
    val (p1, p2) = (table.players.head, table.players(1))
    p2.pickCard(deck.take, deck.take)
    p1.pickCard(deck.take, deck.take)
    table.putCard(deck.take, deck.take)
    p2.pickCard(deck.take, deck.take)
    p1.pickCard(deck.take, deck.take)
    table.putCard(deck.take, deck.take)


  // Method that checks if the played card and the chosen card on the table have the same value
  // Player can pick for example 4 as well as 3 and A with a 4
  private def cardAndTableValue(card: Card, cardsToTake: Seq[Card]): Boolean =
    cardsToTake.map( _.getCardValue ).sum % card.getCardValue == 0

  def playCard(card: Card, cardsToTake: Card*): Boolean =
    if isCardPlayable(card) && cardAndTableValue(card, cardsToTake) then
      this.hand -= card
      table.cards --= cardsToTake
      this.collectedCards ++= cardsToTake += card
      true
    else
      false

  def pickCard(cards: Card*) =
    cards.foreach( n =>
      n.onTable = false
      n.inHand = false)
    hand ++= cards

  //private def cardsThatCanBePicked(card: Card): Set[Set[Card]] = ???

  // placing card on the table
  // TODO: exception if the card is not in player's hand
  def placeCard(card: Card): Boolean =
    if cardsThatCanBePlayed.isEmpty then
      this.hand -= card
      table.putCard(card)
      true
    else
      false

  // Method that checks if particular card is playable
  private def isCardPlayable(card: Card): Boolean =
    this.cardsThatCanBePlayed.contains(card)

  //def clearTable: Boolean = ???

  // collecting cards from table
  def collectCards(cards: Card*) =
    cards.foreach( n =>
      n.onTable = false
      n.inHand = false )
    collectedCards ++= cards

  def playersHand = hand

  def playersCollectedCard = collectedCards
 
  
