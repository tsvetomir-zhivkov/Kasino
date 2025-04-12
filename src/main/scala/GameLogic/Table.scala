package GameLogic

import scala.collection.mutable.Buffer
import scala.util.Random

class Table():

  var players: Seq[Player] = Seq()

  def joinTable(player: Player) =
    player.table = this
    players = players :+ player
   
  // Cards on table
  private val cardsOnTable: Buffer[Card] = Buffer()

  // Cards on table chosen by the player so he can check if he can take particular combinations of cards
  private val chosenCards: Buffer[Card] = Buffer()

  val cardDeck = new Deck()

  def chooseCard(card: Card) = chosenCards += card
  
  def unChooseCard(card: Card) = chosenCards -= card

  def chosenCardsCollected() = chosenCards.clear()

  def shuffleCards() = cardDeck.shuffleDeck()
  
  def putCard(card: Seq[Card]): Unit = 
    card.foreach(_.cardOnTable())
    cardsOnTable ++= card
      
  // take particular cards from the table
  def takeCard(card: Seq[Card]): Unit =
    cardsOnTable --= card

  def cards = cardsOnTable
  
  def chosenCardsByPlayer = chosenCards
  
  def valueOfChosenCards = chosenCards.foldLeft(0)( (a, b) => a + b.getCardValue )
  
  // after each round the table is reset 
  def reset() =
    this.players.foreach( _.reset() )
    chosenCardsCollected()
    cardDeck.reset()
  
  def loadTable(loadCardsOnTable: Seq[Card], loadDeck: Seq[Card]) =
    cards.appendAll(loadCardsOnTable)
    cardDeck.loadDeck(loadDeck)