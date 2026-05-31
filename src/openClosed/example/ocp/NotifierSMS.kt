package openClosed.example.ocp

class NotifierSMS : Notifier {
    override fun send(message: String) {
        println("Enviando por email: $message")
    }
}