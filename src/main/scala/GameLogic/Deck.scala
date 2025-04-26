package GameLogic

import scala.collection.mutable.Buffer
import scala.util.Random

class Deck:

  val allCards = Buffer[Card](twoOfDiamonds, threeOfDiamonds, fourOfDiamonds, fiveOfDiamonds,
    sixOfDiamonds, sevenOfDiamonds, eightOfDiamonds, nineOfDiamonds, tenOfDiamonds, jackOfDiamonds,
    queenOfDiamonds, kingOfDiamonds, aceOfDiamonds, twoOfClubs, threeOfClubs, fourOfClubs, fiveOfClubs,
    sixOfClubs, sevenOfClubs, eightOfClubs, nineOfClubs, tenOfClubs, jackOfClubs, queenOfClubs, kingOfClubs,
    aceOfClubs, twoOfHearts, threeOfHearts, fourOfHearts, fiveOfHearts, sixOfHearts, sevenOfHearts,
    eightOfHearts, nineOfHearts, tenOfHearts, jackOfHearts, queenOfHearts, kingOfHearts, aceOfHearts,
    twoOfSpades, threeOfSpades, fourOfSpades, fiveOfSpades, sixOfSpades, sevenOfSpades, eightOfSpades,
    nineOfSpades, tenOfSpades, jackOfSpades, queenOfSpades, kingOfSpades, aceOfSpades)

  private var cards = allCards.clone()

  def shuffleDeck(): Unit =
    Random.setSeed(System.nanoTime())
    val shuffledCards: Buffer[Card] = Buffer()
    while cards.nonEmpty do
      val chosenCard = cards(Random.nextInt(cards.length))
      val indexOfChosenCard = cards.indexOf(chosenCard)
      cards.remove(indexOfChosenCard)
      shuffledCards.append(chosenCard)
    cards = shuffledCards

  override def toString: String =
      var result = ""
      for i <- cards do
        result += i.toString + "\n"
      result

  def deck = cards

  def take(n: Int): Seq[Card] =
      val card = cards.take(n)
      cards = cards.drop(n)
      card.toSeq

  def reset() =
    cards = allCards.clone()
    cards.foreach( _.reset() )

  //load the deck from the last game
  def loadDeck(loadCards: Seq[Card]) =
    cards = loadCards.toBuffer

