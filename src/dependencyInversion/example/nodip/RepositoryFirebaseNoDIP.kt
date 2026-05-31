package dependencyInversion.example.nodip

class RepositoryFirebaseNoDIP {
    fun save(data: String) {
        println("Guardando en Firestone: $data")
    }
}