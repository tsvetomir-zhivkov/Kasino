package GameLogic

import scala.collection.mutable.Buffer
import scala.util.Random

// Situation where there are only two players
class Table():

  var players: Seq[Player] = Seq()

  def joinTable(player: Player) =
    player.table = this
    players = players :+ player
    println(players)

  // TODO: Implement, when round class is implemented
  /*val dealer: Player =
    if round == 1 then
      random player
    else
      nextplayer*/

  
  
  // all cards on the table
  // it will be public and var for tests
  var cardsOnTable: Buffer[Card] = Buffer()
  
  val chosenCards: Buffer[Card] = Buffer()

  val cardDeck = Deck

  def shuffleCards() = cardDeck.shuffleDeck()
  
  def putCard(card: Seq[Card]): Unit = 
    card.foreach( n =>
      n.onTable = true
      n.inHand = false
      )
    cardsOnTable ++= card
    
  
  // It may help in the future
  def takeCard(card: Card*): Seq[Card] = 
    cardsOnTable --= card
    card
  
  def cards = cardsOnTable