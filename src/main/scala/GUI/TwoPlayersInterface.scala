package GUI

import GameLogic.*
import javafx.geometry.Pos
import scalafx.application.JFXApp3
import scalafx.geometry.Insets
import scalafx.scene.Scene
import scalafx.scene.control.{Button, Label}
import scalafx.scene.image.ImageView
import scalafx.scene.layout.{Background, Border, ColumnConstraints, FlowPane, GridPane, HBox, RowConstraints, StackPane, VBox}
import scalafx.scene.paint.Color.Black
import Helper.*
import scalafx.scene.layout.Priority.Never
import scalafx.scene.paint.Color
import scalafx.scene.text.Font

//margin = Insets(10, 200, 50, 200)
// GUI for two players (GameMode: 1vs1)
object TwoPlayersInterface extends JFXApp3:

  def start() =
    stage = new JFXApp3.PrimaryStage:
      title = "Test"
      //this.width = 1300
      //this.height = 700
      this.setMaximized(true)



    val root = new GridPane():
      this.columnConstraints = Seq(
        new ColumnConstraints():
          this.hgrow = Never
          this.prefWidth <== stage.width/1.3,
        new ColumnConstraints():
          this.hgrow = Never
          this.prefWidth <== stage.width/(13/3))
      this.rowConstraints = Seq(
        new RowConstraints())

    val gameInterface = new GridPane():
      this.columnConstraints = Seq(new ColumnConstraints():
        this.prefWidth <== stage.width/1.3)
      this.rowConstraints = Seq(
        new RowConstraints():
          this.vgrow = Never
          this.prefHeight <== stage.height/3,
        new RowConstraints():
          this.vgrow = Never
          this.prefHeight <== stage.height/3,
        new RowConstraints():
          this.vgrow = Never
          this.prefHeight <== stage.height/3)

    root.addColumn(0, gameInterface)

    val statistics = new VBox()

    root.addColumn(1, statistics)

    val table = new GridPane():
      this.columnConstraints = Seq(
        new ColumnConstraints():
          this.hgrow = Never
          this.prefWidth <== gameInterface.width/5,
        new ColumnConstraints():
          this.prefWidth <== gameInterface.width/1.25)
        this.rowConstraints = Seq(
          new RowConstraints():
            this.prefHeight <== stage.height/3)


    val playerOne = new GridPane():
      this.columnConstraints = Seq(
        new ColumnConstraints():
          this.prefWidth <== gameInterface.width/4.2,
        new ColumnConstraints():
          this.prefWidth <== gameInterface.width/1.7,
        new ColumnConstraints())
      this.rowConstraints = Seq(
        new RowConstraints():
          this.prefHeight <== stage.width/3)

    val playerOneFunctionality = new GridPane():
      this.columnConstraints = Seq(
        new ColumnConstraints():
          this.prefWidth <== gameInterface.width/4.2)
      this.rowConstraints = Seq(
        new RowConstraints():
          this.prefHeight <== playerOne.height/1.5,
        new RowConstraints())


    val playerTwo = new GridPane():
      this.columnConstraints = Seq(
        new ColumnConstraints():
          this.prefWidth <== gameInterface.width/4.2,
        new ColumnConstraints():
          this.prefWidth <== gameInterface.width/1.7,
        new ColumnConstraints())
      this.rowConstraints = Seq(
        new RowConstraints():
          this.prefHeight <== stage.width/3)

    val playerTwoFunctionality = new GridPane():
      this.columnConstraints = Seq(
        new ColumnConstraints():
          this.prefWidth <== gameInterface.width/4.2)
      this.rowConstraints = Seq(
        new RowConstraints():
          this.prefHeight <== playerOne.height/1.5,
        new RowConstraints())

    gameInterface.addRow(0, playerTwo)
    gameInterface.addRow(1, table)
    gameInterface.addRow(2, playerOne)
    playerTwo.addColumn(1, playerTwoFunctionality)
    playerOne.addColumn(1, playerOneFunctionality)

    // table (cards and deck)
    val deck = new StackPane():
      this.prefWidth <== gameInterface.width/5

    val tableCards = new FlowPane():
      this.prefWidth <== gameInterface.width/1.25
      this.border = Border.stroke(Black)
      this.setAlignment(Pos.CENTER)
      hgap = cardGap
      vgap = cardGap

    val numberOfDeckCards = new Label():
      this.setFont(new Font("Times New Roman", 40))
      this.setStyle("-fx-font-weight: regular")
      this.setTextFill(Color.White)

    table.addColumn(1, tableCards)
    table.addColumn(0, deck)

    // players' hands and collected cards
    val playerOneCards = new FlowPane():
      this.border = Border.stroke(Black)
      this.setAlignment(Pos.CENTER)
      this.minWidth <== gameInterface.width/1.7
      // Space between cards
      hgap = cardGap

    playerOneFunctionality.addRow(1, playerOneCards)

    val playerOneCollectedCards = new StackPane():
      this.minWidth <== gameInterface.width/4.2

    playerOne.addColumn(0, playerOneCollectedCards)

    val playerTwoCards = new FlowPane():
      this.border = Border.stroke(Black)
      this.setAlignment(Pos.CENTER)
      this.minWidth <== gameInterface.width/1.7
      hgap = cardGap

    playerTwoFunctionality.addRow(0, playerTwoCards)

    val playerTwoCollectedCards = new StackPane():
      this.minWidth <== gameInterface.width/4.2

    playerTwo.addColumn(0, playerTwoCollectedCards)

    // players' buttons
    val playerOneButtons = new VBox()
    val playerTwoButtons = new VBox()
    val playerOneCollecting = new HBox():
      this.minWidth <== gameInterface.width/1.7
      this.setAlignment(Pos.BOTTOM_CENTER)
      this.setVisible(false)
    val playerTwoCollecting = new HBox():
      this.minWidth <== gameInterface.width/1.7
      this.setAlignment(Pos.TOP_CENTER)
      this.setVisible(false)

    val placePOne = new Button("Place"):
      this.setDisable(true)
    val placePTwo = new Button("Place"):
      this.setDisable(true)
    val playPOne = new Button("Play"):
      this.setDisable(true)
    val playPTwo = new Button("Play"):
      this.setDisable(true)
    val collectOne = new Button("Collect"):
      this.setDisable(true)
    val collectTwo = new Button("Collect"):
      this.setDisable(true)

    val cardValueOne = new Label("What")
    val cardValueTwo = new Label("What")

    playerOneButtons.children.addAll(placePOne, playPOne)
    playerTwoButtons.children.addAll(placePTwo, playPTwo)

    playerOneCollecting.children.addAll(cardValueOne, collectOne)
    playerTwoCollecting.children.addAll(cardValueTwo, collectTwo)

    playerOneFunctionality.addRow(0, playerOneCollecting)
    playerTwoFunctionality.addRow(1, playerTwoCollecting)

    playerOne.addColumn(2, playerOneButtons)
    playerTwo.addColumn(2, playerTwoButtons)

    // Method for updating the GUI after every move
    def update() = updateGame(
      game.players.toSeq,
      Seq(playerOneCards, playerTwoCards),
      Seq(playerOneCollectedCards, playerTwoCollectedCards),
      Seq(placePOne, placePTwo),
      Seq(playPOne, playPTwo),
      Seq(collectOne, collectTwo),
      Seq(playerOneCollecting, playerTwoCollecting),
      Seq(cardValueOne, cardValueTwo),
      game.table,
      tableCards,
      deck,
      numberOfDeckCards)

    // players' buttons name: {functionality and which player}
    placePOne.onMouseClicked = (_) =>
          placingCard(game.players.head, game.players.head.playerChosenCard.getOrElse(throw Exception()))
          update()

    placePTwo.onMouseClicked = (_) =>
          placingCard(game.players.last, game.players.last.playerChosenCard.getOrElse(throw Exception()))
          update()

    playPOne.onMouseClicked = (_) =>
          playingCard(game.players.head, game.players.head.playerChosenCard.getOrElse(throw Exception()))
          update()

    playPTwo.onMouseClicked = (_) =>
          playingCard(game.players.last, game.players.last.playerChosenCard.getOrElse(throw Exception()))
          update()

    collectOne.onMouseClicked = (_) =>
        collectingCards(game.players.head, game.table)
        update()

    collectTwo.onMouseClicked = (_) =>
        collectingCards(game.players.last, game.table)
        update()


    /*val gameInterface = new VBox()
    val statistics = new VBox():
      this.setStyle( "-fx-border-color: red;\n" +
                   "-fx-border-insets: 5;\n" +
                   "-fx-border-width: 3;\n" +
                   "-fx-border-style: dashed;\n")
      this.border = Border.stroke(Black)

    // Method that updates the players' hands and table (FlowPanels and StackPanel)
    def update() = updateGame(game.players.toSeq, Seq(playerOneCards, playerTwoCards), Seq(playerOneCollectedCards, playerTwoCollectedCards), Seq(placePOne, placePTwo), Seq(playPOne, playPTwo), game.table, tableCards, deck)

    //def turnUpdate() = playerTurnUpdate(game.players.toSeq, Seq(Seq(placePOne, playPOne), Seq(placePTwo, playPTwo)))

    /*root.setStyle("-fx-background-image: url('table.jpg'); " +
              "-fx-background-size: cover; " +
              "-fx-background-position: center; ")*/

    val scene = Scene(parent = root)

    update()
    stage.scene = scene*/
    update()

    val scene = Scene(parent = root)
    stage.scene = scene


