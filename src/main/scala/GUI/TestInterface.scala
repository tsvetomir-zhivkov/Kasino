/*package GUI

import GameLogic.*
import scalafx.application.JFXApp3
import scalafx.scene.Scene
import scalafx.scene.control.{Button, Label}
import scalafx.scene.image.ImageView
import scalafx.scene.layout.{FlowPane, HBox, Pane, VBox}
import scalafx.event.ActionEvent

import scala.collection.mutable.Buffer


private def updateFlowPane(flowPane: FlowPane, changeinCards: Buffer[ImageView], who: String) =
  flowPane.children.clear()
  flowPane.children = changeinCards :+ Label(who)

private def getByValue(map: Map[Card, ImageView], value: ImageView): Card =
  var returnCard: Card = null
  for (card, image) <- map do
    if image == value then
      returnCard = card
  returnCard

object TestInterface extends JFXApp3:

  def start() =
    stage = new JFXApp3.PrimaryStage:
      title = "Test"
      width = 1000
      height = 600

    var chosenCard: ImageView = null
    var chosenCardsFromTable: Set[ImageView] = Set()

    //test
    val p1 = Player("Stefan")
    val p2 = Player("Juho")
    val table = Table()
    table.joinTable(p1)
    table.joinTable(p2)
    table.shuffleCards()
    table.shuffleCards()

    val kortit: Map[Card,ImageView] = game.table.cardDeck.deck.map( card => card -> new ImageView(card.pictureURL) {
      fitWidth = 100.0
      fitHeight = 100.0
      onMousePressed = (event) =>
        chosenCard = this
        if this.getFitWidth == 150.0 then
          this.fitHeight = 100.0
          this.fitWidth = 100.0
        else
          this.fitHeight = 150.0
          this.fitWidth = 150.0

    }).toMap


    // Either val or def
    def player2 = p2.playersHand.map(kortit(_))

    def player1 = p1.playersHand.map(kortit(_))

    def table1 = table.cards.map(kortit(_))

    kortit.foreach((a, b) => b.onMouseClicked = (event) => if table1.contains(b) then chosenCardsFromTable = chosenCardsFromTable + b)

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
        p1.deal()
        updateFlowPane(flow1, player2, "player2")
        updateFlowPane(flow2, table1, "table")
        updateFlowPane(flow3, player1, "player1")

    val putp2 = new Button("put2"):
      onAction = (event) =>
        println(p2.placeCard(getByValue(kortit, chosenCard)))
        updateFlowPane(flow1, player2, "player2")
        updateFlowPane(flow2, table1, "table")
        updateFlowPane(flow3, player1, "player1")

    val playp2 = new Button("play2"):
      onAction = (event) =>
        println(chosenCardsFromTable.map( n => getByValue(kortit, n)).toSeq)
        println(chosenCard)
       // println(p2.playCard(getByValue(kortit, chosenCard), chosenCardsFromTable.map( n => getByValue(kortit, n))))
        println(p2.playersHand)
        updateFlowPane(flow1, player2, "player2")
        updateFlowPane(flow2, table1, "table")
        updateFlowPane(flow3, player1, "player1")

    val shuffle = new Button("shuffle"):
      onAction = (event) => table.shuffleCards()

    val putp1 = new Button("put1"):
      onAction = (event) =>
        println(p1.placeCard(getByValue(kortit, chosenCard)))
        updateFlowPane(flow1, player2, "player2")
        updateFlowPane(flow2, table1, "table")
        updateFlowPane(flow3, player1, "player1")

    val buttons = new VBox:
      children = Array(deal, putp2, playp2, putp1, shuffle)

    val root = new HBox:
      children = Array(cards, buttons)

    val scene = Scene(parent = root)

    stage.scene = scene
*/
