package com.example.administraciondefinanzas

import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.lifecycle.ViewModelProvider
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.administraciondefinanzas.adapter.MovimientoAdapter
import com.example.administraciondefinanzas.database.AppDatabase
import com.example.administraciondefinanzas.databinding.FragmentSecondBinding
import com.example.administraciondefinanzas.viewmodel.MovimientoViewModel
import com.example.administraciondefinanzas.viewmodel.MovimientoViewModelFactory

class SecondFragment : Fragment() {

    private var _binding: FragmentSecondBinding? = null
    private val binding get() = _binding!!

    private lateinit var viewModel: MovimientoViewModel
    private lateinit var adapter: MovimientoAdapter

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentSecondBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        // 1. Configuramos la lista
        adapter = MovimientoAdapter(emptyList())
        binding.rvMovimientos.layoutManager = LinearLayoutManager(requireContext())
        binding.rvMovimientos.adapter = adapter

        // 2. Preparamos el ViewModel
        val dao = AppDatabase.getDatabase(requireContext()).movimientoDao()
        val factory = MovimientoViewModelFactory(dao)
        viewModel = ViewModelProvider(this, factory).get(MovimientoViewModel::class.java)

        // 3. Observamos los datos: cada vez que el ViewModel lea algo, actualizará el Adaptador
        viewModel.movimientos.observe(viewLifecycleOwner) { lista ->
            adapter.actualizarLista(lista)
        }

        // 4. Le damos la orden inicial de ir a buscar tus finanzas a la base de datos
        viewModel.cargarMovimientos()
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}