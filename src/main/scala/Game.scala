import scala.collection.mutable.Buffer

class Game:

  val table: Table = ???

  val players: Set[Player] = Set()

  val currentRound = ???

  val game = ???

  val gameMode = ???

  val freezedPoints: Int = ???

  def endRound = ???

  def newRound = ???

  def showStatistics = ???

  def checkWhoWins = ???

  def draw: Unit = ???

@main
def test() =
  val p1 = Player("Stefan")
  val p2 = Player("Juho")
  val table = Table(p1, p2)
  // this will be implemented in Table-class in future
  p1.table = table
  p2.table = table
  table.shuffleCards()
  p1.dealCards()
  println(table.cards)
  println(p1.hand)
  print(p2.hand)