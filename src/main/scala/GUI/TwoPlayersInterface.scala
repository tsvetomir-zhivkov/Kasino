package GUI

import GameLogic.*
import javafx.geometry.Pos
import scalafx.application.JFXApp3
import scalafx.geometry.Insets
import scalafx.scene.Scene
import scalafx.scene.control.Button
import scalafx.scene.image.ImageView
import scalafx.scene.layout.{Border, FlowPane, HBox, StackPane, VBox}
import scalafx.scene.paint.Color.Black
import Helper.*

//margin = Insets(10, 200, 50, 200)
// GUI for two players (GameMode: 1vs1)
object TwoPlayersInterface extends JFXApp3:

  def start() =
    stage = new JFXApp3.PrimaryStage:
      title = "Test"
      this.setMaximized(true)


    val gameInterface = new VBox()
    val statistics = new VBox()

    // Areas for players (collectedCards, hand, buttons etc.) and table (cards etc.)
    val playerOne = new HBox()
    val playerTwo = new HBox()
    val table = new HBox()
    gameInterface.children += (playerTwo, table, playerOne)
    // Area for players' names, statistics etc.

    // players hands, collectedCards and buttons
    val playerOneCards = new FlowPane():
      this.setAlignment(Pos.CENTER)
      this.maxHeight = 150
      this.minWidth = 700
      // Space between cards
      hgap = cardGap
    val playerOneCollectedCards = new StackPane()

    val playerTwoCards = new FlowPane():
      this.setAlignment(Pos.CENTER)
      this.minWidth = 700
      hgap = cardGap
    val playerTwoCollectedCards = new StackPane()

    // table (cards and deck)
    val deck = new StackPane()
    val tableCards = new FlowPane():
      this.setAlignment(Pos.CENTER)
      hgap = cardGap

    // Method that updates the players' hands and table (FlowPanels and StackPanel)
    def update() = updateGame(game.players.toSeq, Seq(playerOneCards, playerTwoCards), Seq(playerOneCollectedCards, playerTwoCollectedCards), game.table, tableCards, deck)

    val playerOneButtons = VBox()
    val playerTwoButtons = VBox()


    // players' buttons name: {functionality and which player}
    val dealPOne = new Button("Deal"):
        onMouseClicked = (event) =>
          dealing(game.players.head, game.table)
          update()

    val dealPTwo = new Button("Deal"):
        onMouseClicked = (_) =>
          dealing(game.players.last, game.table)
          update()

    val placePOne = new Button("Place card"):
        onMouseClicked = (_) =>
          placingCard(game.players.head, game.players.head.playerChosenCard.getOrElse(throw Exception()))
          update()

    val placePTwo = new Button("Place card"):
      onMouseClicked = (_) =>
          placingCard(game.players.last, game.players.last.playerChosenCard.getOrElse(throw Exception()))
          update()

    val playPOne = new Button("Play a card"):
      onMouseClicked = (_) =>
        playingCard(game.players.head, game.players.head.playerChosenCard.getOrElse(throw Exception()))
        update()

    val playPTwo = new Button("Play a card"):
       onMouseClicked = (_) =>
          playingCard(game.players.last, game.players.last.playerChosenCard.getOrElse(throw Exception()))
          update()

    val collectPOne = new Button("Collect cards"):
      onMouseClicked = (_) =>
        collectingCards(game.players.head, game.table)
        update()

    val collectPTwo = new Button("Collect cards"):
      onMouseClicked = (_) =>
        collectingCards(game.players.last, game.table)
        println(game.players.last.playersCollectedCard)
        update()

    playerOneButtons.children += (dealPOne, playPOne, collectPOne, placePOne)
    playerTwoButtons.children += (dealPTwo, playPTwo, collectPTwo, placePTwo)
    
    playerOne.children += (playerOneCollectedCards, playerOneCards, playerOneButtons)
    playerTwo.children += (playerTwoCollectedCards, playerTwoCards, playerTwoButtons)
    table.children += (tableCards, deck)


    val root = new VBox:
      children = Array(playerTwo, table, playerOne)

    root.setStyle("-fx-background-image: url('table.jpg'); " +
              "-fx-background-size: cover; " +
              "-fx-background-position: center; ")

    val scene = Scene(parent = root)

    stage.scene = scene


