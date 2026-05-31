package singleResponsibility.practice.srp

class UserValidator {
    fun validateEmail(email: String): Boolean {
        return email.contains("@")
    }
}