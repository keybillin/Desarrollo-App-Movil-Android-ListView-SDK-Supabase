package ec.edu.uteq.apputeq.ui.videos

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import ec.edu.uteq.apputeq.databinding.FragmentVideosBinding
import ec.edu.uteq.apputeq.ui.observarLista

/** Pantalla 2: Videos de resúmenes semanales UTEQ. */
class VideosFragment : Fragment() {

    private var _binding: FragmentVideosBinding? = null
    private val binding get() = _binding!!

    private val viewModel: VideosViewModel by viewModels()
    private val adapter = VideoAdapter()

    override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?): View {
        _binding = FragmentVideosBinding.inflate(inflater, container, false)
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
