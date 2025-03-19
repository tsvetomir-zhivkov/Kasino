package GameLogic

import scala.collection.mutable.Buffer

class Player(val name: String):

  var table: Table = null
  // TODO: private val hand... 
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

  // deal when there aren't cards on the table
  def dealCards(): Unit =
    for i <- 0 until 2 do
      table.players.foreach( _.pickCard(table.cardDeck.take(2)) )
      table.putCard(table.cardDeck.take(2))

  // deal only to players (when there are still cards on the table)
  def dealToPlayers(): Unit =
    for i <- 0 until 2 do
      table.players.foreach( _.pickCard(table.cardDeck.take(2)) )

  // Method that checks if the played card and the chosen card on the table have the same value
  // Player can pick for example 4 as well as 3 and A with a 4
  private def cardAndTableValue(card: Card, cardsToTake: Seq[Card]): Boolean =
    cardsToTake.map( _.getCardValue ).sum % card.getCardValue == 0

  // TODO: throw exception
  // TODO: table.cards.containsSlice(cardsToTake) not working, should fix it
  def playCard(card: Card, cardsToTake: Seq[Card]): Boolean =
    if isCardPlayable(card) && cardAndTableValue(card, cardsToTake)  && table.cards.containsSlice(cardsToTake) then
      this.hand -= card
      table.cards --= cardsToTake
      this.collectedCards ++= cardsToTake += card
      true
    else
      false

  def pickCard(cards: Seq[Card]) =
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
      table.putCard(Seq(card))
      card.cardOnTable()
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
 
  
