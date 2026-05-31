package liskovSubstitution.practice.lsp

class NotificationSMS: Notification() {
    override fun send(message: String) {
        println("Enviando notificación por SMS: $message")
    }
}