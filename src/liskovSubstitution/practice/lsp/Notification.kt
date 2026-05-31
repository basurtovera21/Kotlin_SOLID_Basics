package liskovSubstitution.practice.lsp

open class Notification {
    open fun send(message: String) {
        println(message)
    }
}