package dependencyInversion.practice.dip.alt

class AbstractMessengerSMS : AbstractMessenger(){
    override fun sendMessage(message: String) {
        println("Enviando SMS: $message")
    }
}