package ec.edu.uteq.apputeq.ui.revistas

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import ec.edu.uteq.apputeq.databinding.FragmentRevistasBinding
import ec.edu.uteq.apputeq.ui.observarLista

/** Pantalla 3: Revista mensual UTEQ. */
class RevistasFragment : Fragment() {

    private var _binding: FragmentRevistasBinding? = null
    private val binding get() = _binding!!

    private val viewModel: RevistasViewModel by viewModels()
    private val adapter = RevistaAdapter()

    override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?): View {
        _binding = FragmentRevistasBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        binding.lista.adapter = adapter
        observarLista(viewModel, binding.lista, binding.estado, adapter::actualizar)
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
