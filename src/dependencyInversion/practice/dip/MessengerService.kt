package dependencyInversion.practice.dip

class MessengerService(private val messenger: Messenger) {
    fun send(message: String) {
        messenger.sendMessage(message)
    }
}