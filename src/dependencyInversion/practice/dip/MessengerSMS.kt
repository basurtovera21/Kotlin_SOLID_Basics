package dependencyInversion.practice.dip

class MessengerSMS : Messenger {
    override fun sendMessage(message: String) {
        println("Enviando SMS: $message")
    }
}