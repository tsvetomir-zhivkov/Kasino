package GUI

import scalafx.scene.image.ImageView
import scalafx.scene.layout.{FlowPane, StackPane}
import GameLogic.*
import scalafx.geometry.Insets


// Methods that are necessary for implementing GUI and Game Logic connection
object Helper:

  val cardGap = 10

  // If player is playing a card he can choose the cards to take if this is true.
  private var isPlayerPlayingACard = false

  // Cards as objects and their images
  val cardsAsPictures: Map[Card, ImageView] = Deck.deck.map( card => card -> new ImageView(card.pictureURL) {
    fitWidth = 100.0
    fitHeight = 139.1
    }).toMap
  def backImage(card: Card) =
    val back = ImageView(card.back)
    back.fitWidth = 100.0
    back.fitHeight = 139.1
    back

  // The game automatically deals cards
  private def automaticDealing(players: Seq[Player], table: Table): Unit =
    for player <- players do
      if player.playersHand.size < 4 then
        player.pickCard(table.cardDeck.take(1))


  // Update player's hand (images)
  private def playerHand(player: Player) = player.playersHand.map(cardsAsPictures(_))
  // Update table
  private def tableCards(table: Table) = table.cards.map(cardsAsPictures(_))
  // Collected cards
  // TODO: to check if card is brushed or not
  private def collected(player: Player) = player.playersCollectedCard.map( n => backImage(n) )
  // Update deck
  private def tableDeck(table: Table) = table.cardDeck.deck.map( n => backImage(n) )

  // Updating table and player's cards after every move
  // Player cannot choose a card from the table before playing a card
  def updateGame(players: Seq[Player], hands: Seq[FlowPane], collectedCards: Seq[StackPane], table: Table, cardsOnTable: FlowPane, deck: StackPane) =

    automaticDealing(players, table)

    for (player, index) <- players.zipWithIndex do
      collectedCards(index).children.clear()
      hands(index).children.clear()
      val playerCards = playerHand(player)
      val playerCollectedCards = collected(player)
      // highlight only the chosen card, the others remain same
      playerCards.foreach( chosenCard => chosenCard.onMouseClicked = _ =>
        if !isPlayerPlayingACard then
          playerChooseACard(player, chosenCard, playerCards.toSeq))
      hands(index).children = playerCards
      println(playerCollectedCards)
      collectedCards(index).children = playerCollectedCards

    // updating the table
    cardsOnTable.children.clear()
    deck.children.clear()
    // unChoseing all cards on the table after playing/collecting/placing
    table.chosenCardsCollected()
    val tableCardsInImages = tableCards(table)
    val deckOnTable = tableDeck(table)
    // unChosing but visually
    tableCardsInImages.foreach( noChosenCard )
    tableCardsInImages.foreach( card => card.onMouseClicked = _ => if isPlayerPlayingACard then tableChooseACard(table, card))
    cardsOnTable.children = tableCardsInImages
    deck.children = deckOnTable


  // get card's information via ImageView (utilizing cardsAsPictures)
  def getCardByImage(imageView: ImageView): Card =
    val cardsPictures = cardsAsPictures
    var returnCard: Option[Card] = None
    for (card, image) <- cardsPictures do
      if image == imageView then
        returnCard = Some(card)
    returnCard.getOrElse(throw Exception())

  // cards' states when chosen and when no-chosen
  private def chosenCardUp(cardImage: ImageView) =
    cardImage.margin = Insets(0, 0, 40, 0)

  private def chosenCardDown(cardImage: ImageView) =
    cardImage.margin = Insets(40, 0, 0, 0)

  private def noChosenCard(cardImage: ImageView) =
    cardImage.margin = Insets(0, 0, 0, 0)

  // player dealing cards
  def dealing(player: Player, table: Table) =
    if table.cards.isEmpty then
      player.deal()

  // player placing a card
  def placingCard(player: Player, card: Card) =
    player.placeCard(card)

  def playingCard(player: Player, card: Card) =
    if player.isCardPlayable(card) then
      playerIsPlayingACard()
    else
      println("Card cannot be played, because there is no corresponding value to it's value on the table")

  def collectingCards(player: Player, table: Table) =
    player.playCard(player.playerChosenCard.getOrElse(throw Exception()), table.chosenCardsByPlayer.toSeq)
    println(player.playersCollectedCard)
    playerIsNotPlayingACard()


  // player choses a card from his hand to play
  private def playerChooseACard(player: Player, chosenCard: ImageView, allCards: Seq[ImageView]) =
    if player.playerChosenCard == Some(getCardByImage(chosenCard)) then
      player.unchooseCard()
    else
      player.chooseCard(getCardByImage(chosenCard))
    allCards.foreach( card => highlightChosenCardByPlayer(player, card) )
    println(player.playerChosenCard)

  // Player chooses cards to take from the table when playing a card
  private def tableChooseACard(table: Table, cardImage: ImageView) =
    val card = getCardByImage(cardImage)
    if table.chosenCardsByPlayer.contains(card) then
      table.unChooseCard(card)
    else
      table.chooseCard(card)
    highlightChosenCardByPlayerOnTable(table, cardImage)
    println(table.chosenCardsByPlayer)

  // Method that highlights the chosen card that player wants to play
  private def highlightChosenCardByPlayer(player: Player, card: ImageView) =
    if Some(getCardByImage(card)) == player.playerChosenCard then
      chosenCardUp(card)
    else
      noChosenCard(card)

  // Highlighting the cards that are on the table and chosen by the player
  private def highlightChosenCardByPlayerOnTable(table: Table, card: ImageView) =
    if table.chosenCardsByPlayer.contains(getCardByImage(card)) then
      chosenCardUp(card)
    else
      noChosenCard(card)


  // Methods for changing the state of isPlayerPlayingACard
  def playerIsPlayingACard() = isPlayerPlayingACard = true
  def playerIsNotPlayingACard() = isPlayerPlayingACard = false


  // test
  val game = Game(Set(Player("Stefan"), Player("Juho")))
  game.table.shuffleCards()

 // def markChosenCards(table: Table) = if is in table and is chosen then make them bigger 



