package hannah.valencia.clima.scenes.explore.view

import android.os.Bundle
import android.view.View
import android.widget.EditText
import androidx.appcompat.app.AlertDialog
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import androidx.recyclerview.widget.LinearLayoutManager
import hannah.valencia.clima.R

import hannah.valencia.clima.databinding.FragmentExploreBinding
import hannah.valencia.clima.scenes.explore.adapter.ExploreAdapter
import hannah.valencia.clima.scenes.explore.viewModel.ExploreViewModel

class ExploreFragment : Fragment(R.layout.fragment_explore) {

    private lateinit var binding: FragmentExploreBinding
    private val viewModel: ExploreViewModel by viewModels {
        object : androidx.lifecycle.ViewModelProvider.Factory {
            override fun <T : androidx.lifecycle.ViewModel> create(modelClass: Class<T>): T {
                return ExploreViewModel(requireContext().applicationContext) as T
            }
        }
    }

    private lateinit var adapter: ExploreAdapter

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        binding = FragmentExploreBinding.bind(view)

        // 1. Configurar Adapter
        adapter = ExploreAdapter(emptyList())
        binding.recyclerLocations.layoutManager = LinearLayoutManager(requireContext())
        binding.recyclerLocations.adapter = adapter

        // 2. Configurar el clic (SOLO ESTE, borra los de findViewById)
        binding.btnAddLocation.setOnClickListener {
            // Mantenemos el pequeño retraso que nos dio la victoria
            it.postDelayed({
                val builder = androidx.appcompat.app.AlertDialog.Builder(requireContext())
                val inflater = requireActivity().layoutInflater
                val dialogView = inflater.inflate(R.layout.dialog_add_location, null)
                val etCity = dialogView.findViewById<android.widget.EditText>(R.id.etCity)

                builder.setView(dialogView)
                    .setTitle("Agregar ubicación")
                    .setPositiveButton("Agregar") { _, _ ->
                        val cityName = etCity.text.toString().trim()
                        if (cityName.isNotEmpty()) {
                            viewModel.addLocation(cityName)
                        }
                    }
                    .setNegativeButton("Cancelar", null)
                    .create()
                    .show()
            }, 100) // 100ms de magia
        }

        // 3. Observadores
        viewModel.locations.observe(viewLifecycleOwner) { locations ->
            adapter.updateData(locations)
        }

        viewModel.errorMessage.observe(viewLifecycleOwner) { message ->
            android.widget.Toast.makeText(requireContext(), message, android.widget.Toast.LENGTH_SHORT).show()
        }
    }

    private fun showAddLocationDialog() {
        // Usamos el diálogo de emergencia para descartar errores de XML
        val et = EditText(requireContext())
        et.hint = "Nombre de la ciudad"

        AlertDialog.Builder(requireContext())
            .setTitle("Agregar ubicación")
            .setView(et)
            .setPositiveButton("Agregar") { _, _ ->
                val cityName = et.text.toString().trim()
                if (cityName.isNotEmpty()) {
                    viewModel.addLocation(cityName)
                }
            }
            .setNegativeButton("Cancelar", null)
            .create()
            .show()
    }
}