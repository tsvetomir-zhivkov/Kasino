package GameLogic

import scala.collection.mutable.Buffer

class Game(val players: Set[Player]): //val gameMode: GameMode):
  
  val table: Table = Table()
  players.foreach(table.joinTable(_))

  //val currentRound = ???

  //val game = ???

  //val freezedPoints: Int = ???

  //def endRound = ???

  //def newRound = ???

  //def showStatistics = ???

  //def checkWhoWins = ???

  //def draw: Unit = ???

// TODO: Check that there is not duplicating cards
@main
def test() =
  val p1 = Player("Stefan")
  val p2 = Player("Juho")
  val table = Table()
  table.joinTable(p1)
  table.joinTable(p2)
  //table.shuffleCards()
  p1.deal()
  /*p1.hand = Buffer(twoOfDiamonds, sixOfSpades, aceOfClubs, tenOfDiamonds)
  p2.hand = Buffer(threeOfHearts, sevenOfHearts, eightOfSpades, kingOfSpades)*/
  println(table.cards)
  println(p1.playersHand)
  println(p2.playersHand)

  //println(p1.playCard(p1.playersHand.head, twoOfClubs))
 /* println(p2.playCard(threeOfHearts, Seq(twoOfClubs, aceOfHearts))
  println(table.cards)
  println(p1.playersHand)
  println(p1.playersCollectedCard)
  println(p2.playersHand)
  println(p2.playersCollectedCard)*/
