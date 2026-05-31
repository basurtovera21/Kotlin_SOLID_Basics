package liskovSubstitution.practice.lsp

class NotificationEmail: Notification() {
    override fun send(message: String) {
        println("Enviando notificación por email: $message")
    }
}