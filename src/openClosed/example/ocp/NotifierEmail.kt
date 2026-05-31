package openClosed.example.ocp

class NotifierEmail : Notifier {
    override fun send(message: String) {
        println("Enviando por email: $message")
    }
}