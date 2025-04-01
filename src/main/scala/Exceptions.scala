class CardNotFound(str: String) extends Exception(str)

class CardCannotBePlayed(str: String) extends Exception(str)

class CardCannotBePlacaed(str: String) extends Exception(str)

class SomethingWentWrong extends Exception()
