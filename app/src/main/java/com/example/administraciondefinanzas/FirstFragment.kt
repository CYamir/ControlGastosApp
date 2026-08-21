package com.example.administraciondefinanzas

import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.lifecycle.ViewModelProvider
import androidx.navigation.fragment.findNavController
import com.example.administraciondefinanzas.database.AppDatabase
import com.example.administraciondefinanzas.databinding.FragmentFirstBinding
import com.example.administraciondefinanzas.viewmodel.MovimientoViewModel
import com.example.administraciondefinanzas.viewmodel.MovimientoViewModelFactory

class FirstFragment : Fragment() {

    private var _binding: FragmentFirstBinding? = null
    private val binding get() = _binding!!
    private lateinit var viewModel: MovimientoViewModel

    override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?): View {
        _binding = FragmentFirstBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val dao = AppDatabase.getDatabase(requireContext()).movimientoDao()
        val factory = MovimientoViewModelFactory(dao)
        viewModel = ViewModelProvider(this, factory).get(MovimientoViewModel::class.java)

        viewModel.movimientos.observe(viewLifecycleOwner) { lista ->
            var totalIngresos = 0.0
            var totalEgresos = 0.0

            for (mov in lista) {
                if (mov.tipo == "Ingreso") totalIngresos += mov.monto else totalEgresos += mov.monto
            }

            val balanceReal = totalIngresos - totalEgresos
            binding.tvBalanceTotal.text = "Balance: $ $balanceReal"
        }

        viewModel.cargarMovimientos()

        binding.btnDetalleBalance.setOnClickListener {
            Toast.makeText(requireContext(), "Pronto: Desglose por categorías", Toast.LENGTH_SHORT).show()
        }

        binding.btnVerMovimientos.setOnClickListener {
            findNavController().navigate(R.id.action_FirstFragment_to_SecondFragment)
        }

        // --- LA LÓGICA DEL MENÚ SOBREPUESTO ---

        // 1. Al presionar "+" se muestra la pantalla oscura y se oculta el botón "+"
        binding.btnNuevoMovimiento.setOnClickListener {
            binding.menuSobrepuesto.visibility = View.VISIBLE
            binding.btnNuevoMovimiento.visibility = View.GONE
        }

        // 2. Al presionar la "X", se oculta la pantalla oscura y vuelve el "+"
        binding.btnCerrarMenu.setOnClickListener {
            binding.menuSobrepuesto.visibility = View.GONE
            binding.btnNuevoMovimiento.visibility = View.VISIBLE
        }

        // 3. Botones Rojo y Verde (Nos llevan al formulario con un mensaje)
        binding.btnIrAGastos.setOnClickListener {
            binding.menuSobrepuesto.visibility = View.GONE
            binding.btnNuevoMovimiento.visibility = View.VISIBLE

            // Creamos un "paquete" con el mensaje "Egreso"
            val paquete = Bundle()
            paquete.putString("TIPO_MOVIMIENTO", "Egreso")
            findNavController().navigate(R.id.action_FirstFragment_to_formularioFragment, paquete)
        }

        binding.btnIrAIngresos.setOnClickListener {
            binding.menuSobrepuesto.visibility = View.GONE
            binding.btnNuevoMovimiento.visibility = View.VISIBLE

            // Creamos un "paquete" con el mensaje "Ingreso"
            val paquete = Bundle()
            paquete.putString("TIPO_MOVIMIENTO", "Ingreso")
            findNavController().navigate(R.id.action_FirstFragment_to_formularioFragment, paquete)
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}