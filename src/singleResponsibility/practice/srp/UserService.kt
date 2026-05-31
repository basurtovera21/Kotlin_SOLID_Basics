package singleResponsibility.practice.srp

class UserService {
    fun createUser(name: String, email: String) {
        val validator = UserValidator()
        if (validator.validateEmail(email)) {
            val user = User(name, email)
            println("Usuario creado: ${user.name}")
        } else {
            println("Email es inválido.")
        }
    }
}
