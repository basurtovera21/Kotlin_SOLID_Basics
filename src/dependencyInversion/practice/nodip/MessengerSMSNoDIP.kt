package dependencyInversion.practice.nodip

class MessengerSMSNoDIP {
    fun sendMessage(message: String) {
        println("Enviando SMS: $message")
    }
}