package ec.edu.uteq.apputeq.ui.noticias

import ec.edu.uteq.apputeq.data.model.Noticia
import ec.edu.uteq.apputeq.data.repository.UteqRepository
import ec.edu.uteq.apputeq.ui.ListaViewModel

/** Guarda la lista de noticias y sobrevive a la rotación de pantalla. */
class NoticiasViewModel(
    private val repo: UteqRepository = UteqRepository(),
) : ListaViewModel<Noticia>() {

    init { cargar() }

    override suspend fun consultar() = repo.obtenerNoticias()
}
