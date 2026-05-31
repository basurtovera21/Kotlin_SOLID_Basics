package interfaceSegregation.practice.isp

class Television : Volume {
    override fun volumeUp() {
        println("Subir volumen a la TV")
    }

    override fun volumeDown() {
        println("Bajar volumen a la TV")
    }
}