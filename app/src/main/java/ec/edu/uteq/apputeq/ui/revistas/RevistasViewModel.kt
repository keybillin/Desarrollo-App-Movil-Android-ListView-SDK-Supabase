package ec.edu.uteq.apputeq.ui.revistas

import ec.edu.uteq.apputeq.data.model.Revista
import ec.edu.uteq.apputeq.data.repository.UteqRepository
import ec.edu.uteq.apputeq.ui.ListaViewModel

/** Guarda la lista de revistas y sobrevive a la rotación de pantalla. */
class RevistasViewModel(
    private val repo: UteqRepository = UteqRepository(),
) : ListaViewModel<Revista>() {

    init { cargar() }

    override suspend fun consultar() = repo.obtenerRevistas()
}
