package GameLogic

import scala.collection.mutable.Buffer
import scala.util.Random

class Game(val players: Set[Player], val gameMode: String): //val gameMode: GameMode):

  val table: Table = Table()
  players.foreach(table.joinTable(_))
  val pointsToWin = 16
  
  private var currentRound = 1
  private var round = Round(currentRound, players)
  
  // each player's points of the rounds
  private var playersPoints: Map[Player, Buffer[Seq[Int]]] = players.map( player => player -> Buffer() ).toMap
  val game: Buffer[Round] = Buffer()
  Random.setSeed(System.nanoTime())
  private var playerToPlay =
    if gameMode == "OneVsBot" then players.head else players.toSeq(Random.nextInt(players.size))

  // Reset everything 
  def endRound(): Unit =
    players.foreach( player => playersPoints(player).append(round.pointCalculator(player)) )

  def newRound(): Unit =
    table.reset()
    currentRound += 1
    round = Round(currentRound, players)

  def nextPlayerToPlay(): Unit =
    if gameMode == "OneVsBot" then
      playerToPlay = players.head
    else
      val indexOfPlayer = players.zipWithIndex.filter( (p, i) => p == playerToPlay ).head._2
      val next = (indexOfPlayer + 1) % players.size
      playerToPlay = players.zipWithIndex.filter( (p, i) => i == next).head._1
      println(playerToPlay.name)
  
  def turn = playerToPlay
  
  def getRound = round

  // get player's points
  def getPoints(player: Player) =
    playersPoints(player).flatten.sum

  // reset game
  def reset() =
    table.reset()
    currentRound = 1
    playersPoints = players.map( player => player -> Buffer() ).toMap
    players.foreach( _.pointsToZero() )

  // find card by its name
  private def stringToCard(cardName: String): Card =
    val card = table.cardDeck.allCards.filter( _.name == cardName ).headOption
    card.getOrElse(throw Exception())

  // load last game from file
  def loadGame(playersInfo: Seq[String], tableInfo: Seq[String]) =

    try
      // players
      for (playerInfo, index) <- playersInfo.zipWithIndex do
        var info = playerInfo.split(",")

        val points = info.head.toInt
        info = info.drop(1)

        val howManyCardsInHand = info.head.toInt
        info = info.drop(1)

        // player's hand (string)
        val pHandS = info.take(howManyCardsInHand)
        info = info.drop(howManyCardsInHand)

        // player's hand (card)
        val pHandC = pHandS.map(stringToCard(_))
        pHandC.foreach( _.cardInHand() )

        val howManyCC = info.head.toInt
        info = info.drop(1)

        // player's collected cards + mökit (string)
        val pCCAndM = info.take(howManyCC).flatMap( _.split(":") )
        // player's collected cards (card)
        val pCCC: Buffer[Card] = Buffer()

        var startIndex = 0
        while startIndex != pCCAndM.length do
          val collectedCard = stringToCard(pCCAndM(startIndex))
          startIndex += 1
          if pCCAndM(startIndex) == "true" then
            collectedCard.brush()
          pCCC.append(collectedCard)
          startIndex += 1

        // laod player's cards
        val currentPlayer = this.players.toSeq(index)
        currentPlayer.loadGame(points, pHandC, pCCC.toSeq)
        playersPoints(currentPlayer).append(Seq(currentPlayer.getPoints))

      // table
      if tableInfo.length > 1 || tableInfo.length < 0 then
        throw Exception("File reading issue")

      var infoT = tableInfo.head.split(",")

      val playerTurn = infoT.head
      infoT = infoT.drop(1)

      playerToPlay = this.players.filter( _.name == playerTurn ).head

      val roundNumber = infoT.head
      infoT = infoT.drop(1)

      this.currentRound = roundNumber.toInt

      val howManyCardOnTable = infoT.head.toInt
      infoT = infoT.drop(1)

      val cardsOnTable = infoT.take(howManyCardOnTable).map( stringToCard(_) )
      cardsOnTable.foreach( _.cardOnTable() )

      infoT = infoT.drop(howManyCardOnTable)

      val howManyDeck = infoT.head.toInt
      infoT = infoT.drop(1)

      val deck = infoT.take(howManyDeck).map( stringToCard(_) )

      this.table.loadTable(cardsOnTable, deck)

    catch
      case e => throw Error("Game file is broken")


  def isThereAWinner: Seq[Player] =
    val playersAndPoints = players.toSeq.zip(players.toSeq.map(getPoints(_)))
    val winner = playersAndPoints.filter( (player, points) => points >= pointsToWin && points == playersAndPoints.maxBy(_._2)._2)
    if winner.isEmpty then
      Seq()
    else
      winner.map( (player, points) => player).toSeq

  def getPlayersPoints(player: Player): Int = playersPoints(player).flatten.sum

  def getCurrentRound = currentRound