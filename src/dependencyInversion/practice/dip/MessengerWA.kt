package dependencyInversion.practice.dip

class MessengerWA : Messenger {
    override fun sendMessage(message: String) {
        println("Enviando WhatsApp: $message")
    }
}