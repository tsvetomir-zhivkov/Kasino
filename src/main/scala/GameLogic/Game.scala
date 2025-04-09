package GameLogic

import scala.collection.mutable.Buffer
import scala.util.Random

class Game(val players: Set[Player]): //val gameMode: GameMode):
  
  val table: Table = Table()
  players.foreach(table.joinTable(_))
  
  private var currentRound = 1
  private var round = Round(currentRound, players)
  
  // each player's points of the rounds
  private val playersPoints: Map[Player, Buffer[Seq[Int]]] = players.map( player => player -> Buffer() ).toMap
  val game: Buffer[Round] = Buffer()
  private val seed = Random.setSeed(29488)
  private var playerToPlay = Random.shuffle(players).head
  
  // Reset everything 
  def endRound(): Unit =
    players.foreach( player => println(round.pointCalculator(player)) )
    players.foreach( player => playersPoints(player).append(round.pointCalculator(player)) )
    // TODO: reset everything
    
  def newRound(): Unit =
    currentRound += 1
    round = Round(currentRound, players)

  def nextPlayerToPlay(): Unit =
    val indexOfPlayer = players.zipWithIndex.filter( (p, i) => p == playerToPlay ).head._2
    val next = (indexOfPlayer + 1) % players.size
    playerToPlay = players.zipWithIndex.filter( (p, i) => i == next).head._1
  
  def turn = playerToPlay
  
  def getRound = round

  // get player's points
  def getPoints(player: Player) =
    println(playersPoints)
    playersPoints(player).flatten.sum

//val freezedPoints: Int = ???

  //def showStatistics = ???

  //def checkWhoWins = ???

  //def draw: Unit = ???


