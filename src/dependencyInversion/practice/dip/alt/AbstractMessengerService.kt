package dependencyInversion.practice.dip.alt

class AbstractMessengerService(private val messenger: AbstractMessenger) {
    fun send(message: String) {
        messenger.sendMessage(message)
    }
}