package ec.edu.uteq.apputeq

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.fragment.app.Fragment
import ec.edu.uteq.apputeq.databinding.ActivityMainBinding
import ec.edu.uteq.apputeq.ui.noticias.NoticiasFragment
import ec.edu.uteq.apputeq.ui.revistas.RevistasFragment
import ec.edu.uteq.apputeq.ui.videos.VideosFragment

/** Única Activity: aloja las 3 pantallas y el menú inferior para cambiar entre ellas. */
class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        // Cada opción del menú inferior muestra su pantalla.
        binding.menuInferior.setOnItemSelectedListener { item ->
            when (item.itemId) {
                R.id.nav_noticias -> mostrar(NoticiasFragment())
                R.id.nav_videos -> mostrar(VideosFragment())
                R.id.nav_revistas -> mostrar(RevistasFragment())
                else -> return@setOnItemSelectedListener false
            }
            true
        }
        // Volver a tocar la pestaña activa no recarga la pantalla.
        binding.menuInferior.setOnItemReselectedListener { }

        // Al abrir la app por primera vez se muestra Noticias.
        // Al girar el teléfono, Android restaura solo el Fragment que estaba visible.
        if (savedInstanceState == null) {
            mostrar(NoticiasFragment())
        }
    }

    /** Reemplaza la pantalla visible por la indicada. */
    private fun mostrar(pantalla: Fragment) {
        supportFragmentManager.beginTransaction()
            .replace(R.id.contenedor, pantalla)
            .commit()
    }
}
