package GameLogic

import GUI.Helper.*
import GUI.TwoPlayersInterface
import scalafx.scene.control.{Button, Label}
import scalafx.scene.layout.{FlowPane, HBox, StackPane, VBox}

import scala.util.Random

// Bot difficulties: Easy - 1, Medium - 2, Hard - 3
class Bot(difficulty: Int) extends Player("Otto Seppälä"):

  def botTurn(
      players: Seq[Player],
      hands: Seq[FlowPane],
      collectedCards: Seq[StackPane],
      placingButtons: Seq[Button],
      playingButtons: Seq[Button],
      collectingButtons: Seq[Button],
      forfeitButton: Seq[Button],
      collectingInfo: Seq[HBox],
      valueOfTableCards: Seq[Label],
      table: Table,
      cardsOnTable: FlowPane,
      deck: StackPane,
      numberOfCards: Label,
      playersInfo: Seq[Seq[Label]],
      allMoves: Seq[Label],
      roundsInfo: Seq[Label],
      nextRoundButton: Button,
      gameInfo: VBox) =

    Random.setSeed(System.nanoTime())
    difficulty match
      case 1 =>
        // if the bot cannot play a card, it must place one
        if cardsThatCanBePlayed.isEmpty && !isPlayerLastRound then
          val cardToPlace = playersHand(Random.nextInt(playersHand.length))
          this.chooseCard(cardToPlace)
          chooseCardMove(this, cardsAsPictures(cardToPlace), allMoves)
          placingCard(this, this.playerChosenCard.get, allMoves)
        else
          // bot chooses random card to play and random cards from table to take
          if this.isPlayerLastRound then
            if table.cards.nonEmpty then
              this.chooseCard(this.playersHand.head)
              chooseCardMove(this, cardsAsPictures(this.playersHand.head), allMoves)
              for card <- table.cards do
                table.chooseCard(card)
                chooseCardOnTableMove(this, this.table, allMoves)
            else
              this.chooseCard(this.playersHand.head)
              chooseCardMove(this, cardsAsPictures(this.playersHand.head), allMoves)
          else
            val allCombinations: Map[Card, Seq[Seq[Card]]] =
              {
                var tableValues: Seq[Seq[Card]] = Seq()
                for i <- 1 to table.cards.length do
                  tableValues = tableValues ++ table.cards.combinations(i).map(_.toSeq).toSeq
                tableValues = tableValues.distinct
                cardsThatCanBePlayed.map( card => (card,
                  tableValues.filter( _.map(_.getCardValue).sum == card.getCardValue )) ).toMap
              }
            val cardToPlay = cardsThatCanBePlayed.toSeq(Random.nextInt(cardsThatCanBePlayed.size))
            this.chooseCard(cardToPlay)
            chooseCardMove(this, cardsAsPictures(cardToPlay), allMoves)
            playingCard(this, cardToPlay, allMoves)
            val combinationToTake = allCombinations(cardToPlay)(Random.nextInt(allCombinations(cardToPlay).length))
            for card <- combinationToTake do
               table.chooseCard(card)
               chooseCardOnTableMove(this, this.table, allMoves)

          collectingCards(this, table, allMoves)

        updateGame(
          players: Seq[Player],
          hands: Seq[FlowPane],
          collectedCards: Seq[StackPane],
          placingButtons: Seq[Button],
          playingButtons: Seq[Button],
          collectingButtons: Seq[Button],
          forfeitButton: Seq[Button],
          collectingInfo: Seq[HBox],
          valueOfTableCards: Seq[Label],
          table: Table,
          cardsOnTable: FlowPane,
          deck: StackPane,
          numberOfCards: Label,
          playersInfo: Seq[Seq[Label]],
          allMoves: Seq[Label],
          roundsInfo: Seq[Label],
          nextRoundButton: Button)

        if winner.nonEmpty then
          println("yes")
          if winner.length == 1 then
            TwoPlayersInterface.winStage(winner.head, gameInfo, nextRoundButton,  "points", this)
          else
            TwoPlayersInterface.drawStage(winner, gameInfo, nextRoundButton, "points", this)
