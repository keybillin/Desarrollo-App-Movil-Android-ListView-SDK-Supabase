package ec.edu.uteq.apputeq.ui.videos

import ec.edu.uteq.apputeq.data.model.Video
import ec.edu.uteq.apputeq.data.repository.UteqRepository
import ec.edu.uteq.apputeq.ui.ListaViewModel

/** Guarda la lista de videos y sobrevive a la rotación de pantalla. */
class VideosViewModel(
    private val repo: UteqRepository = UteqRepository(),
) : ListaViewModel<Video>() {

    init { cargar() }

    override suspend fun consultar() = repo.obtenerVideos()
}
