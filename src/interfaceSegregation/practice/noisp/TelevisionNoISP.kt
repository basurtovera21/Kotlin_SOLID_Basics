package interfaceSegregation.practice.noisp

class TelevisionNoISP : TvFunctionsNoISP {
    override fun volumeUp() {
        println("Subir volumen a la TV")
    }

    override fun volumeDown() {
        println("Bajar volumen a la TV")
    }

    override fun showApps() {
    }
}