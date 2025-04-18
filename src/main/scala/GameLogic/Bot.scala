package GameLogic

import GUI.Helper.*
import GUI.TwoPlayersInterface
import scalafx.scene.control.{Button, Label}
import scalafx.scene.layout.{FlowPane, HBox, StackPane, VBox}

import scala.collection.mutable.Buffer
import scala.util.Random

// Bot difficulties: Easy - 1, Medium - 2, Hard - 3
class Bot(val difficulty: Int) extends Player("Otto Seppälä"):

  protected def tableCombs: Seq[Seq[Card]] =
    var tableValues: Seq[Seq[Card]] = Seq()
    for i <- 1 to table.cards.length do
      tableValues = tableValues ++ table.cards.combinations(i).map(_.toSeq).toSeq
    tableValues = tableValues.distinct
    tableValues

  protected def cardCombinations: Map[Card, Seq[Seq[Card]]] =
    val tableValues = tableCombs
    cardsThatCanBePlayed.map( card => (card,
      tableValues.filter( _.map(_.getCardValue).sum == card.getCardValue )) ).toMap

  private def checkForGoodCombinations(cardsToPlay: Seq[Card], combinations: Map[Card, Seq[Seq[Card]]]) =
    val allCombinations = combinations
    val goodCardsInOrder = Array("10♢", "2♤", "A", "♤")
    // combinations that are good and should be played (can be more than one)
    var goodCombinations = Map[Card, Seq[Seq[Card]]]()
    var index = 0
    // going through all combinations and checking all goodCards
    while index < goodCardsInOrder.length && goodCombinations.isEmpty do
      // checking if a combination of cards on the table contains a goodCard
      for cardInHand <- cardsToPlay do
        // All possible combinations for particular card
         val tableComb = allCombinations(cardInHand)
         // all good combinations for particular card
         val goodCombForCard = Buffer[Seq[Card]]()
         for comb <- tableComb do
           if comb.contains(goodCardsInOrder(index)) then
              goodCombForCard.append(comb)
         goodCombinations = goodCombinations + (cardInHand -> tableComb)
      index += 1

    goodCombinations = goodCombinations.filter(_._2.nonEmpty)
    println(goodCombinations)
    val bestCombs = goodCombinations.map( (card, comb) => card -> comb.maxBy(_.length) )
    if goodCombinations.isEmpty then (this.playersHand(Random.nextInt(playersHand.length)), Seq[Card]()) else bestCombs.maxBy(_._2.length)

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
      // Easy bot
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
            val allCombinations: Map[Card, Seq[Seq[Card]]] = cardCombinations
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

      // Medium bot
      case 2 =>
        // placing a card so the bot can take next move
        if cardsThatCanBePlayed.isEmpty && !isPlayerLastRound then
          var cardsAndFutureCombs = Map[Card, Seq[Seq[Card]]]()
          for card <- this.playersHand do
            val futurePossibleComb = tableCombs.filter( cardsToTake => this.playersHand.map(_.getCardValue).contains(card.getCardValue + cardsToTake.map(_.getCardValue).sum) )
            if futurePossibleComb.nonEmpty then
              cardsAndFutureCombs = cardsAndFutureCombs + (card -> futurePossibleComb)
          val (cardToPlace, cardsToTakeInFuture) = checkForGoodCombinations(cardsAndFutureCombs.keys.toSeq, cardsAndFutureCombs)
          println("PLACINGg")
          println(cardToPlace)
          println(cardsToTakeInFuture)
          this.chooseCard(cardToPlace)
          chooseCardMove(this, cardsAsPictures(cardToPlace), allMoves)
          placingCard(this, this.playerChosenCard.get, allMoves)
        else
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
            val (cardToPlay, cardsToTake) = checkForGoodCombinations(cardsThatCanBePlayed.toSeq, cardCombinations)
            println("PLAYING")
            println(cardToPlay)
            println(cardsToTake)
            this.chooseCard(cardToPlay)
            chooseCardMove(this, cardsAsPictures(cardToPlay), allMoves)
            for card <- cardsToTake do
              table.chooseCard(card)
              chooseCardOnTableMove(this, table, allMoves)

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


