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
  val table = Table()
  table.shuffleCards()
  println(table.cardDeck)