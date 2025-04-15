package Exceptions

class CardNotFound(str: String) extends Exception(str)

class CardCannotBePlayed(str: String) extends Exception(str)

class CardCannotBePlaced(error: String) extends Exception(error)

class SomethingWentWrong extends Exception()

val cardCannotBePlaced = CardCannotBePlaced("hat")