package GUI

import scalafx.scene.image.ImageView
import scalafx.scene.layout.{FlowPane, HBox}
import GameLogic.*

// Methods that are necessary for implementing GUI and Game Logic connection
object Helper:

  val cardsAsPictures: Map[Card, ImageView] = Deck.deck.map( card => card -> new ImageView(card.pictureURL) {
    fitWidth = 100.0
    fitHeight = 139.1 }).toMap

  private def updatePlayersHand(hand: FlowPane, changeInCards: Seq[ImageView]) =
    hand.children.clear()
    hand.children = changeInCards

  // Update player's card when info given
  def updatePlayersInformation(info: HBox, changeInCards: Seq[ImageView]) =
    ???

  // Update player's hand (images)
  def playerHand(player: Player) = player.playersHand.map(cardsAsPictures(_))
  def tableCards(table: Table) = table.cards.map(cardsAsPictures(_))

  // get card's inofmation via ImageView (utilizing cardsAsPictures)
  def getCardByImage(imageView: ImageView): Card =
    val cardsPictures = cardsAsPictures
    var returnCard: Option[Card] = None
    for (card, image) <- cardsPictures do
      if image == imageView then
        returnCard = Some(card)
    returnCard.getOrElse(throw Exception())

 // def markChosenCards(table: Table) = if is in table and is chosen then make them biggen 



