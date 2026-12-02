package ec.edu.uteq.apputeq.ui.noticias

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import ec.edu.uteq.apputeq.databinding.FragmentNoticiasBinding
import ec.edu.uteq.apputeq.ui.observarLista

/** Pantalla 1: Noticias UTEQ. */
class NoticiasFragment : Fragment() {

    private var _binding: FragmentNoticiasBinding? = null
    private val binding get() = _binding!!

    private val viewModel: NoticiasViewModel by viewModels()
    private val adapter = NoticiaAdapter()

    override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?): View {
        _binding = FragmentNoticiasBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        binding.lista.adapter = adapter
        observarLista(viewModel, binding.lista, binding.estado, adapter::actualizar)
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null // Evita fugas de memoria: la vista ya no existe.
    }
}
