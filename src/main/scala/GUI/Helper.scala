package GUI

import scalafx.scene.image.ImageView
import scalafx.scene.layout.{FlowPane, HBox}
import GameLogic.*
import scalafx.scene.effect.Glow

// Methods that are necessary for implementing GUI and Game Logic connection
object Helper:

  // If player is playing a card he can choose the cards to take.
  private var isPlayerPlayingACard = false

  // Cards as objects and their images
  val cardsAsPictures: Map[Card, ImageView] = Deck.deck.map( card => card -> new ImageView(card.pictureURL) {
    fitWidth = 100.0
    fitHeight = 139.1
    }).toMap

  // Updating table and player's hand after every move
  def updateGame(players: Seq[Player], hands: Seq[FlowPane], table: Table, cardsOnTable: FlowPane) =
    // updating player's hand, he cannot choose a card of the table before playing a card
    for (player, index) <- players.zipWithIndex do
      hands(index).children.clear()
      val cardsInImages = playerHand(player)
      // highlight only the chosen card, the others remain same
      cardsInImages.foreach( chosenCard => chosenCard.onMouseClicked = _ =>
        // if player is playing a card, he cannot choose another one.
        if !isPlayerPlayingACard then
          playerChooseACard(player, chosenCard, cardsInImages.toSeq))
      hands(index).children = cardsInImages

    // updating the table
    cardsOnTable.children.clear()
    val tableCardsInImages = tableCards(table)
    tableCardsInImages.foreach( card => card.onMouseClicked = _ => if isPlayerPlayingACard then tableChooseACard(table, card))
    cardsOnTable.children = tableCardsInImages

  // Update player's hand (images)
  private def playerHand(player: Player) = player.playersHand.map(cardsAsPictures(_))
  // Update table
  private def tableCards(table: Table) = table.cards.map(cardsAsPictures(_))

  // get card's information via ImageView (utilizing cardsAsPictures)
  def getCardByImage(imageView: ImageView): Card =
    val cardsPictures = cardsAsPictures
    var returnCard: Option[Card] = None
    for (card, image) <- cardsPictures do
      if image == imageView then
        returnCard = Some(card)
    returnCard.getOrElse(throw Exception())

  // cards' states when chosen and when no-chosen
  // For now when card chosen, we will make it bigger
  // TODO: create another way of highlighting a card
  private def chosenCard(cardImage: ImageView) =
    cardImage.fitHeight = 150.0
    cardImage.fitWidth = 150.0

  private def noChosenCard(cardImage: ImageView) =
    cardImage.fitHeight = 139.1
    cardImage.fitWidth = 100.0

  // player dealing cards
  def dealing(player: Player, table: Table) =
    if table.cards.isEmpty then
      player.deal()

  // player placing a card
  def placingCard(player: Player, card: Card) =
    player.placeCard(card)

  def playingCard(player: Player, card: Card) =
    playerIsPlayingACard()

  def collectingCards(player: Player, table: Table) =
    player.playCard(player.playerChosenCard.getOrElse(throw Exception()), table.chosenCardsByPlayer.toSeq)
    println(player.playersCollectedCard)


  // player choses a card from his hand to play
  private def playerChooseACard(player: Player, chosenCard: ImageView, allCards: Seq[ImageView]) =
    if player.playerChosenCard == Some(getCardByImage(chosenCard)) then
      player.unchooseCard()
    else
      player.chooseCard(getCardByImage(chosenCard))
    allCards.foreach( card => highlightChosenCardByPlayer(player, card) )
    println(player.playerChosenCard)

  // Method that highlights the chosen card that player wants to play
  private def highlightChosenCardByPlayer(player: Player, card: ImageView) =
    if Some(getCardByImage(card)) == player.playerChosenCard then
      chosenCard(card)
    else
      noChosenCard(card)


  // Player chooses cards to take from the table when playing a card
  private def tableChooseACard(table: Table, cardImage: ImageView) =
    val card = getCardByImage(cardImage)
    if table.chosenCardsByPlayer.contains(card) then
      table.unChooseCard(card)
    else
      table.chooseCard(card)
    highlightChosenCardByPlayerOnTable(table, cardImage)
    println(table.chosenCardsByPlayer)

  // Highlighting the cards that are on the table and chosen by the player
  private def highlightChosenCardByPlayerOnTable(table: Table, card: ImageView) =
    if table.chosenCardsByPlayer.contains(getCardByImage(card)) then
      chosenCard(card)
    else
      noChosenCard(card)


  // Methods for changing the state of isPlayerPlayingACard
  def playerIsPlayingACard() = isPlayerPlayingACard = true
  def playerIsNotPlayingACard() = isPlayerPlayingACard = false



  // test
  val game = Game(Set(Player("Stefan"), Player("Juho")))

 // def markChosenCards(table: Table) = if is in table and is chosen then make them bigger 



