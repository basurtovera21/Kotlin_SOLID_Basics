package singleResponsibility.practice.nosrp

class UserNoSRP(var name: String = "", var email: String = "") {
    private fun validateEmail(email: String): Boolean {
        return email.contains("@")
    }

    fun createUser(name: String, email: String) {
        if (validateEmail(email)) {
            val user = UserNoSRP(name, email)
            println("Usuario creado: ${user.name}")
        } else {
            println("Email es inválido.")
        }
    }
}