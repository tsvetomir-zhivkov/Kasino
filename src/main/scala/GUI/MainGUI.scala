package GUI

import scalafx.application.JFXApp3
import scalafx.scene.Scene
import scalafx.scene.control.{Button, Label, TextField}
import scalafx.scene.layout.VBox
import Helper.*

object MainGUI extends JFXApp3:

  def start() =
    stage = new JFXApp3.PrimaryStage:
      title = "KasinoWithFriends"
      width = 500
      height = 300

    val root = new VBox()

    val startAGame = new Button("Start a new game")
    val credits = new Button("Credits")

    val twoVsTwo = new Button("2vs2")
    val threeVsThree = new Button("3vs3")
    val vsBot = new Button("1vsBot")

    val txt1 = TextField()
    val txt2 = TextField()

    val createGame = new Button("create"):
      this.onMouseClicked = (_) =>
        Helper.createGame(Seq(txt1.getText, txt2.getText))
        println("HO")
        TwoPlayersInterface.start()

    twoVsTwo.onMouseClicked = (event) =>
      root.children -= (twoVsTwo, threeVsThree, vsBot)
      root.children += (Label("Player1 name"),txt1, Label("Player2 name"), txt2, createGame )

    startAGame.onMouseClicked = (event) =>
        root.children -= startAGame
        root.children += (twoVsTwo, threeVsThree, vsBot)


    root.children += startAGame

    val scene = Scene(parent = root)
    stage.scene = scene
