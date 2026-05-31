package interfaceSegregation.practice.isp

class SmartTelevision : Volume, SmartTv {
    override fun volumeUp() {
        println("Subir volumen a la TV")
    }

    override fun volumeDown() {
        println("Bajar volumen a la TV")
    }

    override fun showApps() {
        println("Cargar Netflix, Youtube...")
    }
}