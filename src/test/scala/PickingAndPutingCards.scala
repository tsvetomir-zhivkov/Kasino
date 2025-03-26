import GameLogic.{Player, Table, aceOfClubs, aceOfDiamonds, aceOfHearts, eightOfSpades, kingOfSpades, queenOfHearts, sevenOfHearts, sevenOfSpades, sixOfSpades, tenOfDiamonds, threeOfHearts, twoOfClubs, twoOfDiamonds}
import org.scalatest.flatspec.AnyFlatSpec
import org.scalatest.matchers.should.*

import scala.collection.mutable.Buffer

class PickingAndPutingCards extends AnyFlatSpec with Matchers:
  
  val p1 = Player("Stefan")
  val p2 = Player("Juho")
  val table = Table()
  table.joinTable(p1)
  table.joinTable(p2)
  // this will be implemented in Table-class in future
  
  "Table" should "shuffle the cards randomly" in {
    val start = table.cardDeck.deck
    table.shuffleCards()
    assert(start != table.cardDeck.deck)
  }

  "Player" should "deal cards correctly" in {
    assume(p1.playersHand.isEmpty)
    assume(p2.playersHand.isEmpty)
    assume(table.cards.isEmpty)
    p1.deal()
    assert(p1.playersHand.nonEmpty)
    assert(p2.playersHand.nonEmpty)
    assert(table.cards.nonEmpty)
  }


  "Players" should "get four cards when one of them is dealing" in {
    assume(p1.playersHand.isEmpty)
    assume(p2.playersHand.isEmpty)
    assume(table.cards.isEmpty)
    //p1.dealCards()
    p1.deal()
    assert(p1.playersHand.size === 4)
    assert(p2.playersHand.size === 4)
  }

  /*"Player" should "be able to play a card when he can" in {
    p1.playersHand = Buffer(twoOfDiamonds, sixOfSpades, aceOfClubs, tenOfDiamonds)
    p2.hand = Buffer(threeOfHearts, sevenOfHearts, eightOfSpades, kingOfSpades)
    table.cardsOnTable = Buffer(sevenOfSpades, aceOfDiamonds, twoOfClubs, queenOfHearts)
    assert(p1.playCard(twoOfDiamonds, Seq(twoOfClubs)) === true)
    assert(p1.playCard(sixOfSpades, Seq(sevenOfSpades)) === false)
    assert(p1.placeCard(tenOfDiamonds) === false)
    assert(p1.playCard(aceOfClubs, Seq(queenOfHearts, aceOfDiamonds)) === true)
    assert(p1.playCard(aceOfHearts, Seq(aceOfDiamonds)) === false)
    //assert(p1.playCard(tenOfDiamonds, kingOfDiamonds, twoOfHearts) === false)


  }*/
