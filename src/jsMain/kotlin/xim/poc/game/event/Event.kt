package xim.poc.game.event

fun interface Event {
    fun apply(): List<Event>
}