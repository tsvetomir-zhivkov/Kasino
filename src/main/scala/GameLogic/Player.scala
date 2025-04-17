package GameLogic

import scala.collection.mutable.Buffer

class Player(val name: String):

  var table: Table = null
  private val hand: Buffer[Card] = Buffer()
  private val collectedCards: Buffer[Card] = Buffer()
  private var points: Int = 0

  // when card is clicked on GUI, it is chosen
  private var chosenCard: Option[Card] = None

  // card that is drawn by the player
  private var cardDrawn: Option[Card] = None

  // Method that checks if particular cards can be played
  protected def cardsThatCanBePlayed: Set[Card] =
    var tableValues: Seq[Int] = Seq()
    for i <- 1 to table.cards.length do
      tableValues = tableValues ++ table.cards.combinations(i).map( n => n.map( _.getCardValue ).sum )
    tableValues = tableValues.distinct

    val playableCards = this.hand.filter( card => tableValues.contains(card.getCardValue) )
    playableCards.toSet

  // deal when there aren't cards on the table
  private def dealCards(): Unit =
    for i <- 0 until 2 do
      table.players.foreach( _.pickCard(table.cardDeck.take(2)) )
      table.putCard(table.cardDeck.take(2))

  // deal only to players (when there are still cards on the table)
  /*private def dealToPlayers(): Unit =
    for i <- 0 until 2 do
      table.players.foreach( _.pickCard(table.cardDeck.take(2)) )*/

  // deal cards based on the situation
  def deal(): Unit =  dealCards() 

  // Method that checks if the played card and the chosen card on the table have the same value
  // Player can pick for example 4 as well as the combination of 3 and A with a 4
  private def cardAndTableValue(card: Card, cardsToTake: Seq[Card]): Boolean =
    cardsToTake.map( _.getCardValue ).sum % card.getCardValue == 0

  // Method that checks if all cards that player wants to take are on the table
  private def contains(table: Table, cardsToTake: Seq[Card]) =
    cardsToTake.forall( table.cards.contains(_) )
    
  // TODO: throw exception
  // TODO: table.cards.containsSlice(cardsToTake) not working, should fix it
  def playCard(card: Card, cardsToTake: Seq[Card]) =
    if (isCardPlayable(card) && cardAndTableValue(card, cardsToTake) && contains(table, cardsToTake)) || isPlayerLastRound then
      card.cardInCollectedCards()
      if cardsToTake.isEmpty then
        this.hand -= card
      else
        if table.cards.toSet == cardsToTake.toSet && !isPlayerLastRound then
        card.brush()
        this.hand -= card
        this.collectedCards += card
        collectCards(cardsToTake)

  def pickCard(cards: Seq[Card]) =
    cards.foreach(_.cardInHand())
    hand ++= cards

  // placing card on the table
  def placeCard(card: Card): Unit =
    if canPlaceCard then
      card.cardOnTable()
      this.hand -= card
      table.putCard(Seq(card))
      
  def canPlaceCard: Boolean = cardsThatCanBePlayed.isEmpty

  // Method that checks if particular card is playable
  def isCardPlayable(card: Card): Boolean =
    this.cardsThatCanBePlayed.contains(card)
  
  // collecting cards from table
  def collectCards(cards: Seq[Card]) =
    cards.foreach(_.cardInCollectedCards())
    table.takeCard(cards)
    collectedCards ++= cards

  def playersHand = hand

  def playersCollectedCard = collectedCards

  def chooseCard(card: Card) =
    chosenCard = Some(card)

  def unchooseCard() =
    chosenCard = None

  def playerChosenCard = chosenCard
  
  def valueOfChosenCard =
    chosenCard match
      case Some(card) => card.getCardValue
      case None => 0

  // does only that player have a card in the hand?
  def isPlayerLastRound = this.table.cardDeck.deck.isEmpty && this.table.players.filter( _ != this).forall( _.playersHand.isEmpty)

  // reset player's state after each round
  def reset() =
    this.collectedCards.clear()
    this.playersHand.clear()
    this.unchooseCard()

  def getPoints = points
  
  // load player's info from 'lastGame' file
  def loadGame(loadPoints: Int, loadHand: Seq[Card], loadCollectedCards: Seq[Card]) =
    points = loadPoints
    hand.appendAll(loadHand)
    collectedCards.appendAll(loadCollectedCards)
  
  //def addPoints(pointsFromGame: Int) = points += pointsFromGame
  
  def pointsToZero() = points = 0
