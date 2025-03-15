package GUI

import GameLogic.*
import scalafx.application.JFXApp3
import scalafx.scene.Scene
import scalafx.scene.control.{Button, Label}
import scalafx.scene.image.ImageView
import scalafx.scene.layout.{FlowPane, HBox, Pane, VBox}

import scala.collection.mutable.Buffer


private def updateFlowPane(flowPane: FlowPane, changeinCards: Buffer[ImageView], who: String) =
  flowPane.children.clear()
  flowPane.children = changeinCards :+ Label(who)



object TestInterface extends JFXApp3:

  def start() =
    stage = new JFXApp3.PrimaryStage:
      title = "Test"
      width = 1000
      height = 600

    //test
    val p1 = Player("Stefan")
    val p2 = Player("Juho")
    val table = Table()
    table.joinTable(p1)
    table.joinTable(p2)
    table.shuffleCards()

    // Either val or def
    def player2 = p2.playersHand.map( n =>
      new ImageView(n.pictureURL) {
        fitWidth = 100.0
        fitHeight = 100.0 })

    def player1 = p1.playersHand.map( n =>
      new ImageView(n.pictureURL) {
        fitWidth = 100.0
        fitHeight = 100.0 })

    def table1 = table.cardsOnTable.map( n =>
      new ImageView(n.pictureURL) {
        fitWidth = 100.0
        fitHeight = 100.0 })

    val flow1 = new FlowPane():
      children = player2 :+ Label("player2")

    val flow2 = new FlowPane():
      children = table1 :+ Label("table")

    val flow3 = new FlowPane():
      children = player1 :+ Label("player1")

    val cards = new VBox:
      children = Array(flow1, flow2, flow3)

    val deal = new Button("dealCards"):
      onAction = (event) =>
        p1.dealCards()
        updateFlowPane(flow1, player2, "player2")
        updateFlowPane(flow2, table1, "table")
        updateFlowPane(flow3, player1, "player1")

    val buttons = new VBox:
      children = Array(deal)

    val root = new HBox:
      children = Array(cards, buttons)

    val scene = Scene(parent = root)

    stage.scene = scene

