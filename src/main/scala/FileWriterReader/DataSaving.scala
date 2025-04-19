package FileWriterReader
import Exceptions.CardCannotBePlaced
import GameLogic.*

import java.io.{File, FileWriter, PrintWriter}

// Saving data
object DataSaving:

  val fileName = "lastGame.txt"

  // creating and updating a file
  def createAFile(game: Game) =
    try
      val fileWriter = new PrintWriter(new File(fileName))
      
      fileWriter.write(game.gameMode + "\n")
      
      for player <- game.players do
        player match
          case bot: Bot =>
             val playerInfo = Seq("B",
                player.name, bot.difficulty.toString, game.getPlayersPoints(player).toString,
                player.playersHand.length.toString, player.playersHand.map( _.toString ).mkString(","),
                player.playersCollectedCard.length.toString, player.playersCollectedCard.map( card => card.toString + ":" + card.mökki ).mkString(",")).filter( _.nonEmpty ).mkString(",")

             fileWriter.write(playerInfo + "\n")

          case player: Player =>
            val playerInfo = Seq("P",
              player.name, game.getPlayersPoints(player).toString,
              player.playersHand.length.toString, player.playersHand.map( _.toString ).mkString(","),
              player.playersCollectedCard.length.toString, player.playersCollectedCard.map( card => card.toString + ":" + card.mökki ).mkString(",")).filter( _.nonEmpty ).mkString(",")
  
              fileWriter.write(playerInfo + "\n")

      val table = game.table
      val tableInfo = Seq("T", game.turn.name, game.getCurrentRound.toString,
        table.cards.length.toString,
        table.cards.map( _.toString ).mkString(","),
        table.cardDeck.deck.length.toString,
        table.cardDeck.deck.map( _.toString )mkString(",")).filter( _.nonEmpty ).mkString(",")
  
      fileWriter.write(tableInfo)
      fileWriter.close()
    catch
      case e =>  throw Exception("FILE: writing error")


  // Method for deleting the file
  def delete() =
    try
      val file = new File(fileName)
      if file.exists() then
        file.delete()
    catch
      case e => throw Exception("FILE: deleting error")