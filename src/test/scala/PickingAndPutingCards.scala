import org.scalatest.flatspec.AnyFlatSpec
import org.scalatest.matchers.should._

class PickingAndPutingCards extends AnyFlatSpec with Matchers:
  
  val p1 = Player("Stefan")
  val p2 = Player("Juho")
  val table = Table(p1, p2)
  // this will be implemented in Table-class in future
  p1.table = table
  p2.table = table
  
  "Table" should "shuffle the cards randomly" in {
    val start = table.cards
    table.shuffleCards()
    assert(start != table.cards)
  }
