package dependencyInversion.practice.nodip

class MessengerServiceNoDIP(private val messenger: MessengerSMSNoDIP) {
    fun send(message: String) {
        messenger.sendMessage(message)
    }
}