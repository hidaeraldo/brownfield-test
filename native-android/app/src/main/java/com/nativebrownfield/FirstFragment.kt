package com.nativebrownfield

import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.navigation.fragment.findNavController
import com.google.android.material.snackbar.Snackbar
import com.nativebrownfield.api.RetrofitClient
import com.nativebrownfield.databinding.FragmentFirstBinding
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext

/**
 * A simple [Fragment] subclass as the default destination in the navigation.
 */
class FirstFragment : Fragment() {

    private var _binding: FragmentFirstBinding? = null

    // This property is only valid between onCreateView and
    // onDestroyView.
    private val binding get() = _binding!!

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {

        _binding = FragmentFirstBinding.inflate(inflater, container, false)
        return binding.root

    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        binding.buttonFirst.setOnClickListener {
            findNavController().navigate(R.id.action_FirstFragment_to_SecondFragment)
        }

        binding.apiButton.setOnClickListener {
            callApi()
        }
    }

    private fun callApi() {
        CoroutineScope(Dispatchers.Main).launch {
            try {
                binding.apiButton.isEnabled = false
                binding.apiButton.text = "Loading..."
                
                val response = withContext(Dispatchers.IO) {
                    RetrofitClient.apiService.getDummyData()
                }
                
                val message = "API Response: ${response.title}"
                Snackbar.make(binding.root, message, Snackbar.LENGTH_LONG).show()
                
            } catch (e: Exception) {
                val errorMessage = "API Error: ${e.message}"
                Snackbar.make(binding.root, errorMessage, Snackbar.LENGTH_LONG).show()
            } finally {
                binding.apiButton.isEnabled = true
                binding.apiButton.text = "Call API"
            }
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}