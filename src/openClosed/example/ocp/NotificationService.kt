package openClosed.example.ocp

class NotificationService {
    var notifier: Notifier? = null

    fun send(message: String) {
        notifier?.send(message)
    }
}