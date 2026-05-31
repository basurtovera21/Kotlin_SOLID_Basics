package dependencyInversion.practice.nodip

class MessengerWANoDIP {
    fun sendMessage(message: String) {
        println("Enviando WhatsApp: $message")
    }
}