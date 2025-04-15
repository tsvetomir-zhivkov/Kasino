package GameLogic
import scala.collection.mutable.Map

// Players' points will be saved in a map.
// Map(Player, Array(DoesPlayerHaveMostCard: 0/1, DoesPlayerHaveMostSpades: 0/2, 10 of Diamonds: 0/2, 2 of Spades: 0/1, Aces: 0/4, Mökit: 0/...))
class Round(
    val ID: Int,
    val players: Set[Player]):

  // player's points calculator
  def pointCalculator(player: Player): Seq[Int] =
    val otherPlayers = players.filter( _ != player )

    val mostCard =
      if otherPlayers.forall( player.playersCollectedCard.length > _.playersCollectedCard.length )
        then 1
      else 0

    val mostSpades = if otherPlayers.forall( player.playersCollectedCard.count( _.symbol == Spades ) < _.playersCollectedCard.count( _.symbol == Spades ) )
      then 2
    else 0

    val tenD = if player.playersCollectedCard.contains(tenOfDiamonds) then 2 else 0
    val twoS = if player.playersCollectedCard.contains(twoOfSpades) then 1 else 0
    
    val aces = player.playersCollectedCard.count( _.name.contains("A") )
    
    // Player's mökit - other players' mökit
    val mökit =
      scala.math.max(player.playersCollectedCard.count( _.mökki == true ) - player.table.players.filter( _ != player ).map( _.playersCollectedCard.count( _.mökki == true) ).max, 0)
    
    val points = Seq(mostCard, mostSpades, tenD, twoS, aces, mökit)
    points

