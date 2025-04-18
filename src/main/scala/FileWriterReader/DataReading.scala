package FileWriterReader
import GameLogic.*

import java.io.*
import scala.collection.mutable.Buffer
import GUI.Helper.*

// Reading Data
object DataReading:
  
  private val fileName = DataSaving.fileName
  
  def loadGame() =
    try

      val gameReader = FileReader(fileName)

      val lineReader = BufferedReader(gameReader)

      val playerNames: Buffer[String] = Buffer()
      val playerInfo: Buffer[String] = Buffer()
      val tableInfo: Buffer[String] = Buffer()
      var botDifficulty: Int = 1
      var gameMode: String = ""

      var line = lineReader.readLine()

      while line != null do
        val info = line.split(",")

        if info.head == "P" then
          playerNames.append(info(1))
          playerInfo.append(info.drop(2).mkString(","))

        else if info.head == "T" then
          tableInfo.append(info.drop(1).mkString(","))

        else if info.head == "B" then
          playerNames.append(info(1))
          botDifficulty = info(2).toInt
          playerInfo.append(info.drop(3).mkString(","))

        else
          gameMode = info.head

        line = lineReader.readLine()

      val game = createGame(playerNames.toSeq, gameMode, botDifficulty)
      game.loadGame(playerInfo.toSeq, tableInfo.toSeq)
    catch
      case e: Exception => throw Exception("loading file failed")
