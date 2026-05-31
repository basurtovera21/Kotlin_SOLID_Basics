package dependencyInversion.example.dip

interface Repository {
    fun save(data: String)
}