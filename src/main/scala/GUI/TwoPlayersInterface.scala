package GUI

import GameLogic.*
import javafx.geometry.Pos
import scalafx.application.JFXApp3
import scalafx.geometry.Insets
import scalafx.scene.Scene
import scalafx.scene.control.Button
import scalafx.scene.image.ImageView
import scalafx.scene.layout.{Border, FlowPane, HBox, VBox}
import scalafx.scene.paint.Color.Black
import Helper.*


object TwoPlayersInterface extends JFXApp3:

  //a small test


  def start() =
    stage = new JFXApp3.PrimaryStage:
      title = "Test"
      width = 1000
      height = 600

    // Area for player 1 (collectedCards, hand, buttons etc.)
    val playerOne = new HBox()
      // Space between FlowPane and parent
      //margin = Insets(10, 200, 50, 200)
    // Area for player 2 (collectedCards, hand, buttons etc.)
    val playerTwo = new HBox()
      // Space between FlowPane and parent
      //margin = Insets(10, 200, 50, 200)
    //Area for table (cards etc.)
    val table = new HBox()
      // Space between FlowPane and parent
      //margin = Insets(10, 200, 50, 200)

    // Area for players' names, statistics etc.
    val statics = new VBox()

    // player's 2 hand
    val playerTwoCards = new FlowPane():
      // Test
      this.border = Border.stroke(Black)
      // Place the cards in the center
      this.setAlignment(Pos.CENTER)
      this.minWidth = 700
      // maxHeight for the cards, when card is chosen it will get bigger or highlighted
      //this.maxHeight = 150
      // Space between cards
      hgap = 10

    playerTwo.children += playerTwoCards

    // player's 1 hand
    val playerOneCards = new FlowPane():
      this.setAlignment(Pos.CENTER)
      this.border = Border.stroke(Black)
      this.maxHeight = 150
      this.minWidth = 700
      // Space between cards
      hgap = 10

    playerOne.children += playerOneCards

    // cards on table
    val tableCards = new FlowPane():
      this.setAlignment(Pos.CENTER)
      this.border = Border.stroke(Black)
      this.maxHeight = 150
      this.minWidth = 700
      // Space between cards
      hgap = 10

    table.children += tableCards

    // all buttons/functions that player 1 needs
    val playerOneButtons = VBox()
    
    // all buttons/functions that player 2 needs
    val playerTwoButtons = VBox()

    // shorter method for updating the game
    def update() = updateGame(game.players.toSeq, Seq(playerOneCards, playerTwoCards), game.table, tableCards)

    // Buttons for dealing cards
    val dealPOne = new Button("Deal"):
        onMouseClicked = (event) =>
          dealing(game.players.head, game.table)
          update()
    val dealPTwo = new Button("Deal"):
        onMouseClicked = (_) =>
          dealing(game.players.last, game.table)
          update()
    // Buttons for placing cards
    val placePOne = new Button("Place card"):
        onMouseClicked = (_) =>
          placingCard(game.players.head, game.players.head.playerChosenCard.getOrElse(throw Exception()))
          update()
    val placePTwo = new Button("Place card"):
      onMouseClicked = (_) =>
          placingCard(game.players.last, game.players.last.playerChosenCard.getOrElse(throw Exception()))
          update()
    // Buttons for playing cards
    val playPOne = new Button("Play a card"):
      onMouseClicked = (_) =>
        playingCard(game.players.head, game.players.head.playerChosenCard.getOrElse(throw Exception()))
        update()
    val playPTwo = new Button("Play a card")
    // Buttons for collecting cards
    val collectPOne = new Button("Collect cards"):
      onMouseClicked = (_) =>
        collectingCards(game.players.head, game.table)
        update()
    
    playerOneButtons.children += (dealPOne, playPOne, collectPOne, placePOne)
    playerTwoButtons.children += (dealPTwo, playPTwo, placePTwo)
    
    playerOne.children += playerOneButtons
    playerTwo.children += playerTwoButtons
    
    val root = new VBox:
      children = Array(playerTwo, table, playerOne)

    val scene = Scene(parent = root)

    stage.scene = scene


