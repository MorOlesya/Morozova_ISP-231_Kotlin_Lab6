package world

import world.Quest

fun main() {
    val quest = Quest("Побег из замка",3,700, "сложный")
    println("Квест сложный? ${quest.isHard()}")
}