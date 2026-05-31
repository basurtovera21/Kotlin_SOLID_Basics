package liskovSubstitution.example.lsp

class Square(width: Int = 0, height: Int = 0): Rectangle(width, height) {
    fun setMeasurement(measurement: Int) {
        super.height = measurement
        super.width = measurement
    }
}