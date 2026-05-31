package dependencyInversion.example.dip

class RepositoryFirebase : Repository {
    override fun save(data: String) {
        println("Guardando en Firestone: $data")
    }
}