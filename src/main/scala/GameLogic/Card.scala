package GameLogic

trait Card:
  val symbol: CardSymbol
  val name : String
  val url: String

  override def toString: String = name

  val back = getClass.getResource("/PicturesOfCards/back_of_card.png").toString
  // onTable and inHand has an effect on the value of the card
  var onTable: Boolean = false
  var inHand: Boolean = false
  var mökki: Boolean = false

  def pictureURL = getClass.getResource(url).toString

  def getCardValue: Int

  def cardOnTable() =
    onTable = true
    inHand = false

  def cardInHand() =
    onTable = false
    inHand = true

  def cardInCollectedCards() =
    onTable = false
    inHand = false
  
  def brush() = mökki = true
  
  def reset() =
    this.cardInCollectedCards()
    this.mökki = false
// All cards will be implemented by objects

// Diamonds
object twoOfDiamonds extends CardOfDiamonds:
  val name = "2♢"
  val url = "/PicturesOfCards/2_of_diamonds.png"
  def getCardValue = 2

object threeOfDiamonds extends CardOfDiamonds:
  val name = "3♢"
  val url = "/PicturesOfCards/3_of_diamonds.png"
  def getCardValue = 3

object fourOfDiamonds extends CardOfDiamonds:
  val name = "4♢"
  val url = "/PicturesOfCards/4_of_diamonds.png"
  def getCardValue = 4

object fiveOfDiamonds extends CardOfDiamonds:
  val name = "5♢"
  val url = "/PicturesOfCards/5_of_diamonds.png"
  def getCardValue = 5

object sixOfDiamonds extends CardOfDiamonds:
  val name = "6♢"
  val url = "/PicturesOfCards/6_of_diamonds.png"
  def getCardValue = 6

object sevenOfDiamonds extends CardOfDiamonds:
  val name = "7♢"
  val url = "/PicturesOfCards/7_of_diamonds.png"
  def getCardValue = 7

object eightOfDiamonds extends CardOfDiamonds:
  val name = "8♢"
  val url = "/PicturesOfCards/8_of_diamonds.png"
  def getCardValue = 8

object nineOfDiamonds extends CardOfDiamonds:
  val name = "9♢"
  val url = "/PicturesOfCards/9_of_diamonds.png"
  def getCardValue = 9

object tenOfDiamonds extends CardOfDiamonds:
  val name = "10♢"
  val url = "/PicturesOfCards/10_of_diamonds.png"
  def getCardValue = if inHand then 16 else 10

object jackOfDiamonds extends CardOfDiamonds:
  val name = "J♢"
  val url = "/PicturesOfCards/jack_of_diamonds2.png"
  def getCardValue = 11

object queenOfDiamonds extends CardOfDiamonds:
  val name = "Q♢"
  val url = "/PicturesOfCards/queen_of_diamonds2.png"
  def getCardValue = 12

object kingOfDiamonds extends CardOfDiamonds:
  val name = "K♢"
  val url = "/PicturesOfCards/king_of_diamonds2.png"
  def getCardValue = 13

object aceOfDiamonds extends CardOfDiamonds:
  val name = "A♢"
  val url = "/PicturesOfCards/ace_of_diamonds.png"
  def getCardValue = if inHand then 14 else 1

// Clubs
object twoOfClubs extends CardOfClubs:
  val name = "2♧"
  val url = "/PicturesOfCards/2_of_clubs.png"
  def getCardValue = 2

object threeOfClubs extends CardOfClubs:
  val name = "3♧"
  val url = "/PicturesOfCards/3_of_clubs.png"
  def getCardValue = 3

object fourOfClubs extends CardOfClubs:
  val name = "4♧"
  val url = "/PicturesOfCards/4_of_clubs.png"
  def getCardValue = 4

object fiveOfClubs extends CardOfClubs:
  val name = "5♧"
  val url = "/PicturesOfCards/5_of_clubs.png"
  def getCardValue = 5

object sixOfClubs extends CardOfClubs:
  val name = "6♧"
  val url = "/PicturesOfCards/6_of_clubs.png"
  def getCardValue = 6

object sevenOfClubs extends CardOfClubs:
  val name = "7♧"
  val url = "/PicturesOfCards/7_of_clubs.png"
  def getCardValue = 7

object eightOfClubs extends CardOfClubs:
  val name = "8♧"
  val url = "/PicturesOfCards/8_of_clubs.png"
  def getCardValue = 8

object nineOfClubs extends CardOfClubs:
  val name = "9♧"
  val url = "/PicturesOfCards/9_of_clubs.png"
  def getCardValue = 9

object tenOfClubs extends CardOfClubs:
  val name = "10♧"
  val url = "/PicturesOfCards/10_of_clubs.png"
  def getCardValue = 10

object jackOfClubs extends CardOfClubs:
  val name = "J♧"
  val url = "/PicturesOfCards/jack_of_clubs2.png"
  def getCardValue = 11

object queenOfClubs extends CardOfClubs:
  val name = "Q♧"
  val url = "/PicturesOfCards/queen_of_clubs2.png"
  def getCardValue = 12

object kingOfClubs extends CardOfClubs:
  val name = "K♧"
  val url = "/PicturesOfCards/king_of_clubs2.png"
  def getCardValue = 13

object aceOfClubs extends CardOfClubs:
  val name = "A♧"
  val url = "/PicturesOfCards/ace_of_clubs.png"
  def getCardValue = if inHand then 14 else 1
// Hearts
object twoOfHearts extends CardOfHearts:
  val name = "2♡"
  val url = "/PicturesOfCards/2_of_hearts.png"
  def getCardValue = 2

object threeOfHearts extends CardOfHearts:
  val name = "3♡"
  val url = "/PicturesOfCards/3_of_hearts.png"
  def getCardValue = 3

object fourOfHearts extends CardOfHearts:
  val name = "4♡"
  val url = "/PicturesOfCards/4_of_hearts.png"
  def getCardValue = 4

object fiveOfHearts extends CardOfHearts:
  val name = "5♡"
  val url = "/PicturesOfCards/5_of_hearts.png"
  def getCardValue = 5

object sixOfHearts extends CardOfHearts:
  val name = "6♡"
  val url = "/PicturesOfCards/6_of_hearts.png"
  def getCardValue = 6

object sevenOfHearts extends CardOfHearts:
  val name = "7♡"
  val url = "/PicturesOfCards/7_of_hearts.png"
  def getCardValue = 7

object eightOfHearts extends CardOfHearts:
  val name = "8♡"
  val url = "/PicturesOfCards/8_of_hearts.png"
  def getCardValue = 8

object nineOfHearts extends CardOfHearts:
  val name = "9♡"
  val url = "/PicturesOfCards/9_of_hearts.png"
  def getCardValue = 9

object tenOfHearts extends CardOfHearts:
  val name = "10♡"
  val url = "/PicturesOfCards/10_of_hearts.png"
  def getCardValue = 10

object jackOfHearts extends CardOfHearts:
  val name = "J♡"
  val url = "/PicturesOfCards/jack_of_hearts2.png"
  def getCardValue = 11

object queenOfHearts extends CardOfHearts:
  val name = "Q♡"
  val url = "/PicturesOfCards/queen_of_hearts2.png"
  def getCardValue = 12

object kingOfHearts extends CardOfHearts:
  val name = "K♡"
  val url = "/PicturesOfCards/king_of_hearts2.png"
  def getCardValue = 13

object aceOfHearts extends CardOfHearts:
  val name = "A♡"
  val url = "/PicturesOfCards/ace_of_hearts.png"
  def getCardValue = if inHand then 14 else 1
// Spades
object twoOfSpades extends CardOfSpades:
  val name = "2♤"
  val url = "/PicturesOfCards/2_of_spades.png"
  def getCardValue = if inHand then 15 else 2

object threeOfSpades extends CardOfSpades:
  val name = "3♤"
  val url = "/PicturesOfCards/3_of_spades.png"
  def getCardValue = 3

object fourOfSpades extends CardOfSpades:
  val name = "4♤"
  val url = "/PicturesOfCards/4_of_spades.png"
  def getCardValue = 4

object fiveOfSpades extends CardOfSpades:
  val name = "5♤"
  val url = "/PicturesOfCards/5_of_spades.png"
  def getCardValue = 5

object sixOfSpades extends CardOfSpades:
  val name = "6♤"
  val url = "/PicturesOfCards/6_of_spades.png"
  def getCardValue = 6

object sevenOfSpades extends CardOfSpades:
  val name = "7♤"
  val url = "/PicturesOfCards/7_of_spades.png"
  def getCardValue = 7

object eightOfSpades extends CardOfSpades:
  val name = "8♤"
  val url = "/PicturesOfCards/8_of_spades.png"
  def getCardValue = 8

object nineOfSpades extends CardOfSpades:
  val name = "9♤"
  val url = "/PicturesOfCards/9_of_spades.png"
  def getCardValue = 9

object tenOfSpades extends CardOfSpades:
  val name = "10♤"
  val url = "/PicturesOfCards/10_of_spades.png"
  def getCardValue = 10

object jackOfSpades extends CardOfSpades:
  val name = "J♤"
  val url = "/PicturesOfCards/jack_of_spades2.png"
  def getCardValue = 11

object queenOfSpades extends CardOfSpades:
  val name = "Q♤"
  val url = "/PicturesOfCards/queen_of_spades2.png"
  def getCardValue = 12

object kingOfSpades extends CardOfSpades:
  val name = "K♤"
  val url = "/PicturesOfCards/king_of_spades2.png"
  def getCardValue = 13

object aceOfSpades extends CardOfSpades:
  val name = "A♤"
  val url = "/PicturesOfCards/ace_of_spades.png"
  def getCardValue = if inHand then 14 else 1

object backOfCard:
  private val url = "/PicturesOfCards/back_of_card.png"
  def pictureURL = getClass.getResource(url).toString


trait CardSymbol

object Diamonds extends CardSymbol

object Clubs extends CardSymbol

object Hearts extends CardSymbol

object Spades extends CardSymbol


trait CardOfDiamonds extends Card:
  val symbol = Diamonds

trait CardOfClubs extends Card:
  val symbol = Clubs

trait CardOfHearts extends Card:
  val symbol = Hearts

trait CardOfSpades extends Card:
  val symbol = Spades