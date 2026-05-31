package liskovSubstitution.example.lsp

open class Rectangle(var width: Int = 0, var height: Int = 0) {
    private fun calculateArea(): Int {
            return width * height
    }

    fun getArea(): Int {
            return calculateArea()
    }
}