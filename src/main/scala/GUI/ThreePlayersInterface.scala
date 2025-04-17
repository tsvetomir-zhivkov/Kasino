package GUI

import FileWriterReader.DataSaving
import GUI.Test.stage
import GameLogic.*
import javafx.geometry.{HPos, Pos, VPos}
import scalafx.application.JFXApp3
import scalafx.geometry.Insets
import scalafx.scene.Scene
import scalafx.scene.control.{Button, Label}
import scalafx.scene.image.ImageView
import scalafx.scene.layout.{Background, Border, ColumnConstraints, FlowPane, GridPane, HBox, RowConstraints, StackPane, VBox}
import scalafx.scene.paint.Color.{Black, White}
import Helper.*
import scalafx.scene.layout.Priority.Never
import scalafx.scene.paint.Color
import scalafx.scene.text.Font
import scalafx.stage.{Stage, StageStyle}

import scala.language.postfixOps

//margin = Insets(10, 200, 50, 200)
// GUI for two players (GameMode: 1vs1)
object ThreePlayersInterface extends JFXApp3:

  def start() =
    try
      stage = new JFXApp3.PrimaryStage:
        title = "Test"
        //this.width = 1300
        //this.height = 700
        this.setMaximized(true)

      val player1 = game.players.head
      val player2 = game.players.toSeq(1)
      val player3 = game.players.last

      val root = new GridPane():
        this.columnConstraints = Seq(
          new ColumnConstraints():
            this.hgrow = Never
            this.prefWidth <== stage.width/5.6,
          new ColumnConstraints():
            this.hgrow = Never
            this.prefWidth <== stage.width/1.7,
          new ColumnConstraints():
            this.hgrow = Never
            this.prefWidth <== stage.width/(13/3))
        this.rowConstraints = Seq(
          new RowConstraints())

      val gameInfo = new VBox():
        this.spacing = 10
        this.setStyle("-fx-background-color: rgba(255, 255, 255, 0.8);")
        this.minWidth <== stage.width/(13/3)

      // Players' info
      val playersL = new Label("PLAYERS"):
        this.margin = Insets(10,0,0,0)
        this.font = Font.font("Times New Roman", 20)
        this.minWidth <== stage.width/(13/3)
        this.setAlignment(Pos.CENTER)
        this.setStyle("-fx-font-weight: bold;")

      val playersG = new GridPane():
        this.margin = Insets(0,0,0,5)
        this.columnConstraints = Seq(
          new ColumnConstraints():
            this.minWidth <== gameInfo.width/2,
          new ColumnConstraints():
            this.minWidth <== gameInfo.width/2)
        this.rowConstraints = Seq(
          new RowConstraints():
            this.minHeight = 20,
          new RowConstraints():
            this.minHeight = 20,
          new RowConstraints():
            this.minHeight = 20)

      val player1LName = new Label(player1.name):
        this.setStyle("-fx-font-weight: bold;")
        this.font = Font.font("Times New Roman", 14)
      val player1LPoints = new Label(player1.getPoints.toString):
        this.font = Font.font("Times New Roman", 14)

      val player2LName = new Label(player2.name):
        this.setStyle("-fx-font-weight: bold;")
        this.font = Font.font("Times New Roman", 14)
      val player2LPoints = new Label(player2.getPoints.toString):
        this.font = Font.font("Times New Roman", 14)

      val player3LName = new Label(player3.name):
        this.setStyle("-fx-font-weight: bold;")
        this.font = Font.font("Times New Roman", 14)
      val player3LPoints = new Label(player3.getPoints.toString):
        this.font = Font.font("Times New Roman", 14)

      playersG.add(player1LName, 0, 0)
      playersG.add(player1LPoints, 1, 0)
      playersG.add(player2LName, 0, 1)
      playersG.add(player2LPoints, 1, 1)
      playersG.add(player3LName, 0, 2)
      playersG.add(player3LPoints, 1, 2)

      // Round info
      val currentRoundL = new Label("Current round: " + game.getRound.ID.toString):
        this.margin = Insets(0,0,5,5)
        this.font = Font.font("Times New Roman", 16)
        this.minWidth <== stage.width/(13/3)

      val nextRoundButton = new Button("Next Round"):
        this.margin = Insets(0,0,0,5)
        this.font = Font.font("Times New Roman", 16)
        this.setStyle("-fx-background-color: white;" + "-fx-text-fill: black;")
        this.minWidth <== stage.width/(13/3)
        this.setDisable(true)

      val lastRound = new Label("Last round: " + scala.math.max(game.getRound.ID - 1, 1).toString):
        this.font = Font.font("Times New Roman", 16)
        this.margin = Insets(0,0,5,5)
        this.setStyle("-fx-text-fill: black;")
        this.minWidth <== stage.width/(13/3)

      val rounds = Seq(currentRoundL, lastRound)

      // Statistics info
      val statisticsL = new Label("STATISTICS"):
        this.font = Font.font("Times New Roman", 20)
        this.minWidth <== stage.width/(13/3)
        this.setAlignment(Pos.CENTER)
        this.setStyle("-fx-font-weight: bold;")

      val statisticsHeight = 20

      val statistics = new GridPane():
        this.margin = Insets(0,0,0,5)
        this.columnConstraints = Seq(
          new ColumnConstraints():
            this.minWidth <== gameInfo.width/4,
          new ColumnConstraints():
            this.setHalignment(HPos.CENTER)
            this.minWidth <== gameInfo.width/4,
          new ColumnConstraints():
            this.setHalignment(HPos.CENTER)
            this.minWidth <== gameInfo.width/4,
          new ColumnConstraints():
            this.setHalignment(HPos.CENTER)
            this.minWidth <== gameInfo.width/4)
        this.rowConstraints = Seq(
          new RowConstraints():
            this.minHeight = statisticsHeight,
          new RowConstraints():
             this.minHeight = statisticsHeight,
          new RowConstraints():
             this.minHeight = statisticsHeight,
          new RowConstraints():
             this.minHeight = statisticsHeight,
          new RowConstraints():
             this.minHeight = statisticsHeight,
          new RowConstraints():
             this.minHeight = statisticsHeight,
          new RowConstraints():
             this.minHeight = statisticsHeight)

      val player1NameL = new Label(player1.name):
        this.font = Font.font("Times New Roman", 16)
      val player2NameL = new Label(player2.name):
        this.font = Font.font("Times New Roman", 16)
      val player3NameL = new Label(player3.name):
        this.font = Font.font("Times New Roman", 16)

      val mostCardsL = new Label("Most Cards"):
        this.font = Font.font("Times New Roman", 15)
      val p1MostCardsL = new Label():
        this.font = Font.font("Times New Roman", 15)
      val p2MostCardsL = new Label():
        this.font = Font.font("Times New Roman", 15)
      val p3MostCardsL = new Label():
        this.font = Font.font("Times New Roman", 15)


      val mostSpadesL = new Label("Most Spades"):
        this.font = Font.font("Times New Roman", 15)
      val p1MostSpadesL = new Label():
        this.font = Font.font("Times New Roman", 15)
      val p2MostSpadesL = new Label():
        this.font = Font.font("Times New Roman", 15)
      val p3MostSpadesL = new Label():
        this.font = Font.font("Times New Roman", 15)

      val tenL = new Label("10♢"):
        this.font = Font.font("Times New Roman", 15)
      val p1TenL = new Label():
        this.font = Font.font("Times New Roman", 15)
      val p2TenL = new Label():
        this.font = Font.font("Times New Roman", 15)
      val p3TenL = new Label():
        this.font = Font.font("Times New Roman", 15)

      val twoL = new Label("2♤"):
        this.font = Font.font("Times New Roman", 15)
      val p1TwoL = new Label():
        this.font = Font.font("Times New Roman", 15)
      val p2TwoL = new Label():
        this.font = Font.font("Times New Roman", 15)
      val p3TwoL = new Label():
        this.font = Font.font("Times New Roman", 15)

      val acesL = new Label("Aces"):
        this.font = Font.font("Times New Roman", 15)
      val p1AcesL = new Label():
        this.font = Font.font("Times New Roman", 15)
      val p2AcesL = new Label():
        this.font = Font.font("Times New Roman", 15)
      val p3AcesL = new Label():
        this.font = Font.font("Times New Roman", 15)

      val mökitL = new Label("Mökit"):
        this.font = Font.font("Times New Roman", 15)
      val p1MökitL = new Label():
        this.font = Font.font("Times New Roman", 15)
      val p2MökitL = new Label():
        this.font = Font.font("Times New Roman", 15)
      val p3MökitL = new Label():
        this.font = Font.font("Times New Roman", 15)

      // Used in 'update' method Seq(most cards, most spades, ten of D, two of S, aces, mökit, all points)
      val player1Points = Seq(p1MostCardsL, p1MostSpadesL, p1TenL, p1TwoL, p1AcesL, p1MökitL, player1LPoints)
      val player2Points = Seq(p2MostCardsL, p2MostSpadesL, p2TenL, p2TwoL, p2AcesL, p2MökitL, player2LPoints)
      val player3Points = Seq(p3MostCardsL, p3MostSpadesL, p3TenL, p3TwoL, p3AcesL, p3MökitL, player3LPoints)

      statistics.add(player1NameL, 1, 0)
      statistics.add(player2NameL, 2, 0)
      statistics.add(player3NameL, 3, 0)

      statistics.add(mostCardsL, 0, 2)
      statistics.add(p1MostCardsL, 1, 2)
      statistics.add(p2MostCardsL, 2, 2)
      statistics.add(p3MostCardsL, 3, 2)


      statistics.add(mostSpadesL, 0, 3)
      statistics.add(p1MostSpadesL, 1, 3)
      statistics.add(p2MostSpadesL, 2, 3)
      statistics.add(p3MostSpadesL, 3, 3)

      statistics.add(tenL, 0, 4)
      statistics.add(p1TenL, 1, 4)
      statistics.add(p2TenL, 2, 4)
      statistics.add(p3TenL, 3, 4)

      statistics.add(twoL, 0, 5)
      statistics.add(p1TwoL, 1, 5)
      statistics.add(p2TwoL, 2, 5)
      statistics.add(p3TwoL, 3, 5)

      statistics.add(acesL, 0, 6)
      statistics.add(p1AcesL, 1, 6)
      statistics.add(p2AcesL, 2, 6)
      statistics.add(p3AcesL, 3, 6)

      statistics.add(mökitL, 0, 7)
      statistics.add(p1MökitL, 1, 7)
      statistics.add(p2MökitL, 2, 7)
      statistics.add(p3MökitL, 3, 7)

      // Labels for information about player's moves (number tells the row)
      val movesDuringGame = new VBox():
        this.margin = Insets(5,0,10,5)
        this.setAlignment(Pos.CENTER_LEFT)
        this.spacing = 2.0
        this.minWidth <== stage.width/(13/3)
      val move1 = new Label():
        this.font = Font.font("Times New Roman", 13)
        this.minWidth <== stage.width/(13/3)
      val move2 = new Label():
        this.font = Font.font("Times New Roman", 13)
        this.minWidth <== stage.width/(13/3)
      val move3 = new Label():
        this.font = Font.font("Times New Roman", 13)
        this.minWidth <== stage.width/(13/3)
      val move4 = new Label():
        this.font = Font.font("Times New Roman", 13)
        this.minWidth <== stage.width/(13/3)
      val move5 = new Label():
        this.font = Font.font("Times New Roman", 13)
        this.minWidth <== stage.width/(13/3)
      val move6 = new Label():
        this.font = Font.font("Times New Roman", 13)
        this.minWidth <== stage.width/(13/3)
      val move7 = new Label():
        this.font = Font.font("Times New Roman", 13)
        this.minWidth <== stage.width/(13/3)
      val move8 = new Label():
        this.font = Font.font("Times New Roman", 13)
        this.minWidth <== stage.width/(13/3)
      val move9 = new Label():
        this.font = Font.font("Times New Roman", 13)
        this.minWidth <== stage.width/(13/3)
      val move10 = new Label():
        this.font = Font.font("Times New Roman", 13)
        this.minWidth <== stage.width/(13/3)
      val move11 = new Label():
        this.font = Font.font("Times New Roman", 13)
        this.minWidth <== stage.width/(13/3)
      val move12 = new Label():
        this.font = Font.font("Times New Roman", 13)
        this.minWidth <== stage.width/(13/3)
      val move13 = new Label():
        this.font = Font.font("Times New Roman", 13)
        this.minWidth <== stage.width/(13/3)
      val move14 = new Label():
        this.font = Font.font("Times New Roman", 13)
        this.minWidth <== stage.width/(13/3)


      // used in 'update' method
      val allMoves = Seq(move1, move2, move3, move4, move5, move6, move7, move8, move9, move10, move11, move12, move13, move14)

      movesDuringGame.children = allMoves

      val buttons = new HBox():
        this.margin = Insets(0,10,0,0)
        this.setAlignment(Pos.BOTTOM_RIGHT)

      val close = new Button("CLOSE"):
        this.font = Font.font("Times New Roman", 14)
        this.setStyle("-fx-background-color: white;" + "-fx-text-fill: black;")
        this.onMouseClicked = (_) =>
          stage.close()

      buttons.children.addAll(close)

      gameInfo.children.addAll(playersL, playersG,
        currentRoundL, nextRoundButton, lastRound,
        statisticsL, statistics, movesDuringGame, buttons)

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

      root.addColumn(1, gameInterface)
      root.addColumn(2, gameInfo)

      val table = new GridPane():
        this.columnConstraints = Seq(
          new ColumnConstraints():
            this.hgrow = Never
            this.prefWidth <== gameInterface.width/1.25,
          new ColumnConstraints():
            this.prefWidth <== gameInterface.width/5)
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

      val playerThree = new GridPane():
        this.columnConstraints = Seq(
          new ColumnConstraints():
            this.prefWidth <== stage.width/5.6)
        this.rowConstraints = Seq(
          new RowConstraints():
            this.minHeight <== stage.height/4.7,
          new RowConstraints():
            this.minHeight <== stage.height/1.4,
          new RowConstraints():
            this.minHeight <== stage.height/14
            this.setValignment(VPos.BOTTOM))

      root.addColumn(0, playerThree)

      val playerThreeFunctionality = new GridPane():
          this.columnConstraints = Seq(
            new ColumnConstraints():
              this.prefWidth <== playerThree.width/1.5,
            new ColumnConstraints())
          this.rowConstraints = Seq(
            new RowConstraints():
              this.minHeight = 500)

      gameInterface.addRow(0, playerTwo)
      gameInterface.addRow(1, table)
      gameInterface.addRow(2, playerOne)
      playerTwo.addColumn(1, playerTwoFunctionality)
      playerOne.addColumn(1, playerOneFunctionality)
      playerThree.addRow(1, playerThreeFunctionality)

      // table (cards and deck)
      val deck = new StackPane():
        this.prefWidth <== gameInterface.width/5

      val tableCards = new FlowPane():
        this.prefWidth <== gameInterface.width/1.25
        this.setAlignment(Pos.CENTER)
        hgap = cardGap
        vgap = 5.0

      val numberOfDeckCards = new Label():
        this.setFont(new Font("Times New Roman", 40))
        this.setStyle("-fx-font-weight: regular;")
        this.setTextFill(Color.White)

      table.addColumn(0, tableCards)
      table.addColumn(1, deck)

      // players' hands and collected cards
      val playerOneCards = new FlowPane():
        this.margin = Insets(0, 0, 10, 0)
        this.setAlignment(Pos.CENTER)
        this.minWidth <== gameInterface.width/1.7
        // Space between cards
        hgap = cardGap

      playerOneFunctionality.addRow(1, playerOneCards)

      val playerOneCollectedCards = new StackPane():
        this.setAlignment(Pos.BOTTOM_LEFT)
        this.margin = Insets(0,0,15,5)
        this.minWidth <== gameInterface.width/4.2

      playerOne.addColumn(0, playerOneCollectedCards)

      val playerTwoCards = new FlowPane():
        this.setAlignment(Pos.CENTER)
        this.minWidth <== gameInterface.width/1.7
        hgap = cardGap

      playerTwoFunctionality.addRow(0, playerTwoCards)

      val playerTwoCollectedCards = new StackPane():
        this.setAlignment(Pos.TOP_LEFT)
        this.margin = Insets(15,5,0,0)
        this.minWidth <== gameInterface.width/4.2

      playerTwo.addColumn(0, playerTwoCollectedCards)

      val playerThreeCards = new FlowPane():
        this.setAlignment(Pos.CENTER_LEFT)
        this.margin = Insets(0,0,0,30)
        // Space between cards
        vgap = -30

      playerThreeFunctionality.addColumn(0, playerThreeCards)

      val playerThreeCollectedCards = new StackPane():
         this.setAlignment(Pos.TOP_LEFT)
         this.margin = Insets(0,0,0,42)
         this.minWidth <== stage.width/(4.2*1.3)

      playerThree.addRow(0, playerThreeCollectedCards)
      // players' buttons
      val playerOneButtons = new VBox():
        this.margin = Insets(0,0,15,10)
        this.setAlignment(Pos.BOTTOM_LEFT)
        this.spacing = 5.0
      val playerTwoButtons = new VBox():
        this.margin = Insets(15,0,0,10)
        this.setAlignment(Pos.TOP_LEFT)
        this.spacing = 5.0
      val playerThreeButtons = new HBox():
        this.minHeight <== stage.height/28
        this.margin = Insets(10,0,5,5)
        this.setAlignment(Pos.TOP_LEFT)
        this.spacing = 5.0

      val playerOneCollecting = new HBox():
        this.spacing = 5.0
        this.margin = Insets(0,0,23,0)
        this.minWidth <== gameInterface.width/1.7
        this.setAlignment(Pos.BOTTOM_CENTER)
        this.setVisible(false)
      val playerTwoCollecting = new HBox():
        this.spacing = 5.0
        this.margin = Insets(23,0,0,0)
        this.minWidth <== gameInterface.width/1.7
        this.setAlignment(Pos.TOP_CENTER)
        this.setVisible(false)
      val playerThreeCollecting = new HBox():
        this.minHeight <== stage.height/28
        this.spacing = 5.0
        this.minWidth <== playerThreeFunctionality.width/2.9
        this.setAlignment(Pos.TOP_CENTER)
        this.setVisible(false)

      val playerThreeAllButtos = new VBox():
        this.setAlignment(Pos.CENTER)
        this.children = Seq(playerThreeCollecting, playerThreeButtons)

      val placePOne = new Button("PLACE"):
        this.font = Font.font("Times New Roman", 14)
        this.setStyle("-fx-background-color: white;" + "-fx-text-fill: black;")
        this.setDisable(true)
      val placePTwo = new Button("PLACE"):
        this.font = Font.font("Times New Roman", 14)
        this.setStyle("-fx-background-color: white;" + "-fx-text-fill: black;")
        this.setDisable(true)
      val placePThree = new Button("PLACE"):
        this.font = Font.font("Times New Roman", 14)
        this.setStyle("-fx-background-color: white;" + "-fx-text-fill: black;")
        this.setDisable(true)

      val playPOne = new Button("PLAY"):
        this.font = Font.font("Times New Roman", 14)
        this.setStyle("-fx-background-color: white;" + "-fx-text-fill: black;")
        this.setDisable(true)
      val playPTwo = new Button("PLAY"):
        this.font = Font.font("Times New Roman", 14)
        this.setStyle("-fx-background-color: white;" + "-fx-text-fill: black;")
        this.setDisable(true)
      val playPThree = new Button("PLAY"):
        this.font = Font.font("Times New Roman", 14)
        this.setStyle("-fx-background-color: white;" + "-fx-text-fill: black;")
        this.setDisable(true)

      val collectOne = new Button("COLLECT"):
        this.font = Font.font("Times New Roman", 14)
        this.setStyle("-fx-background-color: white;" + "-fx-text-fill: black;")
        this.setDisable(true)
      val collectTwo = new Button("COLLECT"):
        this.font = Font.font("Times New Roman", 14)
        this.setStyle("-fx-background-color: white;" + "-fx-text-fill: black;")
        this.setDisable(true)
      val collectThree = new Button("COLLECT"):
        this.font = Font.font("Times New Roman", 14)
        this.setStyle("-fx-background-color: white;" + "-fx-text-fill: black;")
        this.setDisable(true)

      val forfeitOne = new Button("FORFEIT"):
        this.font = Font.font("Times New Roman", 14)
        this.setStyle("-fx-background-color: white;" + "-fx-text-fill: black;")
        this.onMouseClicked = (_) =>
          val winners: Seq[Player] = game.players.filter( _ != player1 ).toSeq
          if winners.length == 1 then
            winStage(winners.head, gameInfo, nextRoundButton, "forfeit", player1)
          else
            drawStage(winners, gameInfo, nextRoundButton, "forfeit", player1)
          createGame(game.players.map(_.name).toSeq, game.gameMode)
      val forfeitTwo = new Button("FORFEIT"):
        this.font = Font.font("Times New Roman", 14)
        this.setStyle("-fx-background-color: white;" + "-fx-text-fill: black;")
        this.onMouseClicked = (_) =>
          val winners: Seq[Player] = game.players.filter( _ != player2 ).toSeq
          if winners.length == 1 then
            winStage(winners.head, gameInfo, nextRoundButton, "forfeit", player2)
          else
            drawStage(winners, gameInfo, nextRoundButton, "forfeit", player2)
          createGame(game.players.map(_.name).toSeq, game.gameMode)
      val forfeitThree = new Button("FORFEIT"):
        this.font = Font.font("Times New Roman", 14)
        this.setStyle("-fx-background-color: white;" + "-fx-text-fill: black;")
        this.onMouseClicked = (_) =>
          val winners: Seq[Player] = game.players.filter( _ != player3 ).toSeq
          if winners.length == 1 then
            winStage(winners.head, gameInfo, nextRoundButton, "forfeit", player3)
          else
            drawStage(winners, gameInfo, nextRoundButton, "forfeit", player3)


      val cardValueOne = new Label():
        this.margin = Insets(0,0,5,0)
        this.font = Font.font("Times New Roman", 14)
        this.setStyle("-fx-text-fill: white;")
      val cardValueTwo = new Label():
        this.margin = Insets(5,0,0,0)
        this.font = Font.font("Times New Roman", 14)
        this.setStyle("-fx-text-fill: white;")
      val cardValueThree = new Label():
        this.margin = Insets(0,0,3,0)
        this.font = Font.font("Times New Roman", 14)
        this.setStyle("-fx-text-fill: white;")

      playerOneButtons.children.addAll(placePOne, playPOne, forfeitOne)
      playerTwoButtons.children.addAll(placePTwo, playPTwo, forfeitTwo)
      playerThreeButtons.children.addAll(forfeitThree, playPThree, placePThree)


      playerOneCollecting.children.addAll(cardValueOne, collectOne)
      playerTwoCollecting.children.addAll(cardValueTwo, collectTwo)
      playerThreeCollecting.children.addAll(cardValueThree, collectThree)

      playerOneFunctionality.addRow(0, playerOneCollecting)
      playerTwoFunctionality.addRow(1, playerTwoCollecting)
      //playerThreeFunctionality.addColumn(1, playerThreeCollecting)

      playerOne.addColumn(2, playerOneButtons)
      playerTwo.addColumn(2, playerTwoButtons)
      playerThree.addRow(2, playerThreeAllButtos)

      // Method for updating the GUI after every move
      def update() = updateGame(
        game.players.toSeq,
        Seq(playerOneCards, playerTwoCards, playerThreeCards),
        Seq(playerOneCollectedCards, playerTwoCollectedCards, playerThreeCollectedCards),
        Seq(placePOne, placePTwo, placePThree),
        Seq(playPOne, playPTwo, playPThree),
        Seq(collectOne, collectTwo, collectThree),
        Seq(forfeitOne, forfeitTwo, forfeitThree),
        Seq(playerOneCollecting, playerTwoCollecting, playerThreeCollecting),
        Seq(cardValueOne, cardValueTwo, cardValueThree),
        game.table,
        tableCards,
        deck,
        numberOfDeckCards,
        Seq(player1Points, player2Points, player3Points),
        allMoves,
        rounds,
        nextRoundButton)

      nextRoundButton.onMouseClicked = (_) =>
          playNextRound(game, nextRoundButton, rounds)
          update()

      // players' buttons name: {functionality and which player}
      placePOne.onMouseClicked = (_) =>
            placingCard(player1, player1.playerChosenCard.getOrElse(throw Exception()), allMoves)
            update()

      placePTwo.onMouseClicked = (_) =>
            placingCard(player2, player2.playerChosenCard.getOrElse(throw Exception()), allMoves)
            update()

      placePThree.onMouseClicked = (_) =>
            placingCard(player3, player3.playerChosenCard.getOrElse(throw Exception()), allMoves)
            update()

      playPOne.onMouseClicked = (_) =>
            playingCard(player1, player1.playerChosenCard.getOrElse(throw Exception()), allMoves)
            update()

      playPTwo.onMouseClicked = (_) =>
            playingCard(player2, player2.playerChosenCard.getOrElse(throw Exception()), allMoves)
            update()

      playPThree.onMouseClicked = (_) =>
            playingCard(player3, player3.playerChosenCard.getOrElse(throw Exception()), allMoves)
            update()

      collectOne.onMouseClicked = (_) =>
          collectingCards(player1, game.table, allMoves)
          update()
          if winner.nonEmpty then
            if winner.length == 1 then
              winStage(winner.head, gameInfo, nextRoundButton, "points", player1)
            else
              drawStage(winner, gameInfo, nextRoundButton, "points", player1)

      collectTwo.onMouseClicked = (_) =>
          collectingCards(player2, game.table, allMoves)
          update()
          if winner.nonEmpty then
            if winner.length == 1 then
              winStage(winner.head, gameInfo, nextRoundButton,  "points", player2)
            else
              drawStage(winner, gameInfo, nextRoundButton, "points", player2)

      collectThree.onMouseClicked = (_) =>
          collectingCards(player3, game.table, allMoves)
          update()
          if winner.nonEmpty then
            if winner.length == 1 then
              winStage(winner.head, gameInfo, nextRoundButton,  "points", player3)
            else
              drawStage(winner, gameInfo, nextRoundButton, "points", player3)

      startTurn(allMoves)
      update()

      root.setStyle(
        "-fx-background-image: url('GameBackground.jpg');" +
        "-fx-background-size: cover;" +
        "-fx-background-position: center center;")

      val scene = Scene(parent = root)
      stage.scene = scene

    catch
      case e: Exception => errorStage(e.toString)


  private def winStage(player: Player, info: VBox, nextRoundB: Button, reason: String, forfeitP: Player) =

    // Delete the game
    DataSaving.delete()
    val newRoot = new HBox()
    val winRoot = new VBox():
      this.minWidth <== stage.width/1.345
      this.setAlignment(Pos.CENTER)
      this.spacing = 10.0

    val gameOver = new Label("GAME OVER"):
      this.font = Font.font("Times New Romans", 32)
      this.setStyle("-fx-text-fill: white;" + "-fx-font-weight: bold;")

    val winner = new Label("WINNER: " + player.name):
      this.font = Font.font("Times New Romans", 25)
      this.setStyle("-fx-text-fill: white;" + "-fx-font-weight: regular;")

    val reasonL = new Label():
      this.font = Font.font("Times New Romans", 20)
      this.setStyle("-fx-text-fill: white;" + "-fx-font-weight: regular;")

    reasonL.text =
      reason match
        case "points" => s"${player.name} got ${game.pointsToWin} points"
        case "forfeit" => s"${forfeitP.name} forfeited the match"

    val buttons = new HBox():
      this.setAlignment(Pos.CENTER)
      this.spacing = 10.0

    val restart = new Button("RESTART"):
       this.font = Font.font("Times New Roman", 16)
       this.setStyle("-fx-background-color: white;" + "-fx-text-fill: black;")
       this.onMouseClicked = (_) =>
         restartGame()
         ThreePlayersInterface.start()

    val close = new Button("CLOSE"):
       this.font = Font.font("Times New Roman", 14)
       this.setStyle("-fx-background-color: white;" + "-fx-text-fill: black;")
       this.onMouseClicked = (_) =>
         stage.close()
         stage.close()

    buttons.children.addAll(restart, close)
    winRoot.children.addAll(gameOver, winner, reasonL, buttons)
    newRoot.children.addAll(winRoot, info)

     newRoot.setStyle(
      "-fx-background-image: url('GameBackground.jpg');" +
      "-fx-background-size: cover;" +
      "-fx-background-position: center center;" +
      "-fx-background-color: blur(35px);")

    nextRoundB.setDisable(true)
    val winScene = new Scene(parent = newRoot)
    stage.scene = winScene


  private def drawStage(players: Seq[Player], info: VBox, nextRoundB: Button, reason: String, forfeitP: Player) =

    // Delete the game
    DataSaving.delete()
    val newRoot = new HBox()
    val drawRoot = new VBox():
      this.minWidth <== stage.width/1.345
      this.setAlignment(Pos.CENTER)
      this.spacing = 10.0

    val draw = new Label("DRAW"):
      this.font = Font.font("Times New Romans", 32)
      this.setStyle("-fx-text-fill: white;" + "-fx-font-weight: bold;")

    val winnersL = new Label("WINNERS: " + players.map( _.name ).mkString(" and ")):
      this.font = Font.font("Times New Romans", 25)
      this.setStyle("-fx-text-fill: white;" + "-fx-font-weight: regular;")

    val reasonL = new Label():
      this.font = Font.font("Times New Romans", 20)
      this.setStyle("-fx-text-fill: white;" + "-fx-font-weight: regular;")

    reasonL.text =
      reason match
        case "points" => s"${players.map( _.name ).mkString(" and ")} got ${game.pointsToWin} points"
        case "forfeit" => s"${forfeitP.name} forfeited the match"

    val buttons = new HBox():
      this.setAlignment(Pos.CENTER)
      this.spacing = 10.0

    val restart = new Button("RESTART"):
       this.font = Font.font("Times New Roman", 16)
       this.setStyle("-fx-background-color: white;" + "-fx-text-fill: black;")
       this.onMouseClicked = (_) =>
         restartGame()
         ThreePlayersInterface.start()

    val close = new Button("CLOSE"):
       this.font = Font.font("Times New Roman", 14)
       this.setStyle("-fx-background-color: white;" + "-fx-text-fill: black;")
       this.onMouseClicked = (_) =>
         stage.close()
         stage.close()

    buttons.children.addAll(restart, close)
    drawRoot.children.addAll(draw, winnersL, reasonL, buttons)
    newRoot.children.addAll(drawRoot, info)


     newRoot.setStyle(
      "-fx-background-image: url('GameBackground.jpg');" +
      "-fx-background-size: cover;" +
      "-fx-background-position: center center;" +
      "-fx-background-color: blur(35px);")

    nextRoundB.setDisable(true)
    val drawScene = new Scene(parent = newRoot)
    stage.scene = drawScene

  private def errorStage(error: String) =

    val loadStage = new Stage

    val newRoot = new VBox():
      this.setAlignment(Pos.CENTER)
      this.spacing = 10.0

    val errorL = new Label("ERROR"):
      this.font = Font.font("Times New Romans", 25)
      this.setStyle("-fx-text-fill: black;" + "-fx-font-weight: bold;")

    val reasonL = new Label(error):
      this.font = Font.font("Times New Romans", 16)
      this.setStyle("-fx-text-fill: black;" + "-fx-font-weight: bold;")

    val ok = new Button("OKAY"):
      this.font = Font.font("Times New Romans", 14)
      this.setStyle("-fx-text-fill: black;")
      this.onMouseClicked = (_) =>
        loadStage.close()

    newRoot.children.addAll(errorL, reasonL, ok)

    val scene = new Scene(parent = newRoot, 300, 150)
    loadStage.initStyle(StageStyle.Undecorated)

    loadStage.scene = scene
    loadStage.show()
