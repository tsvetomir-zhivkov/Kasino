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
// All cards will be implemented by objects

// Diamonds
object twoOfDiamonds extends CardOfDiamonds:
  val name = "Two of Diamonds"
  val url = "/PicturesOfCards/2_of_diamonds.png"
  def getCardValue = 2

object threeOfDiamonds extends CardOfDiamonds:
  val name = "Three of Diamonds"
  val url = "/PicturesOfCards/3_of_diamonds.png"
  def getCardValue = 3

object fourOfDiamonds extends CardOfDiamonds:
  val name = "Four of Diamonds"
  val url = "/PicturesOfCards/4_of_diamonds.png"
  def getCardValue = 4

object fiveOfDiamonds extends CardOfDiamonds:
  val name = "Five of Diamonds"
  val url = "/PicturesOfCards/5_of_diamonds.png"
  def getCardValue = 5

object sixOfDiamonds extends CardOfDiamonds:
  val name = "Six of Diamonds"
  val url = "/PicturesOfCards/6_of_diamonds.png"
  def getCardValue = 6

object sevenOfDiamonds extends CardOfDiamonds:
  val name = "Seven of Diamonds"
  val url = "/PicturesOfCards/7_of_diamonds.png"
  def getCardValue = 7

object eightOfDiamonds extends CardOfDiamonds:
  val name = "Eight of Diamonds"
  val url = "/PicturesOfCards/8_of_diamonds.png"
  def getCardValue = 8

object nineOfDiamonds extends CardOfDiamonds:
  val name = "Nine of Diamonds"
  val url = "/PicturesOfCards/9_of_diamonds.png"
  def getCardValue = 9

object tenOfDiamonds extends CardOfDiamonds:
  val name = "Ten of Diamonds"
  val url = "/PicturesOfCards/10_of_diamonds.png"
  def getCardValue = if inHand then 16 else 10

object jackOfDiamonds extends CardOfDiamonds:
  val name = "Jack of Diamonds"
  val url = "/PicturesOfCards/jack_of_diamonds2.png"
  def getCardValue = 11

object queenOfDiamonds extends CardOfDiamonds:
  val name = "Queen of Diamonds"
  val url = "/PicturesOfCards/queen_of_diamonds2.png"
  def getCardValue = 12

object kingOfDiamonds extends CardOfDiamonds:
  val name = "King of Diamonds"
  val url = "/PicturesOfCards/king_of_diamonds2.png"
  def getCardValue = 13

object aceOfDiamonds extends CardOfDiamonds:
  val name = "Ace of Diamonds"
  val url = "/PicturesOfCards/ace_of_diamonds.png"
  def getCardValue = if inHand then 14 else 1

// Clubs
object twoOfClubs extends CardOfClubs:
  val name = "Two of Clubs"
  val url = "/PicturesOfCards/2_of_clubs.png"
  def getCardValue = 2

object threeOfClubs extends CardOfClubs:
  val name = "Three of Clubs"
  val url = "/PicturesOfCards/3_of_clubs.png"
  def getCardValue = 3

object fourOfClubs extends CardOfClubs:
  val name = "Four of Clubs"
  val url = "/PicturesOfCards/4_of_clubs.png"
  def getCardValue = 4

object fiveOfClubs extends CardOfClubs:
  val name = "Five of Clubs"
  val url = "/PicturesOfCards/5_of_clubs.png"
  def getCardValue = 5

object sixOfClubs extends CardOfClubs:
  val name = "Six of Clubs"
  val url = "/PicturesOfCards/6_of_clubs.png"
  def getCardValue = 6

object sevenOfClubs extends CardOfClubs:
  val name = "Seven of Clubs"
  val url = "/PicturesOfCards/7_of_clubs.png"
  def getCardValue = 7

object eightOfClubs extends CardOfClubs:
  val name = "Eight of Clubs"
  val url = "/PicturesOfCards/8_of_clubs.png"
  def getCardValue = 8

object nineOfClubs extends CardOfClubs:
  val name = "Nine of Clubs"
  val url = "/PicturesOfCards/9_of_clubs.png"
  def getCardValue = 9

object tenOfClubs extends CardOfClubs:
  val name = "Ten of Clubs"
  val url = "/PicturesOfCards/10_of_clubs.png"
  def getCardValue = 10

object jackOfClubs extends CardOfClubs:
  val name = "Jack of Clubs"
  val url = "/PicturesOfCards/jack_of_clubs2.png"
  def getCardValue = 11

object queenOfClubs extends CardOfClubs:
  val name = "Queen of Clubs"
  val url = "/PicturesOfCards/queen_of_clubs2.png"
  def getCardValue = 12

object kingOfClubs extends CardOfClubs:
  val name = "King of Clubs"
  val url = "/PicturesOfCards/king_of_clubs2.png"
  def getCardValue = 13

object aceOfClubs extends CardOfClubs:
  val name = "Ace of Clubs"
  val url = "/PicturesOfCards/ace_of_clubs.png"
  def getCardValue = if inHand then 14 else 1
// Hearts
object twoOfHearts extends CardOfHearts:
  val name = "Two of Hearts"
  val url = "/PicturesOfCards/2_of_hearts.png"
  def getCardValue = 2

object threeOfHearts extends CardOfHearts:
  val name = "Three of Hearts"
  val url = "/PicturesOfCards/3_of_hearts.png"
  def getCardValue = 3

object fourOfHearts extends CardOfHearts:
  val name = "Four of Hearts"
  val url = "/PicturesOfCards/4_of_hearts.png"
  def getCardValue = 4

object fiveOfHearts extends CardOfHearts:
  val name = "Five of Hearts"
  val url = "/PicturesOfCards/5_of_hearts.png"
  def getCardValue = 5

object sixOfHearts extends CardOfHearts:
  val name = "Six of Hearts"
  val url = "/PicturesOfCards/6_of_hearts.png"
  def getCardValue = 6

object sevenOfHearts extends CardOfHearts:
  val name = "Seven of Hearts"
  val url = "/PicturesOfCards/7_of_hearts.png"
  def getCardValue = 7

object eightOfHearts extends CardOfHearts:
  val name = "Eight of Hearts"
  val url = "/PicturesOfCards/8_of_hearts.png"
  def getCardValue = 8

object nineOfHearts extends CardOfHearts:
  val name = "Nine of Hearts"
  val url = "/PicturesOfCards/9_of_hearts.png"
  def getCardValue = 9

object tenOfHearts extends CardOfHearts:
  val name = "Ten of Hearts"
  val url = "/PicturesOfCards/10_of_hearts.png"
  def getCardValue = 10

object jackOfHearts extends CardOfHearts:
  val name = "Jack of Hearts"
  val url = "/PicturesOfCards/jack_of_hearts2.png"
  def getCardValue = 11

object queenOfHearts extends CardOfHearts:
  val name = "Queen of Hearts"
  val url = "/PicturesOfCards/queen_of_hearts2.png"
  def getCardValue = 12

object kingOfHearts extends CardOfHearts:
  val name = "King of Hearts"
  val url = "/PicturesOfCards/king_of_hearts2.png"
  def getCardValue = 13

object aceOfHearts extends CardOfHearts:
  val name = "Ace of Hearts"
  val url = "/PicturesOfCards/ace_of_hearts.png"
  def getCardValue = if inHand then 14 else 1
// Spades
object twoOfSpades extends CardOfSpades:
  val name = "Two of Spades"
  val url = "/PicturesOfCards/2_of_spades.png"
  def getCardValue = if inHand then 15 else 2

object threeOfSpades extends CardOfSpades:
  val name = "Three of Spades"
  val url = "/PicturesOfCards/3_of_spades.png"
  def getCardValue = 3

object fourOfSpades extends CardOfSpades:
  val name = "Four of Spades"
  val url = "/PicturesOfCards/4_of_spades.png"
  def getCardValue = 4

object fiveOfSpades extends CardOfSpades:
  val name = "Five of Spades"
  val url = "/PicturesOfCards/5_of_spades.png"
  def getCardValue = 5

object sixOfSpades extends CardOfSpades:
  val name = "Six of Spades"
  val url = "/PicturesOfCards/6_of_spades.png"
  def getCardValue = 6

object sevenOfSpades extends CardOfSpades:
  val name = "Seven of Spades"
  val url = "/PicturesOfCards/7_of_spades.png"
  def getCardValue = 7

object eightOfSpades extends CardOfSpades:
  val name = "Eight of Spades"
  val url = "/PicturesOfCards/8_of_spades.png"
  def getCardValue = 8

object nineOfSpades extends CardOfSpades:
  val name = "Nine of Spades"
  val url = "/PicturesOfCards/9_of_spades.png"
  def getCardValue = 9

object tenOfSpades extends CardOfSpades:
  val name = "Ten of Spades"
  val url = "/PicturesOfCards/10_of_spades.png"
  def getCardValue = 10

object jackOfSpades extends CardOfSpades:
  val name = "Jack of Spades"
  val url = "/PicturesOfCards/jack_of_spades2.png"
  def getCardValue = 11

object queenOfSpades extends CardOfSpades:
  val name = "Queen of Spades"
  val url = "/PicturesOfCards/queen_of_spades2.png"
  def getCardValue = 12

object kingOfSpades extends CardOfSpades:
  val name = "King of Spades"
  val url = "/PicturesOfCards/king_of_spades2.png"
  def getCardValue = 13

object aceOfSpades extends CardOfSpades:
  val name = "Ace of Spades"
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