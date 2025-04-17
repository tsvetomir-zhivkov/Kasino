package GUI

import scalafx.scene.image.ImageView
import scalafx.scene.layout.{FlowPane, HBox, Pane, StackPane}
import GameLogic.*
import scalafx.scene.control.{Button, Label}
import FileWriterReader.DataSaving.*
import scalafx.geometry.Insets


// Methods that are necessary for implementing GUI and Game Logic connection
object Helper:

  var bot: Option[Bot] = None

  private var createdGame: Option[Game] = None
  private val gameIfErrorOccurs = new Game(Set(Player("Player1"), Player("Player2"), Player("Player3")), "OneVsOneVsOne" )

  def game = createdGame match
    case Some(game) => game
    // if something happens, and error occurs, the game will start but not with the given names
    case None => gameIfErrorOccurs

  // create a game
  def createGame(names: Seq[String], difficulty: Int = 1) =
    if names.length == 1 then
      bot = Some(Bot(difficulty))
      createdGame = Some(new Game(Set(Player(names.head), bot.get), "OneVsBot"))
    else if names.length == 2 then
      createdGame = Some(new Game(names.map( player => new Player(player)).toSet, "OneVsOne"))
    else if names.length == 3 then
      createdGame = Some(new Game(names.map( player => new Player(player)).toSet, "OneVsOneVsOne"))
    game

  // Gap between cards in the GUI
  val cardGap = 10
  
  // Gap used in the statistics labels
  val labelGap = 20
  
  // If player is playing a card he can choose the cards to take if this is true.
  private var isPlayerPlayingACard = false
  // Is round ended
  private var isRoundEnded = false
  
  
  // Cards as objects and their images
  val cardsAsPictures: Map[Card, ImageView] = game.table.cardDeck.deck.map( card => card -> new ImageView(card.pictureURL) {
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
      table.shuffleCards()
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
  private def collected(player: Player) = player.playersCollectedCard.map( n =>
    if n.mökki then
      if game.gameMode == "OneVsOneVsOne" then
        if player == game.players.last then
          cardsAsPictures(n).setRotate(0)
          cardsAsPictures(n).translateX = 0
          cardsAsPictures(n).translateY = 25
          cardsAsPictures(n)
        else
          cardsAsPictures(n).setRotate(90)
          cardsAsPictures(n).translateX = 25
          cardsAsPictures(n).translateY = 0
          cardsAsPictures(n)
      else
        cardsAsPictures(n).setRotate(90)
        cardsAsPictures(n).translateX = 25
        cardsAsPictures(n).translateY = 0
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
      forfeitButton: Seq[Button],
      collectingInfo: Seq[HBox],
      valueOfTableCards: Seq[Label],
      table: Table,
      cardsOnTable: FlowPane,
      deck: StackPane,
      numberOfCards: Label,
      playersInfo: Seq[Seq[Label]],
      movesInfo: Seq[Label],
      roundsInfo: Seq[Label],
      nextRoundButton: Button) =

    roundEnds(playersInfo, game, nextRoundButton)
    automaticDealing(players, table)
    // checking who is playing a card (Seq[Player], so we can check if it's empty or not)
    val playerThatIsPLaying: Seq[Player] = players.filter( _.valueOfChosenCard != 0)
    // Updating player's hands, collected cards and buttons
    for (player, index) <- players.zipWithIndex do
      // finnish the round if it's last round and player has cards, but there are no cards on the table
      //  collectIfLastRound(player, table)
      // clearing the previous state
      collectedCards(index).children.clear()
      hands(index).children.clear()
      // player's hand (player's cards). Player is able to choose visually cards and see or unsee card depending on this is it his turn or not
      val playerCards = if playerTurn == player then playerHand(player) else player.playersHand.map(backImage(_))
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
          // player is able to choose visually a card
          if index == 0 then
            playerChooseACard(player, card, playerCards.toSeq, movesInfo, "up")
          else if index == 1 then
            playerChooseACard(player, card, playerCards.toSeq, movesInfo, "down")
          else if index == 2 then
            playerChooseACard(player, card, playerCards.toSeq, movesInfo, "right")
          // buttons' visibility depend on player's chosen card
          buttonUpdate(player, placingButtons(index), playingButtons(index), forfeitButton(index), table))
      // updating buttons after each move
      buttonUpdate(player, placingButtons(index), playingButtons(index), forfeitButton(index), table)
      // player's 3 cards are rotated
      if index == 2 then
        playerCards.foreach(_.setRotate(90))
        playerCollectedCards.foreach( _.setRotate(90) )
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
    tableCardsInImages.foreach( noChosenCardTable )
    // When player is playing a card, he is able to choose the cards of the table
    tableCardsInImages.foreach( card => card.onMouseClicked = _ =>
      if isPlayerPlayingACard then
        tableChooseACard(table, card)
        if playerThatIsPLaying.nonEmpty then
          // tell in the chat the cards that are chosen from the player
          chooseCardOnTableMove(playerThatIsPLaying.head, table, movesInfo)
          // if player is playing a card, show the collection information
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
    cardImage.translateY = -15

  private def chosenCardDown(cardImage: ImageView) =
    cardImage.translateY = 15

  private def chosenCardRight(cardImage: ImageView) =
    cardImage.translateX = 15

  private def noChosenCardTable(cardImage: ImageView) =
    cardImage.translateY = 0
    cardImage.setRotate(0)
    cardImage.translateX = 0

  private def noChosenCardPlayer(cardImage: ImageView, player: Player) =
    if game.gameMode == "OneVsOneVsOne" && game.players.last == player then
      cardImage.translateY = 0
      cardImage.setRotate(90)
      cardImage.translateX = 0
    else
      cardImage.translateY = 0
      cardImage.setRotate(0)
      cardImage.translateX = 0

  // player dealing cards
  def dealing(player: Player, table: Table) =
    if table.cards.isEmpty then
      player.deal()

  // player placing a card
  def placingCard(player: Player, card: Card, allMoves: Seq[Label]) =
    player.placeCard(card)
    player.unchooseCard()
    updateMoves(s"${player.name} placed ${card}", allMoves)
    createAFile(game)
    if game.gameMode != "OneVsBot" then
      nextTurn(player, allMoves)


  // player playing a card
  def playingCard(player: Player, card: Card, allMoves: Seq[Label]) =
    if player.isCardPlayable(card) || isLastMove(player) then
      playerIsPlayingACard()
      updateMoves(s"${player.name} played ${card}", allMoves)
    else
      throw Exception("Card cannot be played")

  def collectingCards(player: Player, table: Table, allMoves: Seq[Label]) =
    player.playerChosenCard match
      case Some(card) =>
        if isLastMove(player) then
          if table.cards.isEmpty then
            player.playCard(card, Seq[Card]())
          else
            (Seq(card) ++ table.cards).foreach( card => noChosenCardTable(cardsAsPictures(card)) )
            player.playCard(card, table.cards.toSeq)
          // updating the move chat
          collectCardOnTableMove(player, table, allMoves)
        else
          (Seq(card) ++ table.chosenCardsByPlayer.toSeq).foreach( card => noChosenCardTable(cardsAsPictures(card)) )
          player.playCard(card, table.chosenCardsByPlayer.toSeq)
          // updating the move chat
          collectCardOnTableMove(player, table, allMoves)
          if game.gameMode != "OneVsBot" then
            nextTurn(player, allMoves)
        // player doesn't have a chosen card
        player.unchooseCard()
        playerIsNotPlayingACard()
        // update the file of the game
        createAFile(game)
      case None => throw Exception("Collecting error")

  // player choses a card from his hand to play visually
  private def playerChooseACard(player: Player, chosenCard: ImageView, allCards: Seq[ImageView], movesInfo: Seq[Label], direction: String) =
    if player.playerChosenCard == Some(getCardByImage(chosenCard)) then
      player.unchooseCard()
    else
      player.chooseCard(getCardByImage(chosenCard))
      // tell which card is chosen in chat
      chooseCardMove(player, chosenCard, movesInfo)
    allCards.foreach( card => highlightChosenCardByPlayer(player, card, direction) )

  // Player chooses cards to take from the table when playing a card visually
  private def tableChooseACard(table: Table, cardImage: ImageView) =
    val card = getCardByImage(cardImage)
    if table.chosenCardsByPlayer.contains(card) then
      table.unChooseCard(card)
    else
      table.chooseCard(card)
    highlightChosenCardByPlayerOnTable(table, cardImage)
    
  // Method that highlights the chosen card that player wants to play
  private def highlightChosenCardByPlayer(player: Player, card: ImageView, direction: String) =
    if Some(getCardByImage(card)) == player.playerChosenCard then
      direction match
        case "up" => chosenCardUp(card)
        case "down" => chosenCardDown(card)
        case "right" => chosenCardRight(card)
    else
      noChosenCardPlayer(card, player)

  // Highlighting the cards that are on the table and chosen by the player
  private def highlightChosenCardByPlayerOnTable(table: Table, card: ImageView) =
    if table.chosenCardsByPlayer.contains(getCardByImage(card)) then
      chosenCardUp(card)
    else
      noChosenCardTable(card)


  // Methods for changing the state of isPlayerPlayingACard
  def playerIsPlayingACard() = isPlayerPlayingACard = true
  def playerIsNotPlayingACard() = isPlayerPlayingACard = false

  def playerTurn = game.turn

  // updating buttons (when card is chosen, the options are shown)
  private def buttonUpdate(player: Player, placeButton: Button, playButton: Button, forfeitButton: Button, table: Table) =
      if player == game.turn then
        forfeitButton.setDisable(false)
        if !isPlayerPlayingACard then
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
        forfeitButton.setDisable(true)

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
  private def nextTurn(player: Player, allMoves: Seq[Label]) =
    game.nextPlayerToPlay()
    updateMoves(s"${player.name}'s turn", allMoves)

  def startTurn(allMoves: Seq[Label]) =
    updateMoves(s"${playerTurn.name}'s turn", allMoves)

  // Check if it's player's last round
  private def isLastMove(player: Player) = player.isPlayerLastRound

  private def howManyCardsInDeck(table: Table) = table.cardDeck.deck.length

  // if it's last round but there aren't cards on the table, it will automatically collect it
  private def collectIfLastRound(player: Player, table: Table) =
    if player.playersHand.nonEmpty && isLastMove(player) && table.cards.isEmpty &&
      table.players.filter( _ == player).forall( _.playersHand.isEmpty ) then
        player.collectCards(player.playersHand.toSeq)

  private def roundEnds(points: Seq[Seq[Label]], game: Game, nextRound: Button) =
    if game.table.cards.isEmpty && game.table.cardDeck.deck.isEmpty && game.players.forall( _.playersHand.isEmpty ) then
      game.endRound()
      for (player, index) <- game.players.zipWithIndex do
          updatePlayersPoints(points(index), player, game)
      nextRound.setDisable(false)

  // when round is played, new round may start
  def playNextRound(game: Game, nextRound: Button, roundInfo: Seq[Label]) =
    game.newRound()
    roundUpdate(roundInfo)
    game.table.cardDeck.deck.foreach( card => noChosenCardTable(cardsAsPictures(card)) )
    nextRound.setDisable(true)
    isRoundEnded = false
    
  // info about the points of a player
  private def roundPoints(player: Player, game: Game) =
    game.getRound.pointCalculator(player)

  // update the player's points
  private def updatePlayersPoints(points: Seq[Label], player: Player, game: Game) =
    points.head.text = roundPoints(player, game).head.toString
    points(1).text = roundPoints(player, game)(1).toString
    points(2).text = roundPoints(player, game)(2).toString
    points(3).text = roundPoints(player, game)(3).toString
    points(4).text = roundPoints(player, game)(4).toString
    points(5).text = roundPoints(player, game)(5).toString
    points.last.text = game.getPoints(player).toString

  // update the labels of the moves
  private def updateMoves(newMove: String, allMoves: Seq[Label]) =
    for (move, index) <- allMoves.zipWithIndex do
      if index < allMoves.length - 1 then
        move.text = allMoves(index + 1).getText
    allMoves.last.text = newMove

  // when card clicked, it will show it in the chat
  def chooseCardMove(player: Player, card: ImageView, allMoves: Seq[Label]) =
    updateMoves(s"${player.name} chose ${getCardByImage(card)} from hand", allMoves)

  // when cards on table clicked, it will show them in the chat
  def chooseCardOnTableMove(player: Player, table: Table, allMoves: Seq[Label]) =
    var chosenCards = ""
    for card <- table.chosenCardsByPlayer do
      if card == table.chosenCardsByPlayer.last then
        chosenCards += card.toString
      else
        chosenCards += card.toString + ", "
    updateMoves(s"${player.name} chose ${chosenCards} from table", allMoves)

  private def collectCardOnTableMove(player: Player, table: Table, allMoves: Seq[Label]) =
    var chosenCards = ""
    for card <- Seq(player.playerChosenCard.get) ++ table.chosenCardsByPlayer do
      if table.chosenCardsByPlayer.isEmpty then
        chosenCards += player.playerChosenCard.get.name
      else
        if card == table.chosenCardsByPlayer.last then
          chosenCards += card.toString
        else
          chosenCards += card.toString + ", "
    updateMoves(s"${player.name} collected ${chosenCards} from table", allMoves)
    
  // restart game
  def restartGame() =
    game.reset()
    game.table.cardDeck.deck.foreach( card => noChosenCardTable(cardsAsPictures(card)) )
    isRoundEnded = false
    
  // check if there is a winner
  def winner: Seq[Player] =
    game.isThereAWinner

  // updating the round information
  private def roundUpdate(rounds: Seq[Label]) =
    rounds.head.text = "Current round: " + game.getRound.ID.toString
    rounds.last.text = "Last round: " + scala.math.max(game.getRound.ID - 1, 1).toString
