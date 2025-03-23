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

object TwoPlayersInterface extends JFXApp3:

  def start() =
    stage = new JFXApp3.PrimaryStage:
      title = "Test"
      width = 1000
      height = 600

    // Area for player 1 (collectedCards, hand, buttons etc.)
    val playerOne = new HBox():
      // Space between FlowPane and parent
      margin = Insets(10, 200, 50, 200)

    // Area for player 2 (collectedCards, hand, buttons etc.)
    val playerTwo = new HBox():
      // Space between FlowPane and parent
      margin = Insets(10, 200, 50, 200)

    //Area for table (cards etc.)
    val table = new HBox():
      // Space between FlowPane and parent
      margin = Insets(10, 200, 50, 200)

    // Area for players' names, statistics etc.
    val statics = new VBox()

    // player's 2 hand
    val playerTwoCards = new FlowPane():
      // Test
      children = Array(new ImageView(twoOfDiamonds.pictureURL) {
      fitWidth = 100.0
      fitHeight =139.1}, new ImageView(threeOfSpades.pictureURL) {
        fitWidth = 100.0
        fitHeight = 139.1
      })
      this.border = Border.stroke(Black)
      // Place the cards in the center
      this.setAlignment(Pos.CENTER)
      // maxHeight for the cards, when card is chosen it will get bigger or highlighted
      this.maxHeight = 150
      // Space between cards
      hgap = 10

    playerTwo.children += playerTwoCards

    // player's 1 hand
    val playerOneCards = new FlowPane():
      children = Array(new ImageView(threeOfHearts.pictureURL) {
      fitWidth = 100.0
      fitHeight = 139.1})
      this.setAlignment(Pos.CENTER)
      this.border = Border.stroke(Black)
      this.minWidth = 300
      this.maxHeight = 150
      // Space between cards
      hgap = 10

    playerOne.children += playerOneCards

    // cards on table
    val tableCards = new FlowPane():
      children = Array(new ImageView(fourOfClubs.pictureURL) {
      fitWidth = 100.0
      fitHeight = 100.0})
      this.setAlignment(Pos.CENTER)
      this.border = Border.stroke(Black)
      this.minWidth = 300
      this.maxHeight = 150
      // Space between cards
      hgap = 10

    table.children += tableCards

    // all buttons/functions that player 1 needs
    val playerOneButtons = VBox()
    
    // all buttons/functions that player 2 needs
    val playerTwoButtons = VBox()
    
    val dealPOne = new Button("Deal")
    val dealPTwo = new Button("Deal")
    val placePOne = new Button("Place card")
    val placePTwo = new Button("Place card")
    val playPOne = new Button("Play a card")
    val playPTwo = new Button("Play a card")
    
    playerOneButtons.children += (dealPOne, playPOne, placePOne)
    playerTwoButtons.children += (dealPTwo, playPTwo, placePTwo)
    
    playerOne.children += playerOneButtons
    playerTwo.children += playerTwoButtons
    
    val root = new VBox:
      children = Array(playerTwo, table, playerOne)

    val scene = Scene(parent = root)

    stage.scene = scene


