package hannah.valencia.clima.scenes.explore.view

import android.app.AlertDialog
import android.app.Dialog
import android.os.Bundle
import android.widget.EditText
import androidx.fragment.app.DialogFragment
import hannah.valencia.clima.R

class AddLocationDialog(val onCityAdded: (String) -> Unit) : DialogFragment() {
    override fun onCreateDialog(savedInstanceState: Bundle?): Dialog {
        val builder = AlertDialog.Builder(requireContext())
        val inflater = requireActivity().layoutInflater
        val view = inflater.inflate(R.layout.dialog_add_location, null)
        val etCity = view.findViewById<EditText>(R.id.etCity)

        return builder.setView(view)
            .setTitle("Agregar ubicación")
            .setPositiveButton("Agregar") { _, _ ->
                val city = etCity.text.toString().trim()
                if (city.isNotEmpty()) onCityAdded(city)
            }
            .setNegativeButton("Cancelar", null)
            .create()
    }
}