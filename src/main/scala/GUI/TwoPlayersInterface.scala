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

    val player1 = game.players.head
    val player2 = game.players.last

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

    val gameInfo = new VBox():
      this.minWidth <== stage.width/(13/3)

    // Players' info
    val playersL = new Label("Players"):
      this.minWidth <== stage.width/(13/3)
      this.setAlignment(Pos.CENTER)
      this.setStyle("-fx-font-weight: bold")

    val player1L = new Label(player1.name + " "*(labelGap-player1.name.length) + player1.getPoints.toString):
      this.minWidth <== stage.width/(13/3)
    val player2L = new Label(player2.name + " "*(labelGap-player2.name.length) + player2.getPoints.toShort):
      this.minWidth <== stage.width/(13/3)

    // Round info
    val currentRoundL = new Label("current round: Round " + game.getRound.ID.toString):
      this.minWidth <== stage.width/(13/3)

    val nextRoundButton = new Button("Next Round"):
      this.minWidth <== stage.width/(13/3)
      this.setDisable(true)

    val lastRound = new Label("last round: Round " + scala.math.max(game.getRound.ID - 1, 1).toString):
      this.minWidth <== stage.width/(13/3)

    val rounds = Seq(currentRoundL, lastRound)

    // Statistics info
    val statisticsL = new Label("STATISTICS"):
      this.minWidth <== stage.width/(13/3)
      this.setAlignment(Pos.CENTER)
      this.setStyle("-fx-font-weight: bold")

    val statistics = new GridPane():
      this.columnConstraints = Seq(
        new ColumnConstraints(),
        new ColumnConstraints(),
        new ColumnConstraints())
      this.rowConstraints = Seq(
        new RowConstraints(),
        new RowConstraints(),
        new RowConstraints(),
        new RowConstraints(),
        new RowConstraints(),
        new RowConstraints(),
        new RowConstraints())

    val player1NameL = new Label(player1.name)
    val player2NameL = new Label(player2.name)

    val mostCardsL = new Label("Most Cards")
    val p1MostCardsL = new Label()
    val p2MostCardsL = new Label()

    val mostSpadesL = new Label("Most Spades")
    val p1MostSpadesL = new Label()
    val p2MostSpadesL = new Label()

    val tenL = new Label("10 of Diamonds")
    val p1TenL = new Label()
    val p2TenL = new Label()

    val twoL = new Label("2 of Spades")
    val p1TwoL = new Label()
    val p2TwoL = new Label()

    val acesL = new Label("Aces")
    val p1AcesL = new Label()
    val p2AcesL = new Label()

    val mökitL = new Label("Mökit")
    val p1MökitL = new Label()
    val p2MökitL = new Label()

    // Used in 'update' method Seq(most cards, most spades, ten of D, two of S, aces, mökit, all points)
    val player1Points = Seq(p1MostCardsL, p1MostSpadesL, p1TenL, p1TwoL, p1AcesL, p1MökitL, player1L)
    val player2Points = Seq(p2MostCardsL, p2MostSpadesL, p2TenL, p2TwoL, p2AcesL, p2MökitL, player2L)

    statistics.add(player1NameL, 1, 0)
    statistics.add(player2NameL, 2, 0)

    statistics.add(mostCardsL, 0, 2)
    statistics.add(p1MostCardsL, 1, 2)
    statistics.add(p2MostCardsL, 2, 2)

    statistics.add(mostSpadesL, 0, 3)
    statistics.add(p1MostSpadesL, 1, 3)
    statistics.add(p2MostSpadesL, 2, 3)

    statistics.add(tenL, 0, 4)
    statistics.add(p1TenL, 1, 4)
    statistics.add(p2TenL, 2, 4)

    statistics.add(twoL, 0, 5)
    statistics.add(p1TwoL, 1, 5)
    statistics.add(p2TwoL, 2, 5)

    statistics.add(acesL, 0, 6)
    statistics.add(p1AcesL, 1, 6)
    statistics.add(p2AcesL, 2, 6)

    statistics.add(mökitL, 0, 7)
    statistics.add(p1MökitL, 1, 7)
    statistics.add(p2MökitL, 2, 7)

    // Labels for information about player's moves (number tells the row)
    val movesDuringGame = new VBox():
      this.minWidth <== stage.width/(13/3)
    val move1 = new Label("*"):
      this.minWidth <== stage.width/(13/3)
    val move2 = new Label("*"):
      this.minWidth <== stage.width/(13/3)
    val move3 = new Label("*"):
      this.minWidth <== stage.width/(13/3)
    val move4 = new Label("*"):
      this.minWidth <== stage.width/(13/3)
    val move5 = new Label("*"):
      this.minWidth <== stage.width/(13/3)
    val move6 = new Label("*"):
      this.minWidth <== stage.width/(13/3)
    val move7 = new Label("*"):
      this.minWidth <== stage.width/(13/3)
    val move8 = new Label("*"):
      this.minWidth <== stage.width/(13/3)
    val move9 = new Label("*"):
      this.minWidth <== stage.width/(13/3)
    val move10 = new Label("*"):
      this.minWidth <== stage.width/(13/3)
    val move11 = new Label("*"):
      this.minWidth <== stage.width/(13/3)
    val move12 = new Label("*"):
      this.minWidth <== stage.width/(13/3)
    val move13 = new Label("*"):
      this.minWidth <== stage.width/(13/3)
    val move14 = new Label("*"):
      this.minWidth <== stage.width/(13/3)
    val move15 = new Label("*"):
      this.minWidth <== stage.width/(13/3)
    val move16 = new Label("*"):
      this.minWidth <== stage.width/(13/3)

    // used in 'update' method
    val allMoves = Seq(move1, move2, move3, move4, move5, move6, move7, move8, move9, move10, move11, move12, move13, move14, move15, move16)

    movesDuringGame.children = allMoves

    gameInfo.children.addAll(playersL, player1L, player2L,
      currentRoundL, nextRoundButton, lastRound,
      statisticsL, statistics, movesDuringGame)

    // GUI of the game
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
    root.addColumn(1, gameInfo)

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
      numberOfDeckCards,
      Seq(player1Points, player2Points),
      allMoves,
      rounds,
      nextRoundButton)

    nextRoundButton.onMouseClicked = (_) =>
        playNextRound(game, nextRoundButton)
        update()

    // players' buttons name: {functionality and which player}
    placePOne.onMouseClicked = (_) =>
          placingCard(game.players.head, game.players.head.playerChosenCard.getOrElse(throw Exception()), allMoves)
          update()

    placePTwo.onMouseClicked = (_) =>
          placingCard(game.players.last, game.players.last.playerChosenCard.getOrElse(throw Exception()), allMoves)
          update()

    playPOne.onMouseClicked = (_) =>
          playingCard(game.players.head, game.players.head.playerChosenCard.getOrElse(throw Exception()), allMoves)
          update()

    playPTwo.onMouseClicked = (_) =>
          playingCard(game.players.last, game.players.last.playerChosenCard.getOrElse(throw Exception()), allMoves)
          update()

    collectOne.onMouseClicked = (_) =>
        collectingCards(game.players.head, game.table, allMoves)
        update()

    collectTwo.onMouseClicked = (_) =>
        collectingCards(game.players.last, game.table, allMoves)
        update()

    update()

    val scene = Scene(parent = root)
    stage.scene = scene


