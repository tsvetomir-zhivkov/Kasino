package GUI

import scalafx.scene.image.ImageView
import scalafx.scene.layout.{FlowPane, HBox, StackPane}
import GameLogic.*
import scalafx.scene.control.{Button, Label}


// Methods that are necessary for implementing GUI and Game Logic connection
object Helper:

  val cardGap = 10

  // If player is playing a card he can choose the cards to take if this is true.
  private var isPlayerPlayingACard = false
  // Is round ended
  private var isRoundEnded = false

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
    if players.forall( _.playersHand.isEmpty) && table.cards.isEmpty then
      players.head.deal()
    else
      for player <- players do
        if player.playersHand.size < 4 then
          player.pickCard(table.cardDeck.take(1))


  // Update player's hand (images)
  private def playerHand(player: Player) = player.playersHand.map(cardsAsPictures(_))
  // Update table
  private def tableCards(table: Table) = table.cards.map(cardsAsPictures(_))
  // Collected cards
  private def collected(player: Player) = player.playersCollectedCard.map( n => if n.mökki then
    cardsAsPictures(n).setRotate(90)
    cardsAsPictures(n).translateX = 25
    cardsAsPictures(n).translateY = 3
    cardsAsPictures(n)
  else backImage(n) )
  // Update deck
  private def tableDeck(table: Table) = table.cardDeck.deck.map( n => backImage(n) )

  // Updating table and player's cards after every move
  def updateGame(
      players: Seq[Player],
      hands: Seq[FlowPane],
      collectedCards: Seq[StackPane],
      placingButtons: Seq[Button],
      playingButtons: Seq[Button],
      collectingButtons: Seq[Button],
      collectingInfo: Seq[HBox],
      valueOfTableCards: Seq[Label],
      table: Table,
      cardsOnTable: FlowPane,
      deck: StackPane,
      numberOfCards: Label) =

    checkIfRoundEnds(table)
    automaticDealing(players, table)

    // checking who is playing a card (Seq[Player], so we can check if it's empty or not)
    val playerThatIsPLaying: Seq[Player] = players.filter( _.valueOfChosenCard != 0)
    // Updating player's hands, collected cards and buttons
    for (player, index) <- players.zipWithIndex do
      // finnish the round if it's last round and player has cards, but there are no cards on the table
      collectIfLastRound(player, table)
      // clearing the previous state
      collectedCards(index).children.clear()
      hands(index).children.clear()
      // player's hand (player's cards)
      val playerCards = playerHand(player)
      // player's collected cards
      val playerCollectedCards = collected(player)
      // If player is playing a card, the 'Collect' button and info is shown
      if playerThatIsPLaying.nonEmpty then
        if playerThatIsPLaying.head == player then
          showCollectData(collectingInfo(index))
      else
        dontShowData(collectingInfo(index))
      // highlight a card when clicked/chosen
      playerCards.foreach( card => card.onMouseClicked = _ =>
        // a player can choose a card if it's player's turn and the player is not
        // already playing a card. Additionally, the buttons depend on the card
        if !isPlayerPlayingACard && playerTurn == player then
          playerChooseACard(player, card, playerCards.toSeq)
          // buttons' visibility depend on player's chosen card
          buttonUpdate(player, placingButtons(index), playingButtons(index), table))
      // updating buttons after each move
      buttonUpdate(player, placingButtons(index), playingButtons(index), table)
      // Seting on the current state of the cards
      hands(index).children = playerCards
      collectedCards(index).children = playerCollectedCards


    // Updating the cards on the table and the deck
    // Clearing the previous state of the cards
    cardsOnTable.children.clear()
    deck.children.clear()
    // Unchoosing all cards on the table after playing/collecting/placing
    table.chosenCardsCollected()
    // table's cards and deck
    val tableCardsInImages = tableCards(table)
    val deckOnTable = tableDeck(table)
    // Unchoosing all cards visually (in the GUI)
    tableCardsInImages.foreach( noChosenCard )
    // When player is playing a card, he is able to choose the cards of the table
    tableCardsInImages.foreach( card => card.onMouseClicked = _ =>
      if isPlayerPlayingACard then
        tableChooseACard(table, card)
        if playerThatIsPLaying.nonEmpty then
          valuesOfCards(valueOfTableCards(
            players.indexOf(playerThatIsPLaying.head)),
            table,
            playerThatIsPLaying.head,
            collectingButtons(players.indexOf(playerThatIsPLaying.head))) )
    // calling valuesOfCards when player is playing a card
    if isPlayerPlayingACard && playerThatIsPLaying.nonEmpty then
      valuesOfCards(valueOfTableCards(
            players.indexOf(playerThatIsPLaying.head)),
            table,
            playerThatIsPLaying.head,
            collectingButtons(players.indexOf(playerThatIsPLaying.head)))
    // showing how many cards are left in the deck
    numberOfCards.text = howManyCardsInDeck(table).toString
    // Seting up the current state of the cards
    cardsOnTable.children = tableCardsInImages
    deck.children = deckOnTable ++ Seq(numberOfCards)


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
    cardImage.translateY = -20

  private def chosenCardDown(cardImage: ImageView) =
    cardImage.translateY = 20

  private def noChosenCard(cardImage: ImageView) =
    cardImage.translateY = 0
    cardImage.setRotate(0)
    cardImage.translateX = 0

  // player dealing cards
  def dealing(player: Player, table: Table) =
    if table.cards.isEmpty then
      player.deal()

  // player placing a card
  def placingCard(player: Player, card: Card) =
    player.placeCard(card)
    player.unchooseCard()
    nextTurn()

  // player playing a card
  def playingCard(player: Player, card: Card) =
    if player.isCardPlayable(card) || isLastMove(player) then
      playerIsPlayingACard()
    else
      println("Card cannot be played, because there is no corresponding value to it's value on the table")

  def collectingCards(player: Player, table: Table) =
    player.playerChosenCard match
      case Some(card) =>
        if isLastMove(player) then
          (Seq(card) ++ table.cards).foreach( card => noChosenCard(cardsAsPictures(card)) )
          player.playCard(card, table.cards.toSeq)
        else
          (Seq(card) ++ table.chosenCardsByPlayer.toSeq).foreach( card => noChosenCard(cardsAsPictures(card)) )
          player.playCard(card, table.chosenCardsByPlayer.toSeq)
          nextTurn()
        player.unchooseCard()
        playerIsNotPlayingACard()
      case None => println("Error")

  // player choses a card from his hand to play visually
  private def playerChooseACard(player: Player, chosenCard: ImageView, allCards: Seq[ImageView]) =
    if player.playerChosenCard == Some(getCardByImage(chosenCard)) then
      player.unchooseCard()
    else
      player.chooseCard(getCardByImage(chosenCard))
    allCards.foreach( card => highlightChosenCardByPlayer(player, card) )

  // Player chooses cards to take from the table when playing a card visually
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
  game.table.shuffleCards()

  def playerTurn = game.turn

  // updating buttons (when card is chosen, the options are shown)
  private def buttonUpdate(player: Player, placeButton: Button, playButton: Button, table: Table) =
      if player == game.turn && !isPlayerPlayingACard then
        player.playerChosenCard match
          case Some(card) =>
            if isLastMove(player) then
              playButton.setDisable(false)
            else
              if player.isCardPlayable(card) then
                playButton.setDisable(false)
              else
                playButton.setDisable(true)
            
            if !isLastMove(player) then
              if player.canPlaceCard then
                placeButton.setDisable(false)
              else
                placeButton.setDisable(true)
            else
              placeButton.setDisable(true)

          case None =>
            playButton.setDisable(true)
            placeButton.setDisable(true)
      else
        placeButton.setDisable(true)
        playButton.setDisable(true)

  // when playing a card, 'Collect' button is enabled
  private def showCollectData(data: HBox) =
    if isPlayerPlayingACard then
      data.setVisible(true)
    else
      data.setVisible(false)

  private def dontShowData(data: HBox) =
    data.setVisible(false)

  // showing the values of the cards of the table that are chosen by the player
  // + the card that the player is playing
  private def valuesOfCards(label: Label, table: Table, player: Player, collect: Button) =
    label.text = s"${table.valueOfChosenCards}/${player.valueOfChosenCard}"
    // TODO: if multiple cards are picked with same value, player can pick them. Example: 2,3 and 5 with card 5.
    collect.setDisable( if isLastMove(player) then table.chosenCardsByPlayer.toSet != table.cards.toSet else !(table.valueOfChosenCards == player.valueOfChosenCard && table.valueOfChosenCards != 0))

  // next player to play
  private def nextTurn() = game.nextPlayerToPlay()

  private def checkIfRoundEnds(table: Table) =
    if table.cards.isEmpty && table.cardDeck.deck.isEmpty && table.players.forall( _.playersHand.isEmpty ) then
      println("ENDED")
      game.endRound()
      table.reset()
      table.cardDeck.deck.foreach( card => noChosenCard(cardsAsPictures(card)) )

  // Check if it's player's last round
  private def isLastMove(player: Player) = player.isPlayerLastRound

  private def howManyCardsInDeck(table: Table) = table.cardDeck.deck.length

  // if it's last round but there aren't cards on the table, it will automatically collect it
  private def collectIfLastRound(player: Player, table: Table) =
    if player.playersHand.nonEmpty && isLastMove(player) then
      player.collectCards(player.playersHand.toSeq)

