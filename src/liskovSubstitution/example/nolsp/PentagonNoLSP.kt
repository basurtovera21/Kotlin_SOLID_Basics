package liskovSubstitution.example.nolsp

class PentagonNoLSP(width: Int = 0, height: Int = 0): RectangleNoLSP(width, height) {
    fun setMeasurement(a: Int) {
        super.height = a
        super.width = a
    }
}
