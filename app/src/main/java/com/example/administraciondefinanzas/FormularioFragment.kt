package com.example.administraciondefinanzas

import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ArrayAdapter
import android.widget.Toast
import androidx.lifecycle.ViewModelProvider
import androidx.navigation.fragment.findNavController
import com.example.administraciondefinanzas.database.AppDatabase
import com.example.administraciondefinanzas.databinding.FragmentFormularioBinding
import com.example.administraciondefinanzas.viewmodel.MovimientoViewModel
import com.example.administraciondefinanzas.viewmodel.MovimientoViewModelFactory

class FormularioFragment : Fragment() {

    private var _binding: FragmentFormularioBinding? = null
    private val binding get() = _binding!!
    private lateinit var viewModel: MovimientoViewModel
    private var tipoMovimientoRecibido = "Egreso"

    override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?): View {
        _binding = FragmentFormularioBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        // Leemos el mensaje secreto (si no hay nada, por defecto será Egreso)
        tipoMovimientoRecibido = arguments?.getString("TIPO_MOVIMIENTO") ?: "Egreso"

        // Cambiamos el título para que se vea más profesional
        if (tipoMovimientoRecibido == "Ingreso") {
            binding.tvTituloFormulario.text = "Nuevo Ingreso"
            binding.tvTituloFormulario.setTextColor(resources.getColor(android.R.color.holo_green_dark, null))
        } else {
            binding.tvTituloFormulario.text = "Nuevo Gasto"
            binding.tvTituloFormulario.setTextColor(resources.getColor(android.R.color.holo_red_dark, null))
        }

        val dao = AppDatabase.getDatabase(requireContext()).movimientoDao()
        val factory = MovimientoViewModelFactory(dao)
        viewModel = ViewModelProvider(this, factory).get(MovimientoViewModel::class.java)

        // 1. Llenamos el menú de CATEGORÍAS
        val categorias = listOf("Gastos Generales", "Gastos Hormiga", "Cuentas y Servicios", "Sueldo", "Otros")
        val adapterCategorias = ArrayAdapter(requireContext(), android.R.layout.simple_spinner_dropdown_item, categorias)
        binding.spinnerCategoria.adapter = adapterCategorias

        // 2. Llenamos el menú de CUOTAS
        val opcionesCuotas = listOf("3", "6", "9", "12", "18", "24")
        val adapterCuotas = ArrayAdapter(requireContext(), android.R.layout.simple_spinner_dropdown_item, opcionesCuotas)
        binding.spinnerCuotas.adapter = adapterCuotas

        // 3. Lógica para ocultar/mostrar las cuotas
        binding.cbCuotas.setOnCheckedChangeListener { _, isChecked ->
            if (isChecked) {
                binding.llCuotasContenedor.visibility = View.VISIBLE
            } else {
                binding.llCuotasContenedor.visibility = View.GONE
                binding.etInteres.text?.clear()
            }
        }

        binding.btnGuardar.setOnClickListener {
            guardarDatos()
        }
    }

    private fun guardarDatos() {
        val nombre = binding.etNombre.text.toString()
        val montoTexto = binding.etMonto.text.toString()

        if (nombre.isNotEmpty() && montoTexto.isNotEmpty()) {
            val monto = montoTexto.toDouble()
            val fecha = System.currentTimeMillis()


            val tipo = tipoMovimientoRecibido

            val esACuotas = binding.cbCuotas.isChecked

            // Leemos cuántas cuotas seleccionaste del menú desplegable
            val cantidadCuotas = if (esACuotas) {
                binding.spinnerCuotas.selectedItem.toString().toInt()
            } else 1

            val porcentajeInteres = if (esACuotas && binding.etInteres.text.isNotEmpty()) {
                binding.etInteres.text.toString().toDouble()
            } else 0.0

            viewModel.guardarMovimiento(nombre, monto, tipo, fecha, esACuotas, cantidadCuotas, porcentajeInteres)

            Toast.makeText(requireContext(), "Guardado correctamente", Toast.LENGTH_SHORT).show()

            // Nos regresa automáticamente a la pantalla de inicio al terminar
            findNavController().popBackStack()

        } else {
            Toast.makeText(requireContext(), "Por favor llena el nombre y monto", Toast.LENGTH_SHORT).show()
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}