package GUI

import FileWriterReader.{DataReading, DataSaving}
import scalafx.application.JFXApp3
import scalafx.scene.Scene
import scalafx.scene.control.{Button, ChoiceBox, Label, TextField}
import scalafx.scene.layout.{Border, HBox, VBox}
import Helper.*
import javafx.geometry.Pos
import javafx.scene.layout.Background
import scalafx.collections.ObservableBuffer
import scalafx.scene.paint.Color.White
import scalafx.scene.text.Font
import scalafx.stage.{Stage, StageStyle}
import scalafx.stage.StageStyle.Undecorated

import java.io.File

object MainGUI extends JFXApp3:

  def start() =
    try
      stage = new JFXApp3.PrimaryStage:
        title = "KasinoWithFriends"
        width = 500
        height = 300
  
      // Main Scene
      val startScene = new VBox():
        this.spacing = 5.0
        this.setAlignment(Pos.CENTER)
  
      val closeGame1 = new Button("CLOSE"):
        this.font = Font.font("Times New Roman", 14)
        this.setStyle("-fx-background-color: white;" + "-fx-text-fill: black;")
        this.onMouseClicked = (_) =>
          stage.close()
  
      val closeGame2 = new Button("CLOSE"):
        this.font = Font.font("Times New Roman", 12)
        this.setStyle("-fx-background-color: white;" + "-fx-text-fill: black;")
        this.onMouseClicked = (_) =>
          stage.close()

      val closeGame3 = new Button("CLOSE"):
        this.font = Font.font("Times New Roman", 12)
        this.setStyle("-fx-background-color: white;" + "-fx-text-fill: black;")
        this.onMouseClicked = (_) =>
          stage.close()
  
      val startGameB = new Button("START A NEW GAME"):
        this.setBorder(Border.stroke(White))
        this.setStyle("-fx-background-color: white;" + "-fx-text-fill: black;")
        this.font = Font.font("Times New Roman", 16)
      startScene.children.addAll(startGameB, closeGame1)
  
      // Scene when user choses game mode
      val gameModeInterface = new HBox()
  
      val playersInfo = new VBox():
        this.minWidth <== stage.width*0.8
        this.setAlignment(Pos.CENTER)
        this.setSpacing(5.0)
  
      val labels = new VBox():
        this.minWidth <== stage.width/8
        this.setAlignment(Pos.CENTER)
        this.setSpacing(5.0)
  
      val player1L = new Label("Player1"):
        this.setStyle("-fx-text-fill: white;")
      val player1Name = new TextField()
  
      val player2L = new Label("Player2"):
        this.setStyle("-fx-text-fill: white;")
      val player2Name = new TextField()
  
      val player3L = new Label("Player3"):
        this.setStyle("-fx-text-fill: white;")
      val player3Name = new TextField()
  
      val gameMode = new ChoiceBox[String](ObservableBuffer("1 VS 1", "1 VS 1 VS 1", "1 VS BOT")):
        this.value = "1 VS 1"
        this.setStyle("-fx-background-color: white;" + "-fx-text-fill: black;")
  
      val buttons = new HBox():
        this.setAlignment(Pos.CENTER)
        this.spacing = 10.0

      // bot's difficulty
      val difficultyB = new ChoiceBox[String](ObservableBuffer("EASY", "MEDIUM", "HARD")):
        this.value = "EASY"
        this.setStyle("-fx-background-color: white;" + "-fx-text-fill: black;")

      val createGame = new Button("CREATE"):
        this.setStyle("-fx-background-color: white;" + "-fx-text-fill: black;")
        this.font = Font.font("Times New Roman", 14)
        this.onMouseClicked = (_) =>
          gameMode.getValue match
            case "1 VS 1" =>
              if player1Name.text.value.isEmpty || player2Name.text.value.isEmpty then
                errorStage("Name required to create a game")
              else if player1Name.text.value == player2Name.text.value then
                errorStage("Names must be unique")
              else
                Helper.createGame(Seq(player1Name.getText, player2Name.getText), "OneVsOne")
                TwoPlayersInterface.start()
  
            case "1 VS 1 VS 1" =>
              if player1Name.text.value.isEmpty || player2Name.text.value.isEmpty || player3Name.text.value.isEmpty then
                errorStage("Name required to create a game")
              else if player1Name.text.value == player2Name.text.value || player1Name.text.value == player3Name.text.value ||
                player2Name.text.value == player3Name.text.value then
                errorStage("Names must be unique")
              else
                Helper.createGame(Seq(player1Name.getText, player2Name.getText, player3Name.getText), "OneVsOneVsOne")
                ThreePlayersInterface.start()

            case "1 VS BOT" =>
              if player1Name.text.value.isEmpty then
                errorStage("Name required to create a game")
              else if player1Name.text.value == "Otto Seppälä" then
                errorStage("Name must be unique")
              else
                Helper.createGame(Seq(player1Name.getText), "OneVsBot",
                  difficultyB.getValue match
                    case "EASY" => 1
                    case "MEDIUM" => 2
                    case "HARD" => 3
                )
                TwoPlayersInterface.start()

      buttons.children = Seq(createGame, closeGame2)
  
      gameMode.value.onChange{(_, _, value) =>
        value match
          case "1 VS 1" =>
            playersInfo.children = Seq(gameMode, player1Name, player2Name, buttons)
            labels.children = Seq(player1L, player2L)
          case "1 VS 1 VS 1" =>
            playersInfo.children = Seq(gameMode, player1Name, player2Name, player3Name, buttons)
            labels.children = Seq(player1L, player2L, player3L)
          case "1 VS BOT" =>
            playersInfo.children = Seq(gameMode, difficultyB, player1Name, buttons)
            labels.children = Seq(new Label(" "), player1L)
      }

      val hardBot = new Label("Bot is currently unavailable - coming soon!"):
         this.setStyle("-fx-background-color: rgba(0,0,0,0.7);" + "-fx-text-fill: white;" + "-fx-font-weight: bold;")
         this.font = Font.font("Times New Romans", 16)

      difficultyB.value.onChange{(_,_, value) =>
        value match
          case "HARD" =>
            playersInfo.children = Seq(gameMode, difficultyB, player1Name, hardBot, closeGame3)
            labels.children = Seq(player1L)
          case _ =>
            playersInfo.children = Seq(gameMode, difficultyB, player1Name, buttons)
            labels.children = Seq(new Label(" "), player1L)
      }

      // textBoxes, choiceBox and button
      playersInfo.children = Seq(gameMode, player1Name, player2Name, buttons)
      // labels
      labels.children = Seq(player1L, player2L)
      // scene
      gameModeInterface.children = Seq(labels, playersInfo)
  
      // Buttons' functions
      startGameB.onMouseClicked = (_) =>
        try
          val file = new File(DataSaving.fileName)
          if file.exists() && file.length() > 0 then
            loadLastGame(file)
          else
            stage.scene = Scene(parent = gameModeInterface)
        catch
          case e => throw Exception("FILE: reading error")
  
      // Background picture
      gameModeInterface.setStyle(
        "-fx-background-image: url('background.jpg');" +
        "-fx-background-size: cover;" +
        "-fx-background-position: center center;")
  
      startScene.setStyle(
        "-fx-background-image: url('background.jpg');" +
        "-fx-background-size: cover;" +
        "-fx-background-position: center center;")
  
      stage.initStyle(StageStyle.Undecorated)
  
      val scene = Scene(parent = startScene)
      stage.scene = scene
    catch
      case e: Exception => errorStage(e.toString)

  // asking if the user wants to continue the previous game
  private def loadLastGame(file: File) =
    try
      val loadStage = new Stage
  
      val lScene = new VBox():
        this.setAlignment(Pos.CENTER)
        this.spacing = 10.0
  
      val label1 = new Label("GAME FOUND"):
        this.font = Font.font("Times New Romans", 25)
        this.setStyle("-fx-text-fill: black;" + "-fx-font-weight: bold;")
  
      val label2 = new Label("Do you want to continue your game?"):
        this.font = Font.font("Times New Romans", 16)
        this.setStyle("-fx-text-fill: black;")
  
      val buttons = new HBox():
        this.setAlignment(Pos.CENTER)
        this.spacing = 10.0
  
      val yes = new Button("YES"):
        this.font = Font.font("Times New Romans", 14)
        this.setStyle("-fx-text-fill: black;")
        this.onMouseClicked = (_) =>
          DataReading.loadGame()
          game.gameMode match
            case "OneVsBot" =>
              TwoPlayersInterface.start()
              loadStage.close()
            case "OneVsOne" =>
              TwoPlayersInterface.start()
              loadStage.close()
            case "OneVsOneVsOne" =>
              ThreePlayersInterface.start()
              loadStage.close()
  
      val no = new Button("NO"):
        this.font = Font.font("Times New Romans", 14)
        this.setStyle("-fx-text-fill: black;")
        this.onMouseClicked = (_) =>
          file.delete()
          loadStage.close()
  
      buttons.children.addAll(yes, no)
      lScene.children.addAll(label1, label2, buttons)
  
      val scene = new Scene(parent = lScene, 300, 150)
      loadStage.initStyle(StageStyle.Undecorated)
  
      loadStage.scene = scene
      loadStage.show()
    catch
      case e: Exception => errorStage(e.toString)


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