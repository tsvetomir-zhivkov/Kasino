class CardNotFound(str: String) extends Exception(str)

class CardCannotBePlayed(str: String) extends Exception(str)

class CardCannotBePlaced(str: String) extends Exception(str)

class SomethingWentWrong extends Exception()
